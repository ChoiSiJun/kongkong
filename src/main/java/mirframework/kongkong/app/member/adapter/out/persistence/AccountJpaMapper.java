package mirframework.kongkong.app.member.adapter.out.persistence;


import mirframework.kongkong.app.member.adapter.out.persistence.entity.AccountEntity;
import mirframework.kongkong.app.member.adapter.out.persistence.entity.RoleEntity;
import mirframework.kongkong.app.member.adapter.out.persistence.entity.UserEntity;
import mirframework.kongkong.app.member.domain.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/** Mapper Domain < -> Jpa Entity **/
@Mapper(componentModel = "spring")
public abstract class AccountJpaMapper {

    abstract Account toDomain(AccountEntity accountEntity);

    @Mapping(target = "id", source = "account.id")
    @Mapping(target = "userEntity", source = "userEntity")
    @Mapping(target = "roles", source = "roleEntities")
    abstract AccountEntity toEntity(Account account , UserEntity userEntity , List<RoleEntity> roleEntities);
}
