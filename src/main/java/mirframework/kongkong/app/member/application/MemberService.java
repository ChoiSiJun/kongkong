package mirframework.kongkong.app.member.application;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import mirframework.kongkong.app.member.application.port.in.MemberManagementUseCase;
import mirframework.kongkong.app.member.application.port.in.command.MemberRegisterCommand;
import mirframework.kongkong.app.member.application.mapper.MemberDomainMapper;
import mirframework.kongkong.app.member.domain.Account;
import mirframework.kongkong.app.member.domain.Role;
import mirframework.kongkong.app.member.domain.User;
import mirframework.kongkong.app.member.application.port.out.AccountPersistencePort;
import mirframework.kongkong.app.member.application.port.out.CryptoPort;
import mirframework.kongkong.app.member.application.port.out.RolePersistencePort;
import mirframework.kongkong.app.member.application.port.out.UserPersistencePort;
import mirframework.kongkong.exception.business.BusinessErrorCode;
import mirframework.kongkong.exception.business.BusinessException;
import org.springframework.stereotype.Service;

import java.util.List;


/** 계정 관리 서비스 **/
@Service
@Transactional
@RequiredArgsConstructor
public class MemberService implements MemberManagementUseCase {

    //계정 영속성 포트
    private final AccountPersistencePort accountPersistencePort;

    //유저 영속성 포트
    private final UserPersistencePort userPersistencePort;

    //역할 영속성 포트
    private final RolePersistencePort rolePersistencePort;

    //계정 암호화 포트
    private final CryptoPort cryptoPort;

    //계정 Command -> domain mapper
    private final MemberDomainMapper memberDomainMapper;

    ///계정 생성
    @Override
    public Long registerMember(MemberRegisterCommand memberRegisterCommand) {

        //1. 중복 아이디 체크
        if(accountPersistencePort.existsByLoginId(memberRegisterCommand.loginId())){
            throw BusinessException.of(BusinessErrorCode.ACCOUNT_ALREADY_EXISTS,memberRegisterCommand.loginId());
        }
        //2.비밀번호 암호화
        String hashedPassword = cryptoPort.hashedPassword(memberRegisterCommand.password());

        //3. 도메인으로 변경
        User user = memberDomainMapper.toUserDomain(memberRegisterCommand);
        Account account = memberDomainMapper.toAccountDomain(memberRegisterCommand, hashedPassword);

        //4. 권한 찾기.
        List<Role> roleList = memberRegisterCommand.roleIdList().stream()
                .map(roleId -> rolePersistencePort.getRoleById(Long.valueOf(roleId))
                        .orElseThrow(() -> BusinessException.of(BusinessErrorCode.ROLE_NOT_FOUND, roleId)))
                .toList();


        //5. 유저 저장
        User savedUser = userPersistencePort.saveUser(user);

        //6. 계정 저장
        return accountPersistencePort.saveAccount(account , savedUser , roleList);
    }

    ///계정 삭제
    @Override
    public void withdrawMember(Long id) {

        //1. 계정 조회
        Account account = accountPersistencePort.getAccountById(id)
                .orElseThrow(() -> BusinessException.of(BusinessErrorCode.ACCOUNT_NOT_FOUND, id));

        //2. 계정 삭제
        accountPersistencePort.deleteAccount(account.getId());
    }
}
