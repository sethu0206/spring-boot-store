package com.codewithmosh.store.service;

import com.codewithmosh.store.entities.User;
import com.codewithmosh.store.repositories.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
//@AllArgsConstructor
public class JwtService {
    @Value("${spring.jwt.secret}")
    private String secret;

    private UserRepository userRepository;

    public JwtService(
            @Value("${spring.jwt.secret}") String secret,
            UserRepository userRepository) {
        this.secret = secret;
        this.userRepository = userRepository;
    }

    public String generateAccessToken(String email) {
        long expiration = 900*1000L;
//       return Jwts.builder()
//               .subject(email)
//               .issuedAt(new Date())
//               .expiration(new Date(System.currentTimeMillis() + 86400000))
//               .signWith(Keys.hmacShaKeyFor(secret.getBytes())).compact();
        return generateToken(email,expiration);
    }

    public String generateRefreshToken(String email) {
        long expiration = 604800*1000L;
//       return Jwts.builder()
//               .subject(email)
//               .issuedAt(new Date())
//               .expiration(new Date(System.currentTimeMillis() + 86400000))
//               .signWith(Keys.hmacShaKeyFor(secret.getBytes())).compact();
        return generateToken(email,expiration);
    }

    public boolean validateToken(String token) {
        try{
            var claims= getClaims(token);
            return claims.getExpiration().after(new Date());
        } catch (Exception e) {
            return false;
        }

    }

    public String generateToken(String email,long tokenExpiration) {
//       this.userRepository = new;
        var user=userRepository.findByEmail(email);
        return Jwts.builder()
                .subject(email)
                .claim("role", user.getRole())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + tokenExpiration))
                .signWith(Keys.hmacShaKeyFor(secret.getBytes())).compact();
    }
    public Claims getClaims(String token)

    {
        return Jwts
                .parser()
                .verifyWith(Keys.hmacShaKeyFor(secret.getBytes()))
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
