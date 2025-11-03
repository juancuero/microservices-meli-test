package com.juancuero.attributes.entrypoints.restapi

import com.juancuero.attributes.application.service.AttributeService
import com.juancuero.attributes.domain.model.Attribute
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/attributes")
class AttributeController(private val attributeService: AttributeService) {

    private val logger = LoggerFactory.getLogger(AttributeController::class.java)

    @PostMapping
    fun create(@RequestBody attribute: Attribute): ResponseEntity<Attribute> {
        logger.info("AttributeController Creating attribute with data: {}", attribute)
        val created = attributeService.create(attribute)
        logger.info("AttributeController Attribute created successfully: {}", created)
        return ResponseEntity.status(HttpStatus.CREATED).body(created)
    }

    @GetMapping
    fun findAll(): ResponseEntity<List<Attribute>> {
        logger.info("AttributeController Retrieving all attributes")
        val result = attributeService.findAll()
        logger.info("AttributeController Attributes retrieved: {}", result.size)
        return ResponseEntity.ok(result)
    }

    @GetMapping("/{id}")
    fun findById(@PathVariable id: UUID): ResponseEntity<Attribute> {
        logger.info("AttributeController Retrieving attribute by id: {}", id)
        val result = attributeService.findById(id)
        return result?.let {
            logger.info("AttributeController Attribute found: {}", it)
            ResponseEntity.ok(it)
        } ?: run {
            logger.warn("AttributeController Attribute not found for id: {}", id)
            ResponseEntity.status(HttpStatus.NOT_FOUND).build()
        }
    }

    @GetMapping("/code/{code}")
    fun findByCode(@PathVariable code: String): ResponseEntity<Attribute> {
        logger.info("AttributeController Retrieving attribute by code: {}", code)
        val result = attributeService.findByCode(code)
        return result?.let {
            logger.info("AttributeController Attribute found: {}", it)
            ResponseEntity.ok(it)
        } ?: run {
            logger.warn("AttributeController Attribute not found for code: {}", code)
            ResponseEntity.status(HttpStatus.NOT_FOUND).build()
        }
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: UUID): ResponseEntity<Void> {
        logger.info("AttributeController Deleting attribute with id: {}", id)
        attributeService.delete(id)
        logger.info("AttributeController Attribute with id {} deleted successfully", id)
        return ResponseEntity.noContent().build()
    }
}
