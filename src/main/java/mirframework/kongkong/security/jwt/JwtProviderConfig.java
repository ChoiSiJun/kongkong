package mirframework.kongkong.security.jwt;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JwtProviderConfig {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration-millis}")
    private long expirationMillis;

    @Bean
    public JwtProperties jwtProperties() {
        return JwtProperties
                .builder()
                .jwtSecret(this.jwtSecret)
                .expirationMillis(this.expirationMillis)
                .build();
    }

    @Bean
    public JwtUtil jwtUtil(JwtProperties jwtProperties) {
        return new JwtUtil(jwtProperties);
    }
}