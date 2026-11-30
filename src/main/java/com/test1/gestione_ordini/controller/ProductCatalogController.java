package com.test1.gestione_ordini.controller;

import com.test1.gestione_ordini.dto.request.ProductRequest;
import com.test1.gestione_ordini.dto.response.ProductResponse;
import com.test1.gestione_ordini.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/catalog/products")
public class ProductCatalogController {

    private final ProductService service;

    public ProductCatalogController(ProductService service) {
        this.service = service;
    }

    @PostMapping("/admin/create")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse create(@Valid @RequestBody ProductRequest request) {

        return service.create(request);
    }

    @GetMapping("/public/all")
    public List<ProductResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/user/{id}")
    public ProductResponse findById(@PathVariable String id) {
        return service.findById(id);
    }

    @PutMapping("/admin/update/{id}")
    public ProductResponse update(
            @PathVariable String id,
            @Valid @RequestBody ProductRequest request) {

        return service.update(id, request);
    }

    @DeleteMapping("/admin/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/user/category/{category}")
    public List<ProductResponse> findByCategory(@PathVariable String category) {

        return service.findByCategory(category);
    }

    @GetMapping("/user/search")
    public List<ProductResponse> searchByName(
            @RequestParam String name) {

        return service.searchByName(name);
    }
}
