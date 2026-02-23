package br.com.luizcanassa.webclient.domain;

import java.time.LocalDateTime;

public record CustomError(
        String path,
        String message,
        Integer httpError,
        String error,
        LocalDateTime timestamp
) {
}
