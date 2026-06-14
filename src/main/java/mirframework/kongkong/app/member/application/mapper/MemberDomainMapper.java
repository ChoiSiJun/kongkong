package mirframework.kongkong.app.member.application.mapper;

import mirframework.kongkong.app.member.application.port.in.command.MemberRegisterCommand;
import mirframework.kongkong.app.member.domain.Account;
import mirframework.kongkong.app.member.domain.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MemberDomainMapper {

    /** ?�원 가??커맨?��? User ?�메?�으�?매핑 **/
    public User toUserDomain(MemberRegisterCommand command);

    /** ?�원 가??커맨?��? Account ?�메?�으�?매핑 **/
    @Mapping(target = "password", source = "password")
    public Account toAccountDomain(MemberRegisterCommand command , String password);

}
