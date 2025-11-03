package com.juancuero.attributes.entrypoints.restapi.request


import com.fasterxml.jackson.annotation.JsonProperty
import java.util.*

data class ProductAttributesRequest(
    @JsonProperty("product_ids")
    val productIds: List<UUID>
)
