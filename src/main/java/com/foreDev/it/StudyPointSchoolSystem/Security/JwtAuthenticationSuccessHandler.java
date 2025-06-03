package com.foreDev.it.StudyPointSchoolSystem.Security;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.foreDev.it.StudyPointSchoolSystem.Services.JwtService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final JwtService jwtService;

    public JwtAuthenticationSuccessHandler(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String jwt = jwtService.generateToken(userDetails);

        Cookie cookie = new Cookie("AUTH_TOKEN", jwt);
        cookie.setHttpOnly(true);
        cookie.setSecure(true); // Enable this in production with HTTPS
        cookie.setMaxAge((int) TimeUnit.MINUTES.toSeconds(5));
        cookie.setPath("/");
        response.addCookie(cookie);

        response.sendRedirect("/student/home");
    }
}