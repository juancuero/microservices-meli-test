package com.juancuero.attributes.infrastructure.repository.impl

import com.juancuero.attributes.domain.model.ProductAttributeValue
import com.juancuero.attributes.infrastructure.document.ProductAttributeValueDocument
import com.juancuero.attributes.infrastructure.repository.SpringProductAttributeValueMongoRepository
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.mockito.Mockito
import java.util.*

class ProductAttributeValueMongoRepositoryImplTest {

    private val springRepo = Mockito.mock(SpringProductAttributeValueMongoRepository::class.java)
    private val repository = ProductAttributeValueMongoRepositoryImpl(springRepo)

    private val productId = UUID.randomUUID()
    private val categoryId = UUID.randomUUID()
    private val attributeId = UUID.randomUUID()

    private val domainValue = ProductAttributeValue(
        id = UUID.randomUUID(),
        productId = productId,
        categoryId = categoryId,
        attributeId = attributeId,
        value = "Rojo"
    )

    private val documentValue = ProductAttributeValueDocument.from(domainValue)

    @Test
    fun `should find by product id`() {
        Mockito.`when`(springRepo.findByProductId(productId)).thenReturn(listOf(documentValue))

        val result = repository.findByProductId(productId)

        assertEquals(1, result.size)
        assertEquals(domainValue.value, result[0].value)
        assertEquals(domainValue.attributeId, result[0].attributeId)
        Mockito.verify(springRepo).findByProductId(productId)
    }

    @Test
    fun `should find by product id and category id`() {
        Mockito.`when`(springRepo.findByProductIdAndCategoryId(productId, categoryId))
            .thenReturn(listOf(documentValue))

        val result = repository.findByProductIdAndCategoryId(productId, categoryId)

        assertEquals(1, result.size)
        assertEquals("Rojo", result[0].value)
        Mockito.verify(springRepo).findByProductIdAndCategoryId(productId, categoryId)
    }

    @Test
    fun `should save product attribute value`() {
        Mockito.`when`(springRepo.save(Mockito.any(ProductAttributeValueDocument::class.java)))
            .thenReturn(documentValue)

        val result = repository.save(domainValue)

        assertEquals(domainValue.value, result.value)
        assertEquals(domainValue.attributeId, result.attributeId)
        Mockito.verify(springRepo).save(Mockito.any(ProductAttributeValueDocument::class.java))
    }

    @Test
    fun `should save all product attribute values`() {
        Mockito.`when`(springRepo.saveAll(Mockito.anyList<ProductAttributeValueDocument>()))
            .thenReturn(listOf(documentValue))

        val result = repository.saveAll(listOf(domainValue))

        assertEquals(1, result.size)
        assertEquals("Rojo", result[0].value)
        Mockito.verify(springRepo).saveAll(Mockito.anyList<ProductAttributeValueDocument>())
    }

    @Test
    fun `should delete by product id`() {
        Mockito.`when`(springRepo.findByProductId(productId)).thenReturn(listOf(documentValue))

        repository.deleteByProductId(productId)

        Mockito.verify(springRepo).findByProductId(productId)
        Mockito.verify(springRepo).deleteAll(listOf(documentValue))
    }

    @Test
    fun `should find by product ids`() {
        Mockito.`when`(springRepo.findByProductIdIn(listOf(productId))).thenReturn(listOf(documentValue))

        val result = repository.findByProductIds(listOf(productId))

        assertEquals(1, result.size)
        assertEquals("Rojo", result[0].value)
        Mockito.verify(springRepo).findByProductIdIn(listOf(productId))
    }
}
