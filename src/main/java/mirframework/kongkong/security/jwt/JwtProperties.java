package mirframework.kongkong.security.jwt;

import io.jsonwebtoken.security.Keys;
import lombok.Builder;
import lombok.Getter;

import java.nio.charset.StandardCharsets;
import java.security.Key;

/**
 * JWT 관련 설정값을 담는 클래스
 * - application.yml이나 Config Server에서 가져온 값을 이 클래스에 매핑
 * - Jasypt로 암호화된 값 복호화 후 사용 가능
 */
@Getter
@Builder
public class JwtProperties {

    /** JWT 서명용 비밀키 (HMAC 또는 RSA key) */
    private String jwtSecret;

    /** JWT 발급자 */
    @Builder.Default
    private String jwtIssuer = "mirtech";

    /** JWT 대상자(Audience), 보통 서비스 이름이나 클라이언트 ID */
    @Builder.Default
    private String jwtAudience = "liberty-cloud";

    /** 토큰 만료 시간 (밀리초 단위) */
    @Builder.Default
    private final Long expirationMillis = 1800000L;

    /** JWT 발급 시 사용되는 헤더 이름, 기본 "Authorization" */
    @Builder.Default
    private String tokenHeader = "Authorization";

    /** JWT 스킴, 기본 "Bearer" */
    @Builder.Default
    private String tokenPrefix = "Bearer";

    /** Refresh Token 만료 시간 (밀리초 단위), 필요 시 사용 */
    @Builder.Default
    private Long refreshExpirationMillis = 604800000L;

    /** 토큰 서명 알고리즘, 기본 HS256 (HMAC-SHA256) */
    @Builder.Default
    private String algorithm = "HS256";


    public Key getSigningKey() {
        if ("HS256".equalsIgnoreCase(this.algorithm)) {
            return Keys.hmacShaKeyFor(this.jwtSecret.getBytes(StandardCharsets.UTF_8));
        }
        throw new RuntimeException("Unsupported algorithm: " + this.algorithm);
    }
}
