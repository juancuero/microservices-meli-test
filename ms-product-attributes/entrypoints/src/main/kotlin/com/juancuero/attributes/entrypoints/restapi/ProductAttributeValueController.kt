package com.juancuero.attributes.entrypoints.restapi

import com.juancuero.attributes.application.service.ProductAttributeValueService
import com.juancuero.attributes.domain.model.ProductAttributeValue
import com.juancuero.attributes.entrypoints.restapi.request.ProductAttributesRequest
import com.juancuero.attributes.domain.model.ProductAttributesResponse
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/product-attributes")
class ProductAttributeValueController(
    private val service: ProductAttributeValueService
) {
    private val logger = LoggerFactory.getLogger(ProductAttributeValueController::class.java)

    data class AttributeAssignmentRequest(
        val categoryId: UUID,
        val values: Map<UUID, String>
    )

    @PostMapping("/{productId}")
    fun assignAttributes(
        @PathVariable productId: UUID,
        @RequestBody request: AttributeAssignmentRequest
    ): ResponseEntity<List<ProductAttributeValue>> {
        logger.info("Assigning attributes to product {}", productId)
        val result = service.assignAttributesToProduct(productId, request.categoryId, request.values)
        return ResponseEntity.status(HttpStatus.CREATED).body(result)
    }

    @GetMapping("/{productId}")
    fun getProductAttributes(@PathVariable productId: UUID): ResponseEntity<List<ProductAttributeValue>> {
        logger.info("Fetching attributes for product {}", productId)
        val result = service.getProductAttributes(productId)
        return ResponseEntity.ok(result)
    }

    @PostMapping("/batch")
    fun getAttributesForProducts(@RequestBody request: ProductAttributesRequest): ResponseEntity<List<ProductAttributesResponse>> {
        logger.info("Fetching attributes for products: {}", request.productIds)

        val results = service.getAttributesForProducts(request.productIds)
        return ResponseEntity.ok(results)
    }

}
