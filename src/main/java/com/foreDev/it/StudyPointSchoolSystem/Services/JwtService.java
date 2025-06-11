package com.foreDev.it.StudyPointSchoolSystem.Services;

import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.crypto.SecretKey;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.foreDev.it.StudyPointSchoolSystem.Models.Student;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.StudentRegRepo;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private static final Logger logger = LoggerFactory.getLogger(JwtService.class);
    private static final String SECRET = "2172E5E3B3C5394D03D1334C8244019227306EBB7BF7617ED64CA44C81D91A0EAB97175C0F8AEDDBF667B376B8BAE64598EB75577C84ABF4349ACBA4BBBC0BC7";
    private static final long VALIDITY = TimeUnit.MINUTES.toMillis(10);

    private final StudentRegRepo studentRepository;

    public JwtService(StudentRegRepo studentRepository) {
        this.studentRepository = studentRepository;
    }

    public String generateToken(UserDetails userDetails) {
        Map<String, String> claims = new HashMap<>();
        claims.put("iss", "CnL-Tronics.secure.foreDev.it.com");

        return Jwts.builder()
                .claims(claims)
                .subject(userDetails.getUsername()) // email
                .issuedAt(Date.from(Instant.now()))
                .expiration(Date.from(Instant.now().plusMillis(VALIDITY)))
                .signWith(generateSecretKey())
                .compact();
    }

    private SecretKey generateSecretKey() {
        byte[] decodedKey = Base64.getDecoder().decode(SECRET);
        return Keys.hmacShaKeyFor(decodedKey);
    }

    public String extractUsername(String jwt) {
        Claims claims = extracted(jwt);
        return claims.getSubject();
    }

    private Claims extracted(String jwt) {
        return Jwts.parser()
                .verifyWith(generateSecretKey())
                .build()
                .parseSignedClaims(jwt)
                .getPayload();
    }

    public boolean isTokenValid(String jwt) {
        try {
            Claims claims = extracted(jwt);
            Date expiration = claims.getExpiration();
            boolean isValid = expiration.after(Date.from(Instant.now()));
            logger.info("Token expiration: " + expiration + ", Is valid: " + isValid);
            return isValid;
        } catch (Exception e) {
            logger.error("Error validating token", e);
            return false;
        }
    }

    public Student extractStudent(String jwt) {
        if (!isTokenValid(jwt)) {
			return null;
		}

        String email = extractUsername(jwt); // JWT subject = email
        return studentRepository.findByEmail(email).orElse(null);
    }
}
