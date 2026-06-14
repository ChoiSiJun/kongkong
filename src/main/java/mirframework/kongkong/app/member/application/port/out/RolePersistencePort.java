package mirframework.kongkong.app.member.application.port.out;

import mirframework.kongkong.app.member.domain.Role;
import java.util.Optional;

/** 역할 관련 영속성 포트 **/
public interface RolePersistencePort {

        /** 역할 저장 **/
        public Role saveRole(Role role);

        /** 역할 조회 **/
        public Optional<Role> getRoleById(Long id);

        /** 역할 삭제 **/
        public void deleteRole(Long id);
}
