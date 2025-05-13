package com.bp.bpstore.common.security;
import com.bp.bpstore.config.JwtConfig;
import com.bp.bpstore.domain.user.entity.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Date;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtUtil {

    private final JwtConfig jwtConfig;

    /* JWT 생성 */
    public String generateToken(UserEntity user) {
        return Jwts.builder()
                .setSubject(user.getUserId())
                .claim("userId", user.getUserId())
                .claim("userName", user.getUserName())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtConfig.getExpiration())) // 1시간 후 만료
                .signWith(Keys.hmacShaKeyFor(jwtConfig.getSecret().getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    /* JWT 검증 및 Claims 추출 */
    private Claims extractClaims(String token) {
        JwtParser jwtParser = Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(jwtConfig.getSecret().getBytes()))
                .build();

        return jwtParser.parseClaimsJws(token).getBody();
    }

    /* JWT에서 사용자 ID 추출 */
    public String extractUserId(String token) {
        Claims claims = extractClaims(token);

        String userId = claims.getSubject();

        if(userId == null) {
            userId = claims.get("userId", String.class);
        }
        return userId;

        //return extractClaims(token).getSubject();
    }

    /* JWT 만료 여부 확인 */
    public boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }

    /* JWT 유효성 검사 */
    public boolean validationToken(String token, UserDetails userDetails) {
        String userId = extractUserId(token);
        return (userId.equals(userDetails.getUsername()) && !isTokenExpired(token));

    }

}
