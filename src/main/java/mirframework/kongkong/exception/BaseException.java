package mirframework.kongkong.exception;

import lombok.Getter;

@Getter
public abstract class BaseException extends RuntimeException {

    private final ErrorCode errorCode;
    private final String detailMessage;
    private final String userMessage;

    protected BaseException(ErrorCode errorCode, Object... args) {
        super(format(errorCode.getMessage(), args));
        this.errorCode = errorCode;
        this.detailMessage = format(errorCode.getMessage(), args);
        this.userMessage = errorCode.getUserMessage();
    }

    protected BaseException(ErrorCode errorCode, Throwable cause, Object... args) {
        super(format(errorCode.getMessage(), args), cause);
        this.errorCode = errorCode;
        this.detailMessage = format(errorCode.getMessage(), args);
        this.userMessage = errorCode.getUserMessage();
    }

    private static String format(String message, Object... args) {
        return (args == null || args.length == 0) ? message : String.format(message, args);
    }
}
