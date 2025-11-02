package com.juancuero.port.input;

import com.juancuero.model.Product;

import java.util.UUID;

public interface FindProductByUuidQueryHandler {
    Product execute(UUID uuid);
}