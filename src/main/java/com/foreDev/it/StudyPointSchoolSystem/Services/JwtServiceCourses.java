/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Services;

import java.util.Date;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;
import javax.crypto.SecretKey;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



@Service
public class JwtServiceCourses {
    
    private static final Logger logger = LoggerFactory.getLogger(JwtServiceCourses.class);
    private static final String SECRET = "81B10AACF5C452FFD4B3855082A4CE98A437CD0317AED6276E74F63D81375A311E40137441F44B5FAD9163BB71F6901635981D6B3687C1269B7AE96382DBB782";
//    private static final long ACCESS_VALIDITY = TimeUnit.DAYS.toMillis(30); // 30 days for course access
    private static final long ACCESS_VALIDITY = TimeUnit.MINUTES.toMillis(5);
    private static final long PAYMENT_VALIDITY = TimeUnit.MINUTES.toMillis(4); // 30 mins for payment tokens

    // Generate token for course access
    public String generateCourseToken(String email, String courseName, String courseFolderPath) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("iss", "CnL-Tronics.secure.foreDev.it.com");
        claims.put("courseName", courseName);
        claims.put("courseFolder", courseFolderPath);
        claims.put("tokenType", "course_access");
        
        return buildToken(claims, email, ACCESS_VALIDITY);
    }

    // Generate token for payment processing
    public String generatePaymentToken(String email, String courseName, String courseFolderPath, BigDecimal amount) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("iss", "CnL-Tronics.secure.foreDev.it.com");
        claims.put("courseName", courseName);
        claims.put("courseFolder", courseFolderPath);
        claims.put("amount", amount);
        claims.put("tokenType", "payment");
        
        return buildToken(claims, email, PAYMENT_VALIDITY);
    }

    // Generate standard authentication token
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("iss", "CnL-Tronics.secure.foreDev.it.com");
        claims.put("tokenType", "authentication");
        
        return buildToken(claims, userDetails.getUsername(), ACCESS_VALIDITY);
    }

    private String buildToken(Map<String, Object> claims, String subject, long validity) {
        return Jwts.builder()
                .claims(claims)
                .subject(subject)
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(Instant.now().plusMillis(validity)))
                .signWith(generateSecretKey())
                .compact();
    }

    private SecretKey generateSecretKey() {
        byte[] decodedKey = Base64.getDecoder().decode(SECRET);
        return Keys.hmacShaKeyFor(decodedKey);
    }

    // Token validation methods
    public boolean isTokenValid(String jwt) {
        try {
            Claims claims = extractAllClaims(jwt);
            Date expiration = claims.getExpiration();
            boolean isValid = expiration.after(Date.from(Instant.now()));
            logger.info("Course payment Token is expiring at: " + expiration + ", Is valid: " + isValid);
            return !isTokenExpired(claims) && isValidTokenType(claims);
        } catch (Exception e) {
            logger.error("Token validation failed", e);
            return false;
        }
    }

    private boolean isTokenExpired(Claims claims) {
        return claims.getExpiration().before(Date.from(Instant.now()));
    }

    private boolean isValidTokenType(Claims claims) {
        String tokenType = claims.get("tokenType", String.class);
        return tokenType != null && 
              (tokenType.equals("course_access") || 
               tokenType.equals("payment") || 
               tokenType.equals("authentication"));
    }

    // Claim extraction methods
    public String extractEmail(String jwt) {
        return extractClaim(jwt, Claims::getSubject);
    }

    public String extractCourseFolder(String jwt) {
        return extractClaim(jwt, claims -> claims.get("courseFolder", String.class));
    }

    public String extractCourseName(String jwt) {
        return extractClaim(jwt, claims -> claims.get("courseName", String.class));
    }

    public String extractTokenType(String jwt) {
        return extractClaim(jwt, claims -> claims.get("tokenType", String.class));
    }

    public BigDecimal extractAmount(String jwt) {
        String amount = extractClaim(jwt, claims -> claims.get("amount", String.class));
        return amount != null ? new BigDecimal(amount) : null;
    }

    // New security verification methods
    public boolean tokenMatchesCourse(String token, String expectedCourse, String expectedLevel) {
        if (!isTokenValid(token)) return false;
        return expectedCourse.equals(extractCourseName(token)) && 
               expectedLevel.equals(extractCourseFolder(token));
    }

    public boolean isPaymentTokenValid(String token, String expectedCourse, String expectedLevel) {
        if (!isTokenValid(token)) return false;
        return "payment".equals(extractTokenType(token)) &&
               expectedCourse.equals(extractCourseName(token)) &&
               expectedLevel.equals(extractCourseFolder(token));
    }

    // Helper methods
    private <T> T extractClaim(String token, java.util.function.Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(generateSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}