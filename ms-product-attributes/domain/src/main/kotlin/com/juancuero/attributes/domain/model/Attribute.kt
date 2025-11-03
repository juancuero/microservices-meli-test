package com.juancuero.attributes.domain.model

import java.util.*

data class Attribute(
    val id: UUID? = null,
    val code: String = "",
    val name: String = "",
    val inputType: String = "text",
    val allowedValues: List<String> = emptyList()
)
