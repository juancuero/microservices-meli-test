package com.juancuero.input.rest.controller.query;

import com.juancuero.input.rest.controller.command.mapper.ProductRestMapper;
import com.juancuero.input.rest.controller.command.response.ProductResponse;
import com.juancuero.model.Product;
import com.juancuero.query.findProductByUuid.FindProductByUuidService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("products")
@RequiredArgsConstructor
public class FindProductByUuidController {

    private final FindProductByUuidService service;
    private final ProductRestMapper mapper;

    @GetMapping("/{uuid}")
    public ResponseEntity<ProductResponse> findByUuid(@PathVariable UUID uuid) {
        Product product = service.execute(uuid);
        ProductResponse response = mapper.toResponse(product);
        return ResponseEntity.ok(response);
    }
}
