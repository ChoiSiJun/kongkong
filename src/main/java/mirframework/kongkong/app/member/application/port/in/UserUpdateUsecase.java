package mirframework.kongkong.app.member.application.port.in;

import mirframework.kongkong.app.member.application.port.in.command.UserUpdateCommand;
import mirframework.kongkong.app.member.domain.User;

/** 회원 정보 업데이트 Use Case **/
public interface UserUpdateUsecase {

    /** 회원 정보 업데이트 **/
    User updateUserInfo(UserUpdateCommand userUpdateCommand);

}
