package com.juancuero.input.rest.controller.command;

import com.juancuero.command.createProduct.CreateProductService;
import com.juancuero.input.rest.controller.command.mapper.ProductRestMapper;
import com.juancuero.input.rest.controller.command.request.CreateProductRequest;
import com.juancuero.input.rest.controller.command.response.ProductResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("products")
@RequiredArgsConstructor
public class CreateProductController {

    private final CreateProductService createProductService;
    private final ProductRestMapper mapper;

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest request) {
        var created = createProductService.execute(mapper.toCreateProductCommand(request));
        var response = mapper.toResponse(created);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
