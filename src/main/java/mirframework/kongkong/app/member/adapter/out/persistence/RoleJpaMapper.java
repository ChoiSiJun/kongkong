package mirframework.kongkong.app.member.adapter.out.persistence;

import mirframework.kongkong.app.member.adapter.out.persistence.entity.RoleEntity;
import mirframework.kongkong.app.member.domain.Role;
import org.mapstruct.Mapper;

/** Mapper Domain < -> Jpa Entity **/
@Mapper(componentModel = "spring")
public interface RoleJpaMapper {

    /** Entity -> Domain **/
    Role toDomain(RoleEntity entity);

    /** Domain -> Entity **/
    RoleEntity toEntity(Role role);
}
