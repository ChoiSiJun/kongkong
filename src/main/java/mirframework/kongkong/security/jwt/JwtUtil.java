package mirframework.kongkong.security.jwt;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.SignatureException;
import mirframework.kongkong.exception.jwt.JwtErrorCode;
import mirframework.kongkong.exception.jwt.JwtValidationException;


import javax.crypto.SecretKey; // SecretKey 캐스팅을 위해 추가

import java.util.Date;

/**
 * JWT 유틸리티 클래스
 */
public class JwtUtil {

    private final JwtProperties jwtProperties;

    public JwtUtil(JwtProperties prop) {
        if (prop == null || prop.getJwtSecret() == null || prop.getJwtSecret().isEmpty()) {
            throw new IllegalArgumentException("JwtProperties and its secret must be valid.");
        }
        this.jwtProperties = prop;
    }

    /**
     * JWT 생성 (인스턴스 메서드)
     */
    public String generateToken(JwtPayload payload) {
        if (payload.getSubject() == null || payload.getSubject().isEmpty()) {
            throw new IllegalArgumentException("Subject (user identifier) cannot be null or empty.");
        }

        try {
            // Jwts.builder()를 사용하여 Claims 설정
            var builder = Jwts.builder()
                    .subject(payload.getSubject())
                    .claim("name", payload.getName())
                    .claim("roles", payload.getRoles())
                    .claim("mloc", payload.getMloc());

            return builder
                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis() + jwtProperties.getExpirationMillis()))
                    .signWith(jwtProperties.getSigningKey())
                    .compact();
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate JWT token", e);
        }
    }

    /**
     * JWT Payload 추출
     * 이 메서드 호출 시 JWT의 서명 검증, 만료 시간 확인 등 모든 유효성 검사가 자동으로 수행됩니다.
     */
    public JwtPayload getPayload(String token) {

        try {
            Claims claims = Jwts.parser() // parserBuilder() -> parser()로 변경 (0.12.x)
                    .verifyWith((SecretKey) jwtProperties.getSigningKey())
                    .build()
                    .parseSignedClaims(token) //
                    .getPayload();

            return JwtPayload.builder()
                    .subject(claims.getSubject())
                    .name(claims.get("name", String.class))
                    .mloc(claims.get("mloc", String.class))
                    .roles(claims.get("ownerType", String.class))
                    .build();
        } catch (ExpiredJwtException e) {
            throw JwtValidationException.of(JwtErrorCode.TOKEN_EXPIRED, e);
        } catch (SignatureException e) {
            throw JwtValidationException.of(JwtErrorCode.INVALID_SIGNATURE, e);
        } catch (JwtException e) {
            throw JwtValidationException.of(JwtErrorCode.INVALID_TOKEN, e);
        }
    }
}
