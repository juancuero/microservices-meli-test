package com.juancuero.input.rest.controller.command.request;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;
import java.util.UUID;

public record CompareProductsRequest(
        @NotEmpty List<UUID> uuids
) {
}
