package com.juancuero.attributes.domain.repository

import com.juancuero.attributes.domain.model.Attribute
import java.util.*

interface AttributeRepository {
    fun findAll(): List<Attribute>
    fun findById(id: UUID): Attribute?
    fun findByCode(code: String): Attribute?
    fun save(attribute: Attribute): Attribute
    fun delete(id: UUID)
    fun findByIdIn(ids: List<UUID>): List<Attribute>
}
