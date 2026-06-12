package com.purushotam.LinkedInProject.userService.service;


import com.purushotam.LinkedInProject.userService.entity.UsersEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JWTService {
    @Value("${jwt.seceretKey}")
    private String jwtSeceretKey;

    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtSeceretKey.getBytes());
    }

    public String getToken(UsersEntity user){
        return Jwts.builder()
                .setSubject(user.getId().toString())
                .claim("email",user.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000*60*5))
                .signWith(getSecretKey())
                .compact();
    }

    public  Long getUserIdFromToken(String token){
        Claims claims =  Jwts.parserBuilder()
                .setSigningKey(getSecretKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        return Long.valueOf(claims.getSubject());
    }
}
