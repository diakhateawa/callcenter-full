package com.awa.api_callcenter.service;

import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.awa.api_callcenter.config.KeyGenerator;  // CORRECT

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.stream.Collectors;

@Service

public class JwtService {


        @Value("${jwt.secret}")
        private String SECRET;

        @Value("${jwt.expiration}")
        private long EXPIRATION;

        private SecretKey getSigningKey() {
            return KeyGenerator.generateKey(SECRET);  // Ta classe utilitaire
        }

        public String generateToken(UserDetails user) {
            return Jwts.builder()
                    .subject(user.getUsername())
                    .claim("roles", user.getAuthorities().stream()
                            .map(GrantedAuthority::getAuthority)
                            .collect(Collectors.toList()))
                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis() + EXPIRATION))
                    .signWith(getSigningKey())
                    .compact();
        }

        public String extractUsername(String token) {
            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();
        }

        public boolean isValid(String token, UserDetails user) {
            String username = extractUsername(token);
            return username.equals(user.getUsername()) && !isExpired(token);
        }

        private boolean isExpired(String token) {
            return Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getExpiration()
                    .before(new Date());
        }

}