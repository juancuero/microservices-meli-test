package com.juancuero.attributes.domain.repository

import com.juancuero.attributes.domain.model.ProductAttributeValue
import java.util.*

interface ProductAttributeValueRepository {
    fun findByProductId(productId: UUID): List<ProductAttributeValue>
    fun findByProductIdAndCategoryId(productId: UUID, categoryId: UUID): List<ProductAttributeValue>
    fun save(value: ProductAttributeValue): ProductAttributeValue
    fun saveAll(values: List<ProductAttributeValue>): List<ProductAttributeValue>
    fun deleteByProductId(productId: UUID)
    fun findByProductIds(productIds: List<UUID>): List<ProductAttributeValue>
}
