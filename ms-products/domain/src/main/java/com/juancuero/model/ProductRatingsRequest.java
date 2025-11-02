package com.juancuero.model;

import java.util.List;
import java.util.UUID;

public record ProductRatingsRequest(
        List<UUID> product_uuids
) {}
