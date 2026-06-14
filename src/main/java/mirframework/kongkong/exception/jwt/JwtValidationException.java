package mirframework.kongkong.exception.jwt;

import mirframework.kongkong.exception.BaseException;
public class JwtValidationException extends BaseException {

    public JwtValidationException(JwtErrorCode errorCode) {
        super(errorCode);
    }

    public JwtValidationException(JwtErrorCode errorCode, Throwable cause) {
        super(errorCode, cause);
    }

    public static JwtValidationException of(JwtErrorCode errorCode) {
        return new JwtValidationException(errorCode);
    }

    public static JwtValidationException of(JwtErrorCode errorCode, Throwable cause) {
        return new JwtValidationException(errorCode, cause);
    }
}
