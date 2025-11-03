package com.juancuero.attributes.entrypoints.restapi

import com.juancuero.attributes.application.service.CategoryService
import com.juancuero.attributes.domain.model.Category
import com.juancuero.attributes.domain.model.CategoryResponse
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/categories")
class CategoryController(private val categoryService: CategoryService) {

    private val logger = LoggerFactory.getLogger(CategoryController::class.java)

    @PostMapping
    fun create(@RequestBody category: Category): ResponseEntity<Category> {
        logger.info("CategoryController Creating category with data: {}", category)
        val created = categoryService.create(category)
        logger.info("CategoryController Category created successfully: {}", created)
        return ResponseEntity.status(HttpStatus.CREATED).body(created)
    }

    @GetMapping
    fun findAll(): ResponseEntity<List<Category>> {
        logger.info("CategoryController Retrieving all categories")
        val result = categoryService.findAll()
        logger.info("CategoryController Categories retrieved: {}", result.size)
        return ResponseEntity.ok(result)
    }

    @GetMapping("/{id}")
    fun findById(@PathVariable id: UUID): ResponseEntity<Category> {
        logger.info("CategoryController Retrieving category by id: {}", id)
        val result = categoryService.findById(id)
        return result?.let {
            logger.info("CategoryController Category found: {}", it)
            ResponseEntity.ok(it)
        } ?: run {
            logger.warn("CategoryController Category not found for id: {}", id)
            ResponseEntity.status(HttpStatus.NOT_FOUND).build()
        }
    }

    @GetMapping("/code/{code}")
    fun findByCode(@PathVariable code: String): ResponseEntity<Category> {
        logger.info("CategoryController Retrieving category by code: {}", code)
        val result = categoryService.findByCode(code)
        return result?.let {
            logger.info("CategoryController Category found: {}", it)
            ResponseEntity.ok(it)
        } ?: run {
            logger.warn("CategoryController Category not found for code: {}", code)
            ResponseEntity.status(HttpStatus.NOT_FOUND).build()
        }
    }

    @GetMapping("/parent/{parentId}")
    fun findByParentId(@PathVariable parentId: UUID): ResponseEntity<List<Category>> {
        logger.info("CategoryController Retrieving subcategories for parentId: {}", parentId)
        val results = categoryService.findByParentId(parentId)
        logger.info("CategoryController Subcategories found: {}", results.size)
        return ResponseEntity.ok(results)
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: UUID): ResponseEntity<Void> {
        logger.info("CategoryController Deleting category with id: {}", id)
        categoryService.delete(id)
        logger.info("CategoryController Category with id {} deleted successfully", id)
        return ResponseEntity.noContent().build()
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id: UUID, @RequestBody category: Category): ResponseEntity<Category> {
        logger.info("CategoryController Updating category {} with data: {}", id, category)
        val existing = categoryService.findById(id)
        return if (existing != null) {
            val updated = categoryService.create(category.copy(id = id))
            ResponseEntity.ok(updated)
        } else {
            ResponseEntity.status(HttpStatus.NOT_FOUND).build()
        }
    }

    @GetMapping("/with-attributes")
    fun findAllWithAttributes(): ResponseEntity<List<CategoryResponse>> {
        val result = categoryService.findAllWithAttributes()
        return ResponseEntity.ok(result)
    }

    @GetMapping("/{id}/with-attributes")
    fun findByIdWithAttributes(@PathVariable id: UUID): ResponseEntity<CategoryResponse> {
        val result = categoryService.findByIdWithAttributes(id)
        return result?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.status(HttpStatus.NOT_FOUND).build()
    }


}
