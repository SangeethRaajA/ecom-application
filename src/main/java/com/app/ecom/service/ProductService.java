package com.app.ecom.service;

import com.app.ecom.dto.ProductRequestDTO;
import com.app.ecom.dto.ProductResponseDTO;
import com.app.ecom.model.Product;
import com.app.ecom.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {
        Product product = new Product();
        updateProductFormRequest(product, productRequestDTO);
        Product saveProduct = productRepository.save(product);
        return mapToProductResponse(saveProduct);
    }

    private void updateProductFormRequest(Product product, ProductRequestDTO productRequestDTO) {
        product.setName(productRequestDTO.getName());
        product.setDescription(productRequestDTO.getDescription());
        product.setCategory(productRequestDTO.getCategory());
        product.setPrice(productRequestDTO.getPrice());
        product.setStockQuantity(productRequestDTO.getStockQuantity());
        product.setImageUrl(productRequestDTO.getImageUrl());
        productRepository.save(product);
    }

    private ProductResponseDTO mapToProductResponse(Product saveProduct) {
        ProductResponseDTO response = new ProductResponseDTO();
        response.setId(String.valueOf(saveProduct.getId()));
        response.setName(saveProduct.getName());
        response.setPrice(saveProduct.getPrice());
        response.setCategory(saveProduct.getCategory());
        response.setDescription(saveProduct.getDescription());
        response.setPrice(saveProduct.getPrice());
        response.setImageUrl(saveProduct.getImageUrl());
        response.setStockQuantity(saveProduct.getStockQuantity());
        response.setActive(saveProduct.isActive());
        return response;
    }


    public Optional<ProductResponseDTO> updateProduct(Long id, ProductRequestDTO productRequestDTO) {
        return productRepository.findById(id)
                .map(existingProduct -> {
                    updateProductFormRequest(existingProduct, productRequestDTO);
                    Product savedProduct = productRepository.save(existingProduct);
                    return mapToProductResponse(savedProduct);
                });
    }

    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findByActiveTrue().stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());
    }

    public boolean deleteProduct(Long id) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setActive(false);
                    productRepository.save(product);
                    return true;
                }).orElse(false);
    }

    public List<ProductResponseDTO> searchProducts(String keyword) {
        return  productRepository.searchProducts(keyword).stream()
                .map(this :: mapToProductResponse)
                .collect(Collectors.toList());
    }
}
