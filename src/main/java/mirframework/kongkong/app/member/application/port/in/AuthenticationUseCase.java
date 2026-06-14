package mirframework.kongkong.app.member.application.port.in;


/** 인증 Use Case **/
public interface AuthenticationUseCase {

    /** 로그인 **/
    public String login(String loginId, String password);
}
