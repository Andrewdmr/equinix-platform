package com.equinix.platform.u20241d185.shared.interfaces.rest.middleware;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * Centralized cross-cutting concern middleware for graceful API exception translation.
 * Supports automated I18n translation mapping.
 *
 * @author Tu Nombre y Apellido
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    public GlobalExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgumentException(IllegalArgumentException ex) {
        Map<String, String> response = new HashMap<>();

        // Fetch translated base error header
        String localizedHeader = messageSource.getMessage("error.validation", null, LocaleContextHolder.getLocale());

        response.put("message", localizedHeader);
        response.put("details", ex.getMessage());
        return ResponseEntity.badRequest().body(response);
    }
}
