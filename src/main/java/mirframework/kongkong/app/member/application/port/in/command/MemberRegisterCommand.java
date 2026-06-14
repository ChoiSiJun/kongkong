package mirframework.kongkong.app.member.application.port.in.command;

import io.jsonwebtoken.lang.Assert;

import java.util.List;

/** 회원등록 Command **/
public record MemberRegisterCommand(
      String loginId,
      String password,
      List<String> roleIdList,
      String name,
      String email,
      String phone,
      String personalPhone,
      String position,
      String department,
      String note
) {
    public MemberRegisterCommand {
        Assert.hasText(loginId, "로그인 아이디는 필수값입니다.");
        Assert.hasText(password, "비밀번호는 필수값입니다.");
        Assert.isTrue(password.length() >= 8, "비밀번호는 8자 이상이어야 합니다.");
        Assert.notEmpty(roleIdList, "계정 권한은 필수값입니다.");
    }
}
