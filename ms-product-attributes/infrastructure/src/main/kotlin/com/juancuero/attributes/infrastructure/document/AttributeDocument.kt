package com.juancuero.attributes.infrastructure.document

import com.juancuero.attributes.domain.model.Attribute
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.util.*

@Document("attributes")
data class AttributeDocument(
    @Id
    val id: UUID = UUID.randomUUID(),
    val code: String,
    val name: String,
    val inputType: String = "text",
    val allowedValues: List<String> = emptyList()
) {
    fun toDomain(): Attribute =
        Attribute(id, code, name, inputType, allowedValues)

    companion object {
        fun from(attribute: Attribute): AttributeDocument =
            AttributeDocument(
                id = attribute.id ?: UUID.randomUUID(),
                code = attribute.code,
                name = attribute.name,
                inputType = attribute.inputType,
                allowedValues = attribute.allowedValues
            )
    }
}
