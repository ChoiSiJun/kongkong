package mirframework.kongkong.app.member.application.port.in;


import mirframework.kongkong.app.member.application.port.in.command.MemberRegisterCommand;

/** 멤버 관리 Use Case **/
public interface MemberManagementUseCase {

    /** 멤버 가입 **/
    public Long registerMember(MemberRegisterCommand memberRegisterCommand);

    /** 멤버 탈퇴 **/
    public void withdrawMember(Long id);

}
