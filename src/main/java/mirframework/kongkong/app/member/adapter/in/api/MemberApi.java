package mirframework.kongkong.app.member.adapter.in.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import mirframework.kongkong.app.member.adapter.in.api.dto.MemberRegisterRequest;
import mirframework.kongkong.app.member.application.port.in.MemberManagementUseCase;
import mirframework.kongkong.app.member.adapter.in.api.mapper.MemberApiMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/members")
public class MemberApi {


    /** 계정 관리 유스케이스 **/
    private final MemberManagementUseCase accountManagementUseCase;

    /** Request -> Command mapper **/
    private final MemberApiMapper memberApiMapper;

    /** 계정 생성 **/
    @PostMapping
    public ResponseEntity<Long> registerMember(@Valid @RequestBody MemberRegisterRequest request) {
        Long accountId = accountManagementUseCase.registerMember(memberApiMapper.toCommand(request) );
        return ResponseEntity.ok(accountId);
    }

    /** 계정 삭제 **/
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> withdrawMember(@PathVariable Long id) {
        accountManagementUseCase.withdrawMember(id);
        return ResponseEntity.ok().build();
    }
}
