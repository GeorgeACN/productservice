package com.quickshop.productservice.service;

import com.quickshop.productservice.entity.*;
import com.quickshop.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final RestTemplate restTemplate;

    public ProductService(ProductRepository productRepository, RestTemplate restTemplate) {
        this.productRepository = productRepository;
        this.restTemplate = restTemplate;
    }

    public List<Product> listar() { return productRepository.findAll(); }

    public Product guardar(Product p) { return productRepository.save(p); }

    public Product obtener(Long id) { return productRepository.findById(id).orElse(null); }

    public void eliminar(Long id) { productRepository.deleteById(id); }

    public Map<String, Object> obtenerDetalles(Long id) {
        Product p = obtener(id);
        if (p == null) return null;

        Map<String, Object> datos = new HashMap<>();
        datos.put("producto", p);

        Category categoria = restTemplate.getForObject(
            "http://localhost:8081/api/categories/" + p.getCategoriaId(), 
            Category.class
        );
        datos.put("categoria", categoria);

        User usuario = restTemplate.getForObject(
            "http://localhost:8082/api/users/" + p.getUsuarioId(), 
            User.class
        );
        datos.put("usuario", usuario);

        return datos;
    }
}