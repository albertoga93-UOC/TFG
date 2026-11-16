package com.tfg.reservadeportivas.auth.service;

import com.tfg.reservadeportivas.user.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private final String SECRET_KEY;

    public JwtService(@Value("${JWT_SECRET}") String SECRET_KEY) {
        this.SECRET_KEY = SECRET_KEY;
    }

    private SecretKey getSingningKey(){
        byte[] keyBytes = Decoders.BASE64URL.decode(SECRET_KEY);

        System.out.println("Longitud de SECRET_KEY: " + SECRET_KEY.length());
        System.out.println("Bytes decodificados: " + keyBytes.length);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(User user){
        long now = System.currentTimeMillis();
        long expiration = now + (1000 * 60 * 60 * 2);

        return Jwts.builder()
                .subject(user.getEmail())
                .claim("rol", user.getRol().name())
                .claim("id", user.getId())
                .issuedAt(new Date(now))
                .expiration(new Date(expiration))
                .signWith(getSingningKey())
                .compact();
    }

    private Claims getClaims(String token){
        return Jwts.parser()
                .verifyWith(getSingningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getEmail(String token){
        return getClaims(token).getSubject();
    }

    public String getId(String token){
        return getClaims(token).getId();
    }

    public boolean isExpiredToken(String token){
        return getClaims(token).getExpiration().before(new Date());
    }

    public boolean isValidToken(String token, UserDetails user){
        final String email = getEmail(token);
        return email.equals(user.getUsername()) && !isExpiredToken(token);
    }


}
