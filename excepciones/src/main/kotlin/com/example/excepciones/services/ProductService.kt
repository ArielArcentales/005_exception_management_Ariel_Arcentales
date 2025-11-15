package com.example.excepciones.services

import com.example.excepciones.models.Product
import com.example.excepciones.repositories.ProductRepository
import com.example.excepciones.exceptions.ProductAlreadyExistsException
import com.example.excepciones.exceptions.ProductNotFoundException
import com.example.excepciones.exceptions.StockOutOfRangeException
import org.springframework.stereotype.Service

@Service
class ProductService(
    private val productRepository: ProductRepository
) {

    fun save(product: Product): Product {
        if (product.stock >= 10) {
            throw StockOutOfRangeException("El stock debe ser menor a 10 unidades")
        }

        if (productRepository.existsByName(product.name)) {
            throw ProductAlreadyExistsException("Ya existe un producto con ese nombre '${product.name}'")
        }

        return productRepository.save(product)
    }

    fun findById(id: Long): Product {
        return productRepository.findById(id).orElseThrow {
            ProductNotFoundException("No se encontró el producto $id")
        }
    }
}