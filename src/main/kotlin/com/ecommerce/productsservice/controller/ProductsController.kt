package com.ecommerce.productsservice.controller

import com.ecommerce.productsservice.model.Product
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/products")
class ProductsController {
    private val products = listOf(
        Product(1, "Product A", 10.0),
        Product(2, "Product B", 20.0),
        Product(3, "Product C", 15.5)
    )

    @GetMapping
    fun getProducts(): ResponseEntity<List<Product>>{
        return ResponseEntity.ok(products)
    }

    @GetMapping("/{id}")
    fun getProduct(@PathVariable id: Long): ResponseEntity<Product>{
        val product = products.find { it.id == id }
        return if(product != null)
            ResponseEntity.ok(product)
        else
            ResponseEntity.notFound().build()
    }
}