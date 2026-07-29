package com.generation.lojagames.security;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtService {

    private String secret = "5367566B59703373367639792F423F4528482B4D6251655468576D5A71347437";
    private Duration expiration = Duration.ofMinutes(60);

    private SecretKey signingKey;

    private SecretKey getSigningKey() {
        if (signingKey == null) {
            byte[] keyBytes = Decoders.BASE64.decode(secret);
            signingKey = Keys.hmacShaKeyFor(keyBytes);
        }
        return signingKey;
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
            .setSigningKey(getSigningKey())
            .build()
            .parseClaimsJws(token)
            .getBody();
    }

    public String extrairUsuario(String token) {
        return extractAllClaims(token).getSubject();
    }

    public Date extrairExpiracao(String token) {
        return extractAllClaims(token).getExpiration();
    }

    public boolean validarToken(String token, String usuario) {
        Claims claims = extractAllClaims(token);
        return claims.getSubject().equals(usuario)
                && claims.getExpiration().after(new Date());
    }

    public String gerarToken(String usuario) {
        Instant now = Instant.now();
        return Jwts.builder()
            .setSubject(usuario)
            .setIssuedAt(Date.from(now))
            .setExpiration(Date.from(now.plus(expiration)))
            .signWith(getSigningKey())
            .compact();
    }
}