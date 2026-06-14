package mirframework.kongkong.app.member.domain;

import lombok.*;

@Getter
@ToString
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Role {
    private String roleCode;   //권한 코드 (예: ROLE_ADMIN, ROLE_USER)
    private String roleName;   //권한 이름 (예: 관리자, 일반 사용자)
    private String description; //권한 설명

}
