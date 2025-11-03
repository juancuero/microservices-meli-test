package com.juancuero.attributes.domain.model

import java.util.*

data class ProductAttributeValue(
    val id: UUID? = null,
    val productId: UUID,
    val categoryId: UUID,
    val attributeId: UUID,
    val value: String
)
