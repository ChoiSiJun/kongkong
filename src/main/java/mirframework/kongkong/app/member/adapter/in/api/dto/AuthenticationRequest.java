package mirframework.kongkong.app.member.adapter.in.api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuthenticationRequest {

    @NotBlank
    private String loginId;

    @NotBlank
    private String password;
}
