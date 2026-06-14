package mirframework.kongkong.exception.auth;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import mirframework.kongkong.exception.ErrorCode;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum AuthErrorCode implements ErrorCode {

    AUTHENTICATION_FAILED(HttpStatus.UNAUTHORIZED, "AUTH001", "Authentication failed.", "Authentication is required."),
    ACCESS_DENIED(HttpStatus.FORBIDDEN, "AUTH002", "Access denied.", "You do not have permission to access this resource.");

    private final HttpStatus status;
    private final String code;
    private final String message;
    private final String userMessage;
}
