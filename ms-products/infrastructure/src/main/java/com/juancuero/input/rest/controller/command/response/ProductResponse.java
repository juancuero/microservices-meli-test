package com.juancuero.input.rest.controller.command.response;

import java.time.LocalDateTime;

public record ProductResponse(
        String uuid,
        String name,
        String description,
        double price,
        LocalDateTime createdAt,
        LocalDateTime lastModifiedAt
) {
}
