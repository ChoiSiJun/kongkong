package mirframework.kongkong.app.member.adapter.in.api.mapper;


import mirframework.kongkong.app.member.adapter.in.api.dto.MemberRegisterRequest;
import mirframework.kongkong.app.member.application.port.in.command.MemberRegisterCommand;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Arrays;
import java.util.List;

/** 계정 Request -> command Mapper */
@Mapper(componentModel = "spring")
public interface MemberApiMapper {

    /** 회원가입 Request -> 계정등록 Command 변환 **/
    @Mapping(target = "roleIdList", expression = "java(toRoleIdList(request.getRoles()))")
    public MemberRegisterCommand toCommand(MemberRegisterRequest request);

    default List<String> toRoleIdList(String roles) {
        return Arrays.stream(roles.split(","))
                .map(String::trim)
                .filter(role -> !role.isEmpty())
                .toList();
    }

}
