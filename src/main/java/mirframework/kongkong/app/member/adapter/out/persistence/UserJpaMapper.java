package mirframework.kongkong.app.member.adapter.out.persistence;


import mirframework.kongkong.app.member.adapter.out.persistence.entity.UserEntity;
import mirframework.kongkong.app.member.domain.User;
import org.mapstruct.Mapper;

/** Mapper Domain < -> Jpa Entity **/
@Mapper(componentModel = "spring")
public interface UserJpaMapper {

    User toDomain(UserEntity userEntity);

    UserEntity toEntity(User user);
}
