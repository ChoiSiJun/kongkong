package mirframework.kongkong.app.member.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mirframework.kongkong.app.member.adapter.out.persistence.entity.RoleEntity;
import mirframework.kongkong.app.member.application.port.out.RolePersistencePort;
import mirframework.kongkong.app.member.domain.Role;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/** * ??�� JPA ?�댑??**/
@Slf4j
@Repository
@RequiredArgsConstructor
public class RoleJpaAdapter implements RolePersistencePort
{
    // ??�� Jpa Repository
    private final RoleJpaRepository roleJpaRepository;

    // ??�� Jpa Mapper
    private final RoleJpaMapper roleJpaMapper;

    /** ??�� ?�??**/
    @Override
    public Role saveRole(Role role) {
        RoleEntity roleEntity = roleJpaMapper.toEntity(role);
        return roleJpaMapper.toDomain(roleJpaRepository.save(roleEntity));
    }

    /** ??�� 리스??/
    public Iterable<Role> getAllRoles() {
        return roleJpaRepository.findAll()
                .stream()
                .map(roleJpaMapper::toDomain)
                .toList();
    }

    /** ??�� 조회 **/
    @Override
    public Optional<Role> getRoleById(Long id) {
        return roleJpaRepository.findById(id)
                .map(roleJpaMapper::toDomain);
    }

    /** ??�� ??�� **/
    @Override
    public void deleteRole(Long id) {
        roleJpaRepository.deleteById(id);
    }

}
