package mirframework.kongkong.app.member.adapter.out.persistence.entity;


import jakarta.persistence.*;
import lombok.*;
import mirframework.kongkong.app.common.adapater.out.persistence.BaseEntity;

import java.util.List;


/** 계정 ?�티??**/
@Entity
@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Table(name = "account")
public class AccountEntity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;    //계정 고유 ?�이??

    @Column(nullable = false, unique = true)
    private String loginId;     //로그???�이??

    private String password;    //비�?번호

    private String status;      // 계정 ?�태 (active, locked, expired)

    @ManyToMany
    @JoinTable(
            name = "account_role",
            joinColumns = @JoinColumn(name = "account_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private List<RoleEntity> roles;   //계정 권한

    private int loginFailCount; // 로그???�패 ?�수

    private String lastLoginIp; // 마�?�?로그??IP

    private String lastLoginDate; // 마�?�?로그???�짜

    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity userEntity; // ?�용??고유 ?�이??(UserEntity?� ?��?)
}
