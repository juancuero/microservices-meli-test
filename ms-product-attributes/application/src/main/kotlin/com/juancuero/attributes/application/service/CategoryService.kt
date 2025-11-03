package com.juancuero.attributes.application.service

import com.juancuero.attributes.domain.model.Category
import com.juancuero.attributes.domain.model.CategoryResponse
import com.juancuero.attributes.domain.repository.AttributeRepository
import com.juancuero.attributes.domain.repository.CategoryRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.util.*

@Service
class CategoryService(
    private val repository: CategoryRepository,
    private val attributeRepository: AttributeRepository
) {

    private val logger = LoggerFactory.getLogger(CategoryService::class.java)

    fun create(category: Category): Category {
        val result = repository.save(category)
        logger.info("CategoryService Category created: {}", result)
        return result
    }

    fun findAll(): List<Category> {
        logger.info("CategoryService Fetching all categories")
        val results = repository.findAll()
        logger.info("CategoryService Total categories found: {}", results.size)
        return results
    }

    fun findById(id: UUID): Category? {
        logger.info("CategoryService Searching category by ID: {}", id)
        val result = repository.findById(id)
        logger.info("CategoryService Result: {}", result)
        return result
    }

    fun findByCode(code: String): Category? {
        logger.info("CategoryService Searching category by code: {}", code)
        val result = repository.findByCode(code)
        logger.info("CategoryService Result: {}", result)
        return result
    }

    fun findByParentId(parentId: UUID?): List<Category> {
        logger.info("CategoryService Fetching subcategories for parent ID: {}", parentId)
        val results = repository.findByParentId(parentId)
        logger.info("CategoryService Total subcategories found: {}", results.size)
        return results
    }

    fun delete(id: UUID) {
        logger.info("CategoryService Deleting category with ID: {}", id)
        repository.delete(id)
        logger.info("CategoryService Category with ID {} deleted", id)
    }

    fun findAllWithAttributes(): List<CategoryResponse> {
        logger.info("CategoryService Fetching all categories with attributes")
        val categories = repository.findAll()
        return categories.map { category ->
            val attributes = category.attributeIds.mapNotNull { id -> attributeRepository.findById(id) }
            CategoryResponse(
                id = category.id,
                code = category.code,
                name = category.name,
                description = category.description,
                parentId = category.parentId,
                attributes = attributes
            )
        }
    }

    fun findByIdWithAttributes(id: UUID): CategoryResponse? {
        logger.info("CategoryService Fetching category with attributes by ID: {}", id)
        val category = repository.findById(id) ?: return null
        val attributes = category.attributeIds.mapNotNull { idAttr -> attributeRepository.findById(idAttr) }
        return CategoryResponse(
            id = category.id,
            code = category.code,
            name = category.name,
            description = category.description,
            parentId = category.parentId,
            attributes = attributes
        )
    }

}
