package kg.isagulova.to_do_app.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

/*
JwtService — сервис для работы с JWT-токенами.
 Основные функции:
 1. generateToken(String email) — создаёт JWT-токен с указанным email в качестве субъекта,
    с временем жизни 24 часа и подписью на основе секретного ключа.
 2. validateToken(String token) — проверяет валидность токена (подпись и корректность формата).
 3. extractEmail(String token) — извлекает email (subject) пользователя из токена.
 Используется JwtAuthenticationFilter для аутентификации пользователей через JWT.
*/

@Service
public class JwtService {

    private static final String SECRET_KEY = "MySuperSecretKeyForJwtGeneration12345"; // минимум 256 бит
    private static final long EXPIRATION_MS = 24 * 60 * 60 * 1000; // 24 часа

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_MS))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(getSigningKey()).build().parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public String extractEmail(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
