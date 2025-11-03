package com.juancuero.attributes.domain.model


import java.util.*

data class Category(
    val id: UUID? = null,
    val code: String = "",
    val name: String = "",
    val description: String? = null,
    val parentId: UUID? = null,
    val attributeIds: List<UUID> = emptyList()
)
