package com.juancuero.attributes.infrastructure.document

import com.juancuero.attributes.domain.model.Category
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.util.*

@Document("categories")
data class CategoryDocument(
    @Id
    val id: UUID = UUID.randomUUID(),
    val code: String,
    val name: String,
    val description: String? = null,
    val parentId: UUID? = null,
    val attributeIds: List<UUID> = emptyList()
) {
    fun toDomain() = Category(id, code, name, description, parentId, attributeIds)

    companion object {
        fun from(category: Category) = CategoryDocument(
            id = category.id ?: UUID.randomUUID(),
            code = category.code,
            name = category.name,
            description = category.description,
            parentId = category.parentId,
            attributeIds = category.attributeIds
        )
    }
}
