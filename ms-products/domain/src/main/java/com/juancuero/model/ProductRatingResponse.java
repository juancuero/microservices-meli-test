package com.juancuero.model;

public record ProductRatingResponse(
        String product_uuid,
        double rating
) {}
