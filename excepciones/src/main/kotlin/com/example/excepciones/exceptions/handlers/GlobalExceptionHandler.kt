package com.example.excepciones.exceptions.handlers

import com.example.excepciones.exceptions.ProductAlreadyExistsException
import com.example.excepciones.exceptions.ProductNotFoundException
import com.example.excepciones.exceptions.StockOutOfRangeException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(StockOutOfRangeException::class)
    fun handleStockOutOfRange(ex: StockOutOfRangeException): ResponseEntity<ErrorResponse> =
        ResponseEntity(
            ErrorResponse(ex.message ?: "El stock excede el límite permitido", HttpStatus.BAD_REQUEST.value()),
            HttpStatus.BAD_REQUEST
        )

    @ExceptionHandler(ProductAlreadyExistsException::class)
    fun handleProductExists(ex: ProductAlreadyExistsException): ResponseEntity<ErrorResponse> =
        ResponseEntity(
            ErrorResponse(ex.message ?: "Ya existe un producto con ese nombre", HttpStatus.BAD_REQUEST.value()),
            HttpStatus.BAD_REQUEST
        )

    @ExceptionHandler(ProductNotFoundException::class)
    fun handleNotFound(ex: ProductNotFoundException): ResponseEntity<ErrorResponse> =
        ResponseEntity(
            ErrorResponse(ex.message ?: "Producto no encontrado", HttpStatus.NOT_FOUND.value()),
            HttpStatus.NOT_FOUND
        )
}