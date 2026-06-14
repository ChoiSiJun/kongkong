package mirframework.kongkong.exception.business;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import mirframework.kongkong.exception.ErrorCode;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum BusinessErrorCode implements ErrorCode {

    ACCOUNT_NOT_FOUND(HttpStatus.NOT_FOUND, "A001", "Account not found.", "Account does not exist."),
    ACCOUNT_ALREADY_EXISTS(HttpStatus.CONFLICT, "A002", "Account already exists: %s", "Account already exists."),

    ROLE_NOT_FOUND(HttpStatus.NOT_FOUND, "A101", "Role not found: %s", "Role does not exist."),
    ROLE_ALREADY_EXISTS(HttpStatus.CONFLICT, "A102", "Role already exists: %s", "Role already exists."),

    ASSIGNMENT_NOT_FOUND(HttpStatus.NOT_FOUND, "A201", "Assignment not found: %s", "Assignment does not exist."),
    ASSIGNMENT_ALREADY_EXISTS(HttpStatus.CONFLICT, "A202", "Assignment already exists: %s", "Assignment already exists."),

    PASSWORD_NOT_MATCH(HttpStatus.UNAUTHORIZED, "A301", "Password does not match.", "Password does not match."),

    REQUIRED_VALUE_MISSING(HttpStatus.BAD_REQUEST, "B1001", "Required value is missing: %s", "Required value is missing."),
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "B1002", "Invalid input value.", "Invalid input value."),

    DOMAIN_RULE_VIOLATION(HttpStatus.BAD_REQUEST, "B3001", "Domain rule violation.", "Request is not allowed."),
    INVALID_DOMAIN_STATE(HttpStatus.BAD_REQUEST, "B3002", "Invalid domain state.", "Operation is not allowed in the current state.");

    private final HttpStatus status;
    private final String code;
    private final String message;
    private final String userMessage;

    public String getLogMessage(Object... args) {
        return (args == null || args.length == 0) ? this.message : String.format(this.message, args);
    }
}
