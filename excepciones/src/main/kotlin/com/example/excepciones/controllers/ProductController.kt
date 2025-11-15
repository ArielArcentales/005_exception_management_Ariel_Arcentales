package com.example.excepciones.controllers

import com.example.excepciones.models.Product
import com.example.excepciones.services.ProductService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(value = ["api/products"])
class ProductController(
    private val productService: ProductService
) {

    @PostMapping
    fun save(@RequestBody product: Product): Product {

        return productService.save(product)
    }

    @GetMapping
    fun findById(@RequestParam id: Long): Product {

        return productService.findById(id)
    }
}
