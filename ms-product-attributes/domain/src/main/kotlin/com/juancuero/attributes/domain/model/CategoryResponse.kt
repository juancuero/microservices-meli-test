package com.juancuero.attributes.domain.model


import java.util.*

data class CategoryResponse(
    val id: UUID?,
    val code: String,
    val name: String,
    val description: String?,
    val parentId: UUID?,
    val attributes: List<Attribute> = emptyList()
)
