package com.juancuero.input.rest.controller.command.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;
import java.util.UUID;

public record CreateProductRequest(

        @NotBlank
        String name,

        @NotBlank
        String description,

        @NotNull
        @PositiveOrZero
        Double price,

        @NotNull
        @Valid
        CategoryRequest category

) {

    public record CategoryRequest(

            @NotNull
            UUID uuid,
            @Valid
            List<AttributeValueRequest> attributes

    ) {
    }

    public record AttributeValueRequest(

            @NotNull
            UUID uuid,

            @NotBlank
            String value

    ) {
    }
}
