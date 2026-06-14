package mirframework.kongkong.app.member.adapter.in.api;



import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import mirframework.kongkong.app.member.adapter.in.api.dto.AuthenticationRequest;
import mirframework.kongkong.app.member.application.port.in.AuthenticationUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/account/authentication")
public class AuthenticationController {

    /** 인증 유스케이스 **/
    private final AuthenticationUseCase authenticationUseCase;

    /** 로그인 **/
    @PostMapping
    public ResponseEntity<String> login(@RequestBody @Valid AuthenticationRequest request){
        String jwt = authenticationUseCase.login(request.getLoginId(),request.getPassword());
        return ResponseEntity.ok(jwt);
    }
}
