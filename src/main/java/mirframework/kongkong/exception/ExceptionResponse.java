package mirframework.kongkong.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@ToString
public class ExceptionResponse {

    private final String errorCode;
    private final String errorMessage;
    private final String userMessage;
    private final List<FieldError> fieldErrors;
    private final String path;
    private final LocalDateTime timestamp;

    @Builder
    public ExceptionResponse(
            String errorCode,
            String errorMessage,
            String userMessage,
            List<FieldError> fieldErrors,
            String path
    ) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.userMessage = userMessage;
        this.fieldErrors = fieldErrors;
        this.path = path;
        this.timestamp = LocalDateTime.now();
    }

    @Data
    @AllArgsConstructor
    public static class FieldError {
        private String field;
        private String message;
    }
}
