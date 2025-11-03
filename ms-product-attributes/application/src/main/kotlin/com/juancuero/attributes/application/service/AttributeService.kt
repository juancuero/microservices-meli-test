package com.juancuero.attributes.application.service

import com.juancuero.attributes.domain.model.Attribute
import com.juancuero.attributes.domain.repository.AttributeRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.util.*

@Service
class AttributeService(private val repository: AttributeRepository) {

    private val logger = LoggerFactory.getLogger(AttributeService::class.java)

    fun create(attribute: Attribute): Attribute {
        val result = repository.save(attribute)
        logger.info("AttributeService Attribute created: {}", result)
        return result
    }

    fun findAll(): List<Attribute> {
        logger.info("AttributeService Fetching all attributes")
        val results = repository.findAll()
        logger.info("AttributeService Total attributes found: {}", results.size)
        return results
    }

    fun findById(id: UUID): Attribute? {
        logger.info("AttributeService Searching attribute by ID: {}", id)
        val result = repository.findById(id)
        logger.info("AttributeService Result: {}", result)
        return result
    }

    fun findByCode(code: String): Attribute? {
        logger.info("AttributeService Searching attribute by code: {}", code)
        val result = repository.findByCode(code)
        logger.info("AttributeService Result: {}", result)
        return result
    }

    fun delete(id: UUID) {
        logger.info("AttributeService Deleting attribute with ID: {}", id)
        repository.delete(id)
        logger.info("AttributeService Attribute with ID {} deleted", id)
    }
}
