package com.pgplatform.backend.security;


import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;


@Service
public class JwtService {


    private static final String SECRET_KEY =
            "bXlTdXBlclNlY3JldEtleUZvclBHUGxhdGZvcm1BdXRoZW50aWNhdGlvbjIwMjY=";


    private SecretKey getSignKey() {

        byte[] keyBytes =
                Decoders.BASE64.decode(SECRET_KEY);

        return Keys.hmacShaKeyFor(keyBytes);
    }



    public String generateToken(String email, String role) {


        Map<String,Object> claims = new HashMap<>();

        claims.put("role", role);


        return Jwts.builder()
                .claims(claims)
                .subject(email)
                .issuedAt(new Date())
                .expiration(
                    new Date(
                        System.currentTimeMillis()
                        + 1000 * 60 * 60 * 24
                    )
                )
                .signWith(getSignKey())
                .compact();

    }



    public String extractEmail(String token) {


        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();

    }



    public boolean validateToken(String token) {

        try {

            Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token);


            return true;


        } catch(Exception e) {

            return false;

        }

    }

}