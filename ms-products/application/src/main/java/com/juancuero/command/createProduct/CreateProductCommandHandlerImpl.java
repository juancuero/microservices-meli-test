package com.juancuero.command.createProduct;

import com.juancuero.model.Product;
import com.juancuero.port.input.CreateProductCommandHandler;
import com.juancuero.port.output.ProductCommandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CreateProductCommandHandlerImpl implements CreateProductCommandHandler {

    private final ProductCommandRepository repository;

    @Override
    public Product execute(Product product) {
        return repository.save(product);
    }
}
