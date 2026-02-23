package br.com.luizcanassa.webclient.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

public class WebClientException extends RuntimeException {
    private final HttpStatusCode error;

    public WebClientException(String message, HttpStatusCode error) {
        super(message);
        this.error = error;
    }

    public HttpStatusCode getError() {
        return error;
    }
}
