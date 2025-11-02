package com.juancuero.port.input;

import com.juancuero.model.Product;

public interface CreateProductCommandHandler {
    Product execute(Product product);
}
