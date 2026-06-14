package mirframework.kongkong.exception.business;

import mirframework.kongkong.exception.BaseException;
public class BusinessException extends BaseException {

    private BusinessException(BusinessErrorCode errorCode) {
        super(errorCode);
    }

    private BusinessException(BusinessErrorCode errorCode, Object... args) {
        super(errorCode, args);
    }

    public static BusinessException of(BusinessErrorCode errorCode) {
        return new BusinessException(errorCode);
    }

    public static BusinessException of(BusinessErrorCode errorCode, Object... args) {
        return new BusinessException(errorCode, args);
    }
}
