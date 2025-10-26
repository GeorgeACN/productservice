package com.quickshop.productservice.controller;

import com.quickshop.productservice.entity.Product;
import com.quickshop.productservice.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Obtener todos los productos
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.listar();
    }

    // Obtener un producto por ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productService.obtener(id);
    }

    // Crear un producto
    @PostMapping
    public Product saveProduct(@RequestBody Product product) {
        return productService.guardar(product);
    }

    // Actualizar un producto
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Product existente = productService.obtener(id);
        if (existente != null) {
            existente.setNombre(product.getNombre());
            existente.setDescripcion(product.getDescripcion());
            existente.setPrecio(product.getPrecio());
            existente.setCategoriaId(product.getCategoriaId());
            existente.setUsuarioId(product.getUsuarioId());
            return productService.guardar(existente);
        }
        return null;
    }

    // Eliminar un producto
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.eliminar(id);
    }

    // Obtener producto con detalles de categoría y usuario
    @GetMapping("/{id}/detalles")
    public Map<String, Object> obtenerDetalles(@PathVariable Long id) {
        return productService.obtenerDetalles(id);
    }
}
