package mirframework.kongkong.app.member.adapter.out.persistence;

import lombok.NonNull;
import mirframework.kongkong.app.member.adapter.out.persistence.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/** 권한 JPA Repository**/
public interface RoleJpaRepository extends JpaRepository<RoleEntity, Long> {

     /** 권한 코드�?조회 **/
    public Optional<RoleEntity> findByRoleCode(String roleCode);

    /** 권한 리스??가?�오�?**/
    @Override
    @NonNull
    public List<RoleEntity> findAll();

}
