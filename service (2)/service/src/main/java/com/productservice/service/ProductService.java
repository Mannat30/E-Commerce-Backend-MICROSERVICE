package com.productservice.service;

import com.productservice.client.AuthClient;
import com.productservice.dto.ProductDto;
import com.productservice.entity.Product;
import com.productservice.kafka.KafkaProducerService;
import com.productservice.repository.ProductRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;
    private final AuthClient authClient;
    private final KafkaProducerService kafkaProducerService;

    public ProductService(
            ProductRepository repo,
            AuthClient authClient,
            KafkaProducerService kafkaProducerService){

        this.repo = repo;
        this.authClient = authClient;
        this.kafkaProducerService = kafkaProducerService;
    }

    public Product addProduct(
            ProductDto dto){

        Product product = new Product();

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        product.setCategory(dto.getCategory());

        Product savedProduct = repo.save(product);

        // Send event to Kafka
        kafkaProducerService.sendMessage(
                "Product Created : "
                        + savedProduct.getName()
        );

        return savedProduct;
    }

    public List<Product> getAllProducts(){

        return repo.findAll();
    }

    public Product getProductById(
            Long id){

        return repo.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Product not found"
                        )
                );
    }

    public Product updateProduct(
            Long id,
            ProductDto dto){

        Product product = getProductById(id);

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());
        product.setCategory(dto.getCategory());

        return repo.save(product);
    }

    public void deleteProduct(
            Long id){

        repo.deleteById(id);
    }

    @CircuitBreaker(
            name = "authService",
            fallbackMethod = "fallbackResponse"
    )
    public String validate(
            String token){

        return authClient.validateToken(
                token
        );
    }

    public String fallbackResponse(
            String token,
            Exception e){

        return "Auth Service is down";
    }
}