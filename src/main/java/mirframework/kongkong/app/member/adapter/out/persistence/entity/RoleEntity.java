package mirframework.kongkong.app.member.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Table(name = "role")
public class RoleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;    //권한 고유 아이디

    @Column
    private String roleCode; //권한 코드 (예: USER, ADMIN)

    @Column
    private String roleName; //권한 이름 (예: ROLE_USER, ROLE_ADMIN)

    @Column
    private String description; //권한 설명
}
