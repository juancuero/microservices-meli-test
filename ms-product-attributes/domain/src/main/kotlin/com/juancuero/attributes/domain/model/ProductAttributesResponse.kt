package com.juancuero.attributes.domain.model

data class ProductAttributesResponse(
    val productId: String,
    val specifications: List<Specification>
) {
    data class Specification(
        val name: String,
        val value: String
    )
}