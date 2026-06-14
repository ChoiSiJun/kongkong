package mirframework.kongkong.app.member.application.port.out;

import mirframework.kongkong.app.member.domain.User;

import java.util.Optional;

/** 사용자 관련 영속성 포트 **/
public interface UserPersistencePort {

    /** 사용자 저장 **/
    public User saveUser(User user);

    /** 사용자 조회 **/
    public Optional<User> getUserById(Long id);

    /** 사용자 삭제 **/
    public void deleteUser(Long id);
}
