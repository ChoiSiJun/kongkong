package mirframework.kongkong.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

import mirframework.kongkong.exception.auth.AuthErrorCode;
import mirframework.kongkong.exception.business.BusinessErrorCode;
import mirframework.kongkong.exception.system.SystemErrorCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;

@Slf4j
@RestControllerAdvice
public class ExceptionAdvice {

    /** 모든 BaseException 처리 **/
    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ExceptionResponse> handleBaseException(HttpServletRequest request, BaseException e) {
        ErrorCode errorCode = e.getErrorCode();
        log.warn("{} occurred: {}", e.getClass().getSimpleName(), e.getDetailMessage(), e);

        return ResponseEntity
                .status(errorCode.getStatus())
                .body(createResponse(errorCode, e.getDetailMessage(), e.getUserMessage(), request, null));
    }

    /** 유효성 검사 실패 처리 **/
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> handleMethodArgumentNotValidException(
            HttpServletRequest request,
            MethodArgumentNotValidException e
    ) {
        List<ExceptionResponse.FieldError> fieldErrors = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::toFieldError)
                .toList();

        log.warn("Validation failed: {}", fieldErrors);
        return ResponseEntity
                .status(BusinessErrorCode.INVALID_INPUT_VALUE.getStatus())
                .body(createResponse(
                        BusinessErrorCode.INVALID_INPUT_VALUE,
                        BusinessErrorCode.INVALID_INPUT_VALUE.getMessage(),
                        BusinessErrorCode.INVALID_INPUT_VALUE.getUserMessage(),
                        request,
                        fieldErrors
                ));
    }

    /** 제약 조건 위반 처리 **/
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ExceptionResponse> handleConstraintViolationException(
            HttpServletRequest request,
            ConstraintViolationException e
    ) {
        List<ExceptionResponse.FieldError> fieldErrors = e.getConstraintViolations()
                .stream()
                .map(violation -> new ExceptionResponse.FieldError(
                        violation.getPropertyPath().toString(),
                        violation.getMessage()
                ))
                .toList();

        log.warn("Constraint violation: {}", fieldErrors);
        return ResponseEntity
                .status(BusinessErrorCode.INVALID_INPUT_VALUE.getStatus())
                .body(createResponse(
                        BusinessErrorCode.INVALID_INPUT_VALUE,
                        BusinessErrorCode.INVALID_INPUT_VALUE.getMessage(),
                        BusinessErrorCode.INVALID_INPUT_VALUE.getUserMessage(),
                        request,
                        fieldErrors
                ));
    }

    /** 인증 실패 처리 **/
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ExceptionResponse> handleAuthenticationException(HttpServletRequest request, AuthenticationException e) {
        log.warn("Authentication failed: {}", e.getMessage());

        return ResponseEntity
                .status(AuthErrorCode.AUTHENTICATION_FAILED.getStatus())
                .body(createResponse(
                        AuthErrorCode.AUTHENTICATION_FAILED,
                        AuthErrorCode.AUTHENTICATION_FAILED.getMessage(),
                        AuthErrorCode.AUTHENTICATION_FAILED.getUserMessage(),
                        request,
                        null
                ));
    }

    /** 권한 부족 처리 **/
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ExceptionResponse> handleAccessDeniedException(HttpServletRequest request, AccessDeniedException e) {
        log.warn("Access denied: {}", e.getMessage());

        return ResponseEntity
                .status(AuthErrorCode.ACCESS_DENIED.getStatus())
                .body(createResponse(
                        AuthErrorCode.ACCESS_DENIED,
                        AuthErrorCode.ACCESS_DENIED.getMessage(),
                        AuthErrorCode.ACCESS_DENIED.getUserMessage(),
                        request,
                        null
                ));
    }

    /** 리소스 없음 처리 **/
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ExceptionResponse> handleNoResourceFoundException(HttpServletRequest request, NoResourceFoundException e) {
        log.warn("Resource not found: {}", e.getMessage());

        return ResponseEntity
                .status(SystemErrorCode.NO_RESOURCE_FOUND.getStatus())
                .body(createResponse(
                        SystemErrorCode.NO_RESOURCE_FOUND,
                        e.getMessage(),
                        SystemErrorCode.NO_RESOURCE_FOUND.getUserMessage(),
                        request,
                        null
                ));
    }

    /** 그 외 모든 예외 처리 **/
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleException(HttpServletRequest request, Exception e) {
        log.error("Unexpected exception occurred: {}", e.getMessage(), e);

        return ResponseEntity
                .status(SystemErrorCode.RUNTIME_EXCEPTION.getStatus())
                .body(createResponse(
                        SystemErrorCode.RUNTIME_EXCEPTION,
                        SystemErrorCode.RUNTIME_EXCEPTION.getMessage(),
                        SystemErrorCode.RUNTIME_EXCEPTION.getUserMessage(),
                        request,
                        null
                ));
    }

    private ExceptionResponse createResponse(
            ErrorCode errorCode,
            String errorMessage,
            String userMessage,
            HttpServletRequest request,
            List<ExceptionResponse.FieldError> fieldErrors
    ) {
        return ExceptionResponse.builder()
                .errorCode(errorCode.getCode())
                .errorMessage(errorMessage)
                .userMessage(userMessage)
                .fieldErrors(fieldErrors)
                .path(request.getRequestURI())
                .build();
    }

    private ExceptionResponse.FieldError toFieldError(FieldError fieldError) {
        return new ExceptionResponse.FieldError(fieldError.getField(), fieldError.getDefaultMessage());
    }
}
