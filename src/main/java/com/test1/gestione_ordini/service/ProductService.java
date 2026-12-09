package com.test1.gestione_ordini.service;

import com.test1.gestione_ordini.dto.request.ProductRequest;
import com.test1.gestione_ordini.dto.response.ProductResponse;
import com.test1.gestione_ordini.entity.Product;
import com.test1.gestione_ordini.entity.ProductDocument;
import com.test1.gestione_ordini.kafka.model.ProductEvent;
import com.test1.gestione_ordini.kafka.model.ProductEventType;
import com.test1.gestione_ordini.mapper.ProductDocumentMongoMapper;
import com.test1.gestione_ordini.mapper.ProductMapper;
import com.test1.gestione_ordini.repository.ProductDocumentMongoRepository;
import com.test1.gestione_ordini.repository.ProductRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class ProductService {

    private final ProductDocumentMongoRepository repository;
    private final ProductDocumentMongoMapper mapper;
    private final ApplicationEventPublisher eventPublisher;
    private final ProductMapper productMapper;
    private final ProductRepository productRepository;

    public ProductService(
            ProductDocumentMongoRepository repository,
            ProductDocumentMongoMapper mapper,
            ProductMapper productMapper,
            ApplicationEventPublisher eventPublisher,
            ProductRepository productRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.eventPublisher = eventPublisher;
        this.productMapper = productMapper;
        this.productRepository = productRepository;
    }

    public ProductResponse create(ProductRequest request) {

        ProductDocument document = mapper.toDocument(request);

        ProductDocument saved = repository.save(document);

        return mapper.toResponse(saved);
    }

    public List<ProductResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ProductResponse findById(String id) {

        ProductDocument document = repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                NOT_FOUND,
                                "Product not found: " +
                                        id
                        )
                );

        return mapper.toResponse(document);
    }

    public ProductResponse update(
            String id,
            ProductRequest request) {

        ProductDocument document = repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                NOT_FOUND,
                                "Product not found: " +
                                        id
                        )
                );

        document.setName(request.name());
        document.setDescription(request.description());
        document.setPrice(request.price());
        document.setCategory(request.category());

        ProductDocument updated = repository.save(document);

        return mapper.toResponse(updated);
    }

    public void delete(String id) {

        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    NOT_FOUND,
                    "Product not found: " + id
            );
        }

        repository.deleteById(id);
    }

    public List<ProductResponse> findByCategory(String category) {

        return repository.findByCategory(category)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }


    public List<ProductResponse> searchByName(String name) {

        return repository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        Product product = productMapper.toEntity(request);

        Product savedProduct = productRepository.save(product);
        publishProductEvent(ProductEventType.CREATED, savedProduct);

        return productMapper.toResponse(savedProduct);
    }

    private void publishProductEvent(ProductEventType eventType, Product product) {
        ProductEvent event = new ProductEvent(
                UUID.randomUUID(),
                eventType,
                Instant.now(),
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getPrice()
        );

        eventPublisher.publishEvent(event);
    }

}
