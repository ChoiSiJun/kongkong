package mirframework.kongkong.exception.jwt;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import mirframework.kongkong.exception.ErrorCode;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum JwtErrorCode implements ErrorCode {

    TOKEN_EXPIRED(HttpStatus.UNAUTHORIZED, "J001", "JWT token is expired.", "Authentication token is expired."),
    INVALID_SIGNATURE(HttpStatus.UNAUTHORIZED, "J002", "JWT signature is invalid.", "Authentication token is invalid."),
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "J003", "Invalid JWT token.", "Authentication token is invalid.");

    private final HttpStatus status;
    private final String code;
    private final String message;
    private final String userMessage;
}
