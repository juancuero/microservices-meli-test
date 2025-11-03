package com.juancuero.attributes.infrastructure.document

import com.juancuero.attributes.domain.model.ProductAttributeValue
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.util.*

@Document("product_attribute_values")
data class ProductAttributeValueDocument(
    @Id
    val id: UUID = UUID.randomUUID(),
    val productId: UUID,
    val categoryId: UUID,
    val attributeId: UUID,
    val value: String
) {
    fun toDomain() = ProductAttributeValue(id, productId, categoryId, attributeId, value)

    companion object {
        fun from(value: ProductAttributeValue) = ProductAttributeValueDocument(
            id = value.id ?: UUID.randomUUID(),
            productId = value.productId,
            categoryId = value.categoryId,
            attributeId = value.attributeId,
            value = value.value
        )
    }
}
