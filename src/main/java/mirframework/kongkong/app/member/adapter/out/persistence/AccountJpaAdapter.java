package mirframework.kongkong.app.member.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import mirframework.kongkong.app.member.adapter.out.persistence.entity.AccountEntity;
import mirframework.kongkong.app.member.adapter.out.persistence.entity.RoleEntity;
import mirframework.kongkong.app.member.adapter.out.persistence.entity.UserEntity;
import mirframework.kongkong.app.member.application.port.out.AccountPersistencePort;
import mirframework.kongkong.app.member.domain.Account;
import mirframework.kongkong.app.member.domain.Role;
import mirframework.kongkong.app.member.domain.User;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Slf4j
@Repository
@RequiredArgsConstructor
public class AccountJpaAdapter implements AccountPersistencePort {

    //계정 Jpa Repository
    private final AccountJpaRepository accountJpaRepository;

    //계정 Jpa Mapper
    private final AccountJpaMapper accountJpaMapper;

    //?��? Jpa Mapper
    private final UserJpaMapper userJpaMapper;

    private final RoleJpaMapper roleJpaMapper;

    /** 로그???�이?�로 계정 조회 */
    @Override
    public Optional<Account> getAccountByLoginId(String loginId) {
        return accountJpaRepository.findByLoginId(loginId).map(accountJpaMapper::toDomain);
    }

    @Override
    public Optional<Account> getAccountById(Long id) {
        return accountJpaRepository.findById(id).map(accountJpaMapper::toDomain);
    }

    /** 계정 ?�??*/
    @Override
    public Long saveAccount(Account account , User user , List<Role> roles) {

        UserEntity userEntity = userJpaMapper.toEntity(user);
        List<RoleEntity> roleEntities = roles.stream()
                .map(roleJpaMapper::toEntity)
                .toList();
        AccountEntity accountEntity = accountJpaMapper.toEntity(account , userEntity , roleEntities);

        accountJpaRepository.save(accountEntity);
        return accountEntity.getId();
    }

    /** 계정 ??�� */
    @Override
    public void deleteAccount(Long id) {
        accountJpaRepository.deleteById(id);
    }

    /** 로그???�이??중복 체크 */
    @Override
    public boolean existsByLoginId(String loginId) {
        return accountJpaRepository.existsByLoginId(loginId);
    }
}
