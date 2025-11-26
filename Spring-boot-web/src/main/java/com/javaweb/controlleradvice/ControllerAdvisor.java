package com.javaweb.controlleradvice;


import java.util.Arrays;

import com.javaweb.exception.ServiceException;
import com.javaweb.exception.ValidateDataBuildingException;
import com.javaweb.model.response.ErrorDetailResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


@RestControllerAdvice
public class ControllerAdvisor extends ResponseEntityExceptionHandler {
    @ExceptionHandler(ValidateDataBuildingException.class)
    public ResponseEntity<Object> handleValidateDataBuildingException(ValidateDataBuildingException ex) {
        ErrorDetailResponse errorDetailResponse = new ErrorDetailResponse();
        errorDetailResponse.setError(ex.getMessage());
        errorDetailResponse.setDetail(Arrays.asList("Ten hoac so tang da bi null"));
        return new ResponseEntity<Object>(errorDetailResponse, HttpStatus.BAD_GATEWAY);
    }

    @ExceptionHandler(ServiceException.class)
    public ResponseEntity<Object> handleServiceException(ServiceException ex) {
        ErrorDetailResponse errorDetailResponse = new ErrorDetailResponse();
        errorDetailResponse.setError(ex.getMessage());
//		errorDetailResponse.setDetail(Arrays.asList("Ten hoac so tang da bi null"));
        return new ResponseEntity<Object>(errorDetailResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleException(Exception ex) {
        ErrorDetailResponse errorDetailResponse = new ErrorDetailResponse();
        errorDetailResponse.setError(ex.getMessage());
        return new ResponseEntity<Object>(errorDetailResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NumberFormatException.class)
    public ResponseEntity<Object> handleNumberFormatException(Exception ex) {
        ErrorDetailResponse errorDetailResponse = new ErrorDetailResponse();
        errorDetailResponse.setError(ex.getMessage());
        return new ResponseEntity<Object>(errorDetailResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
