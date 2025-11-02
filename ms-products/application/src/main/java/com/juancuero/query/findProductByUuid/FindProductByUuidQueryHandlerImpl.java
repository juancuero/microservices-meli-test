package com.juancuero.query.findProductByUuid;

import com.juancuero.exception.ResourceNotFoundException;
import com.juancuero.model.Product;
import com.juancuero.port.input.FindProductByUuidQueryHandler;
import com.juancuero.port.output.ProductQueryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FindProductByUuidQueryHandlerImpl implements FindProductByUuidQueryHandler {

    private final ProductQueryRepository repository;

    @Override
    public Product execute(UUID uuid) {
        return repository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with UUID: " + uuid));
    }
}
