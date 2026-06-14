package mirframework.kongkong.exception.system;

import mirframework.kongkong.exception.BaseException;

public class SystemException extends BaseException {

    public SystemException(SystemErrorCode errorCode) {
        super(errorCode);
    }

    public SystemException(SystemErrorCode errorCode, Throwable cause) {
        super(errorCode, cause);
    }

    public SystemException(SystemErrorCode errorCode, Object... args) {
        super(errorCode, args);
    }

    public static SystemException of(SystemErrorCode errorCode) {
        return new SystemException(errorCode);
    }

    public static SystemException of(SystemErrorCode errorCode, Throwable cause) {
        return new SystemException(errorCode, cause);
    }

    public static SystemException of(SystemErrorCode errorCode, Object... args) {
        return new SystemException(errorCode, args);
    }
}
