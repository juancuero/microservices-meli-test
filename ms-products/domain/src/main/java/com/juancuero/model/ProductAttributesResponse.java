package com.juancuero.model;


import java.util.List;

public record ProductAttributesResponse(
        String productId,
        List<Specification> specifications
) {
    public record Specification(
            String name,
            String value
    ) {}
}
