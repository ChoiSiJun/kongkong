package mirframework.kongkong.exception.system;

import lombok.Getter;

import mirframework.kongkong.exception.ErrorCode;
import org.springframework.http.HttpStatus;

@Getter
public enum SystemErrorCode implements ErrorCode {

    RUNTIME_EXCEPTION(HttpStatus.INTERNAL_SERVER_ERROR, "E0000", "Unexpected server error.", "Unexpected server error occurred."),
    NO_RESOURCE_FOUND(HttpStatus.NOT_FOUND, "E0001", "API path does not exist.", "Requested resource does not exist."),
    OPERATION_FAILED(HttpStatus.BAD_REQUEST, "E0002", "%s operation failed.", "Operation failed."),

    DB_ACCESS_FAIL(HttpStatus.SERVICE_UNAVAILABLE, "E2001", "Database access failed.", "Temporary server error occurred."),
    CACHE_ACCESS_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "E2002", "Cache access failed.", "Temporary server error occurred."),
    EXTERNAL_API_ERROR(HttpStatus.SERVICE_UNAVAILABLE, "E2003", "External API call failed.", "Temporary external service error occurred."),
    FILE_STORAGE_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "E2004", "File storage failed.", "File processing failed."),
    NETWORK_ERROR(HttpStatus.GATEWAY_TIMEOUT, "E2005", "Network error occurred.", "Temporary network error occurred."),
    TIMEOUT_ERROR(HttpStatus.REQUEST_TIMEOUT, "E2006", "Request timed out.", "Request timed out."),
    DEPENDENCY_FAILURE(HttpStatus.INTERNAL_SERVER_ERROR, "E2007", "Internal dependency failed.", "Temporary server error occurred.");

    private final HttpStatus status;
    private final String code;
    private final String message;
    private final String userMessage;

    SystemErrorCode(HttpStatus status, String code, String message, String userMessage) {
        this.status = status;
        this.code = code;
        this.message = message;
        this.userMessage = userMessage;
    }

    public String getFormattedMessage(Object... args) {
        return (args == null || args.length == 0) ? this.message : String.format(this.message, args);
    }
}
