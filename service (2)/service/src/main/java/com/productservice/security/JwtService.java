package com.productservice.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;

@Service
public class JwtService {

    private final String SECRET =
            "mysecretkeymysecretkeymysecretkey";

    private Key getKey(){

        return Keys.hmacShaKeyFor(
                SECRET.getBytes(
                        StandardCharsets.UTF_8
                )
        );
    }

    public String extractEmail(
            String token){

        Claims claims =
                Jwts.parserBuilder()
                        .setSigningKey(
                                getKey()
                        )
                        .build()
                        .parseClaimsJws(
                                token
                        )
                        .getBody();

        return claims.getSubject();
    }

    public boolean validateToken(
            String token){

        try{

            Jwts.parserBuilder()
                    .setSigningKey(
                            getKey()
                    )
                    .build()
                    .parseClaimsJws(
                            token
                    );

            return true;

        }catch(Exception e){

            return false;
        }
    }
}