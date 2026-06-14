package mirframework.kongkong.app.member.application.port.out;



import mirframework.kongkong.app.member.domain.Account;
import mirframework.kongkong.app.member.domain.Role;
import mirframework.kongkong.app.member.domain.User;

import java.util.List;
import java.util.Optional;


public interface AccountPersistencePort {


    /** 로그인 아이디로 계정 조회 **/
    public Optional<Account> getAccountByLoginId(String loginId);

   /** 계정 조회 **/
    public Optional<Account> getAccountById(Long id);

    /** 계정 저장 **/
    Long saveAccount(Account account , User user , List<Role> roles);

    /** 계정 삭제 **/
    void deleteAccount(Long id);

    /** 로그인 아이디 중복 체크 **/
    boolean existsByLoginId(String loginId);
}
