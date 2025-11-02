package com.juancuero.input.rest.controller.query;

import com.juancuero.input.rest.controller.command.mapper.ProductRestMapper;
import com.juancuero.input.rest.controller.command.request.CompareProductsRequest;
import com.juancuero.input.rest.controller.command.response.ProductCompareResponse;
import com.juancuero.model.Product;
import com.juancuero.model.ProductWithSpecifications;
import com.juancuero.query.compareProducts.CompareProductsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("products")
@RequiredArgsConstructor
public class CompareProductsController {

    private final CompareProductsService service;

    @PostMapping("/compare")
    public ResponseEntity<List<ProductWithSpecifications>> compare(@RequestBody CompareProductsRequest request) {
        return ResponseEntity.ok(service.execute(request.uuids()));
    }
}
