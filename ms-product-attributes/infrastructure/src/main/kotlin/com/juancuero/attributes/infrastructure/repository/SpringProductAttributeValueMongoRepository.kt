package com.juancuero.attributes.infrastructure.repository

import com.juancuero.attributes.infrastructure.document.ProductAttributeValueDocument
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface SpringProductAttributeValueMongoRepository :
    MongoRepository<ProductAttributeValueDocument, UUID> {

    fun findByProductId(productId: UUID): List<ProductAttributeValueDocument>
    fun findByProductIdAndCategoryId(productId: UUID, categoryId: UUID): List<ProductAttributeValueDocument>
    fun findByProductIdIn(productIds: List<UUID>): List<ProductAttributeValueDocument>
}
