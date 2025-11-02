package com.juancuero.command.createProduct;

import com.juancuero.model.AttributeValue;
import com.juancuero.model.Product;
import com.juancuero.model.ProductCreationEvent;
import com.juancuero.port.input.CreateProductCommandHandler;
import com.juancuero.port.output.ProductProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CreateProductService {

    private final CreateProductCommandHandler handler;
    private final CreateProductCommandMapper mapper;
    private final ProductProducer productProducer;

    public Product execute(CreateProductCommand command) {
        Product product = mapper.toProduct(command);
        Product createdProduct = handler.execute(product);

        try {
            ProductCreationEvent event = new ProductCreationEvent(
                    createdProduct.getUuid(),
                    command.category().uuid(),
                    command.category().attributes()
                            .stream()
                            .map(attr -> new AttributeValue(attr.uuid(), attr.value()))
                            .collect(Collectors.toList())
            );

            productProducer.dispatchProductCreationEvent(event);


        } catch (Exception e) {

        }


        return createdProduct;
    }
}
