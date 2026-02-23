package br.com.luizcanassa.webclient.controller.advice;

import br.com.luizcanassa.webclient.domain.CustomError;
import br.com.luizcanassa.webclient.exception.WebClientException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(WebClientException.class)
    public ResponseEntity<CustomError> webClientException(HttpServletRequest request, WebClientException ex) {
        return new ResponseEntity<>(
                new CustomError(
                        request.getRequestURI(),
                        ex.getMessage(),
                        ex.getError().value(),
                        ex.getError().toString(),
                        LocalDateTime.now()
                ), ex.getError()
        );
    }
}
