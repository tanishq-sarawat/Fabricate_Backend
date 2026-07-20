package com.fabricate.core.util;

import com.fabricate.modules.identity.model.Role;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
@Data
public class JwtUtil {
    public final SecretKey key;

    public JwtUtil(@Value("U3VwZXJTZWNyZXRLZXlGb3JNYXN0ZXJCYXNlNjRFbmNvZGluZ1NoYTI1Ng==") String secretKeyBase64) {
        byte[] keyBytes = Decoders.BASE64.decode(secretKeyBase64);
        this.key = Keys.hmacShaKeyFor(keyBytes);
    }
    private final long expiration = 1000 * 60 * 60 * 24;

    public String generateToken(String email,Role role) {
        Map<String,Object> claims = new HashMap<>();
        claims.put("role",role.name());

        return Jwts.builder()
                .claims(claims)
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(key)
                .compact();
    }
    public String extractRole(String token) {
        return getClaims(token).get("role").toString();
    }
    public String extractEmail(String token) {
        return getClaims(token).getSubject();
    }
    public boolean isExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }
    public Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();

    }
}
