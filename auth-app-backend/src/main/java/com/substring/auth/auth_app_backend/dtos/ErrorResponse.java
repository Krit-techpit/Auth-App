package com.substring.auth.auth_app_backend.dtos;

import org.springframework.http.HttpStatus;

public record ErrorResponse(
        String messsage,
        HttpStatus status,
        int statuscode
) {
}
