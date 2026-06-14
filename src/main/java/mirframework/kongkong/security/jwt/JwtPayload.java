package mirframework.kongkong.security.jwt;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class JwtPayload {
    private String subject;
    private String name;
    private String roles;
    private String mloc;
}
