package com.juancuero.input.rest.controller.command.response;

public record ProductCompareResponse(
        String uuid,
        String name,
        String description,
        double price
) {
}
