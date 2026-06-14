package mirframework.kongkong.app.member.adapter.in.api.dto;

import lombok.Data;
import lombok.NonNull;

/** 회원 등록 요청 DTO **/
@Data
public class MemberRegisterRequest {

    ///계정 정보
    @NonNull
    private String loginId;     //로그인 아이디

    @NonNull
    private String password;    //비밀번호

    @NonNull
    private String roles;   //계정 권한

    ///사용자 정보
    @NonNull
    private String name;            //사용자 이름
    private String email;           //사용자 이메일
    private String phone;           //사용자 전화번호
    private String personalPhone;   //사용자 개인 전화번호
    private String position;        //사용자 직급
    private String department;      //사용자 부서
    private String note;            //사용자 비고

}
