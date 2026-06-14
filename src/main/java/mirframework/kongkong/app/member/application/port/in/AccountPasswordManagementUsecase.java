package mirframework.kongkong.app.member.application.port.in;

/** 계정  패스워드 관리 usecase **/
public interface AccountPasswordManagementUsecase {

        /** 패스워드 변경 **/
        public void changePassword(Long id, String newPassword);

        /** 비밀번호 재설정 **/
        public void resetPassword(Long id, String newPassword);
}
