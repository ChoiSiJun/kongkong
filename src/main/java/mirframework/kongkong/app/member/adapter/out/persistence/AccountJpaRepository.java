package mirframework.kongkong.app.member.adapter.out.persistence;


import mirframework.kongkong.app.member.adapter.out.persistence.entity.AccountEntity;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountJpaRepository extends JpaRepository<AccountEntity, Long> {

    /** 로그???�이?�로 계정?�보 가?�오�?**/
    public Optional<AccountEntity> findByLoginId(String loginId);

    /** 로그???�이??중복 체크 **/
    public boolean existsByLoginId(String loginId);

}
