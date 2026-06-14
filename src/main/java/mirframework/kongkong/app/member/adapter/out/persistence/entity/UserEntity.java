package mirframework.kongkong.app.member.adapter.out.persistence.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Table(name = "user")
public class UserEntity {

    @Id
    private Long id;              //사용자 고유 아이디
    private String name;            //사용자 이름
    private String email;           //사용자 이메일
    private String phone;           //사용자 전화번호
    private String personalPhone;   //사용자 개인 전화번호
    private String position;        //사용자 직급
    private String department;      //사용자 부서
    private String note;            //사용자 비고
}
