package com.fabiana.demo.service.impl;

import com.fabiana.demo.dto.ProductRequestDTO;
import com.fabiana.demo.dto.ProductResponseDTO;
import com.fabiana.demo.exception.ResourceNotFoundException;
import com.fabiana.demo.model.entity.Product;
import com.fabiana.demo.repository.ProductRepository;
import com.fabiana.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {
        if (requestDTO.getName() == null || requestDTO.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio");
        }
        if (requestDTO.getPrice() == null) {
            throw new IllegalArgumentException("El precio del producto es obligatorio");
        }
        if (requestDTO.getStock() == null) {
            throw new IllegalArgumentException("El stock del producto es obligatorio");
        }

        Product product = Product.builder()
                .name(requestDTO.getName().trim())
                .description(requestDTO.getDescription())
                .price(requestDTO.getPrice())
                .stock(requestDTO.getStock())
                .active(requestDTO.getActive() != null ? requestDTO.getActive() : true)
                .build();

        Product savedProduct = productRepository.save(product);
        return mapToResponseDTO(savedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con el ID: " + id));
        return mapToResponseDTO(product);
    }

    @Override
    @Transactional
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con el ID: " + id));

        if (requestDTO.getName() != null && !requestDTO.getName().trim().isEmpty()) {
            existingProduct.setName(requestDTO.getName().trim());
        }
        if (requestDTO.getDescription() != null) {
            existingProduct.setDescription(requestDTO.getDescription());
        }
        if (requestDTO.getPrice() != null) {
            existingProduct.setPrice(requestDTO.getPrice());
        }
        if (requestDTO.getStock() != null) {
            existingProduct.setStock(requestDTO.getStock());
        }
        if (requestDTO.getActive() != null) {
            existingProduct.setActive(requestDTO.getActive());
        }

        Product updatedProduct = productRepository.save(existingProduct);
        return mapToResponseDTO(updatedProduct);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Producto no encontrado con el ID: " + id);
        }
        productRepository.deleteById(id);
    }

    private ProductResponseDTO mapToResponseDTO(Product product) {
        return ProductResponseDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stock(product.getStock())
                .active(product.getActive())
                .createdAt(product.getCreatedAt())
                .updatedAt(product.getUpdatedAt())
                .build();
    }
}
