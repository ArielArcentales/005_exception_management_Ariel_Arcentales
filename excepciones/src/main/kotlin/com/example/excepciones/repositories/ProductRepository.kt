package com.example.excepciones.repositories

import com.example.excepciones.models.Product
import org.springframework.data.jpa.repository.JpaRepository

interface ProductRepository : JpaRepository<Product, Long> {
    fun existsByName(name: String): Boolean
}