package mirframework.kongkong.app.member.application;

import lombok.RequiredArgsConstructor;
import mirframework.kongkong.app.member.application.port.in.AuthenticationUseCase;
import mirframework.kongkong.app.member.application.port.out.AccountPersistencePort;
import mirframework.kongkong.app.member.application.port.out.CryptoPort;
import mirframework.kongkong.app.member.domain.Account;
import mirframework.kongkong.app.member.domain.Role;
import mirframework.kongkong.exception.business.BusinessErrorCode;
import mirframework.kongkong.exception.business.BusinessException;
import mirframework.kongkong.security.jwt.JwtPayload;
import mirframework.kongkong.security.jwt.JwtUtil;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.stream.Collectors;

/** 계정 ?�증 관???�비??**/
@Service
@RequiredArgsConstructor
public class AuthenticationService implements AuthenticationUseCase {

    //JWT Util
    private final JwtUtil jwtUtil;

    //계정 영속성 포트
    private final AccountPersistencePort accountPersistencePort;

    //계정 암호화 포트
    private final CryptoPort cryptoPort;

    ///로그인
    @Override
    public String login(String loginId, String password) {

        //1. 로그인 아이디로 계정 조회
        Optional<Account> accountOptional = accountPersistencePort.getAccountByLoginId(loginId);

        //2. 계정 존재 여부 체크
        if(accountOptional.isEmpty()){
             throw BusinessException.of(BusinessErrorCode.ACCOUNT_NOT_FOUND);
        }

        Account account = accountOptional.get();
        
        //3. 비밀번호 일치 여부 체크
        if(!cryptoPort.matchesHashedPassword(password,account.getPassword())){
            throw BusinessException.of(BusinessErrorCode.PASSWORD_NOT_MATCH);
        }

        //4. JWT 페이로드 생성
        JwtPayload jwtPayload = JwtPayload.builder()
                .subject(account.getId().toString())
                .roles(account.getRoles().stream()
                        .map(Role::getRoleCode)
                        .collect(Collectors.joining(",")))
                .mloc("MIRL")
                .name("MIRTECH")
                .build();


        return jwtUtil.generateToken(jwtPayload);
    }
}
