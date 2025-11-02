package com.juancuero.query.findProductByUuid;

import com.juancuero.model.Product;
import com.juancuero.port.input.FindProductByUuidQueryHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FindProductByUuidService {

    private final FindProductByUuidQueryHandler handler;

    public Product execute(UUID uuid) {
        return handler.execute(uuid);
    }
}
