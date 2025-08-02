package com.ttknp.springbootcrudonetomany.exception;

import com.ttknp.springbootcrudonetomany.exception.entity.DetailException;
import com.ttknp.springbootcrudonetomany.exception.handler.NotAllowedMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.time.LocalDate;

@ControllerAdvice
public class ServiceException {

    @ExceptionHandler(NotAllowedMethod.class)
    public ResponseEntity<DetailException> setHandlerNotAllowedMethod(NotAllowedMethod notAllowedMethod) {
        DetailException detailException = new DetailException(
                (short)HttpStatus.METHOD_NOT_ALLOWED.value() ,
                notAllowedMethod.getMessage(),
                LocalDate.now()
        );
        return ResponseEntity
                .status(HttpStatus.METHOD_NOT_ALLOWED)
                .body(detailException);
    }

    @ExceptionHandler
    public ResponseEntity<DetailException> setHandlerAnyException(Exception exception) {
        DetailException detailException = new DetailException(
                (short)HttpStatus.BAD_REQUEST.value() ,
                exception.getMessage(),
                LocalDate.now()
        );
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(detailException);
    }

}
