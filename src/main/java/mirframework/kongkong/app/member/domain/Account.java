package mirframework.kongkong.app.member.domain;

import lombok.*;

import java.util.List;

/** 계정 도메인 **/
@Getter
@ToString
@Builder
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Account {
    private Long id;            //계정 고유 아이디
    private String loginId;     //로그인 아이디
    private String password;    //비밀번호
    private String status;      // 계정 상태 (active, locked, expired)
    private int loginFailCount; // 로그인 실패 횟수
    private String lastLoginIp; // 마지막 로그인 IP
    private String lastLoginDate; // 마지막 로그인 날짜
    private List<Role> roles;   //계정 권한
}
