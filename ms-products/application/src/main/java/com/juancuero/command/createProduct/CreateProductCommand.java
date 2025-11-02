package com.juancuero.command.createProduct;

import java.util.List;
import java.util.UUID;

public record CreateProductCommand(
        String name,
        String description,
        double price,
        CategoryCommand category
) {
    public record CategoryCommand(
            UUID uuid,
            List<AttributeValueCommand> attributes
    ) {
    }

    public record AttributeValueCommand(
            UUID uuid,
            String value
    ) {
    }
}
