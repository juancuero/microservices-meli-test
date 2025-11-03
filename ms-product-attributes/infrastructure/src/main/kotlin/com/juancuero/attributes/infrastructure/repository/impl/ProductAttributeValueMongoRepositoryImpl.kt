package com.juancuero.attributes.infrastructure.repository.impl

import com.juancuero.attributes.domain.model.ProductAttributeValue
import com.juancuero.attributes.domain.repository.ProductAttributeValueRepository
import com.juancuero.attributes.infrastructure.document.ProductAttributeValueDocument
import com.juancuero.attributes.infrastructure.repository.SpringProductAttributeValueMongoRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
class ProductAttributeValueMongoRepositoryImpl(
    private val mongoRepo: SpringProductAttributeValueMongoRepository
) : ProductAttributeValueRepository {

    override fun findByProductId(productId: UUID): List<ProductAttributeValue> =
        mongoRepo.findByProductId(productId).map { it.toDomain() }

    override fun findByProductIdAndCategoryId(productId: UUID, categoryId: UUID): List<ProductAttributeValue> =
        mongoRepo.findByProductIdAndCategoryId(productId, categoryId).map { it.toDomain() }

    override fun save(value: ProductAttributeValue): ProductAttributeValue =
        mongoRepo.save(ProductAttributeValueDocument.from(value)).toDomain()

    override fun saveAll(values: List<ProductAttributeValue>): List<ProductAttributeValue> =
        mongoRepo.saveAll(values.map { ProductAttributeValueDocument.from(it) })
            .map { it.toDomain() }

    override fun deleteByProductId(productId: UUID) {
        val values = mongoRepo.findByProductId(productId)
        mongoRepo.deleteAll(values)
    }

    override fun findByProductIds(productIds: List<UUID>): List<ProductAttributeValue> =
        mongoRepo.findByProductIdIn(productIds).map { it.toDomain() }
}
