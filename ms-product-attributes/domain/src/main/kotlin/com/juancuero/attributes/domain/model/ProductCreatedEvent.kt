package com.juancuero.attributes.domain.model


import java.util.*

data class ProductCreatedEvent(
    val productUuid: UUID,
    val categoryUuid: UUID,
    val attributes: List<ProductAttribute>
)

data class ProductAttribute(
    val uuid: UUID,
    val value: String
)
