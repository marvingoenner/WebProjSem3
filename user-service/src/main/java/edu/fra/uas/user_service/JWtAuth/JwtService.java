package edu.fra.uas.user_service.JWtAuth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.util.Date;
import java.security.Key;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
    private static final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 24; // 1 day
    private final String secretKey = "MySuperSecretKey";

    public String generateToken(Long userId) {
        return Jwts.builder()
                .setSubject(String.valueOf(userId)) // Embed user ID in the token
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key)
                .compact();
    }

    public Long validateTokenAndGetUserId(String token) {
        return Long.parseLong(Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject()); // Extract user ID from the token
    }

    public Long validateToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                .setSigningKey(key) // Your secret key
                .build()
                .parseClaimsJws(token)
                .getBody();

            return Long.parseLong(claims.getSubject()); // Extract user ID from the token
        } catch (Exception e) {
            throw new RuntimeException("Invalid Token");
        }
    }
}