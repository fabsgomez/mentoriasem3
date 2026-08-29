package com.fabiana.demo.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fabiana.demo.dto.ProductRequestDTO;
import com.fabiana.demo.dto.ProductResponseDTO;
import com.fabiana.demo.exception.GlobalExceptionHandler;
import com.fabiana.demo.exception.ResourceNotFoundException;
import com.fabiana.demo.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    private ProductResponseDTO sampleResponseDTO;
    private ProductRequestDTO sampleRequestDTO;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        mockMvc = MockMvcBuilders
                .standaloneSetup(productController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        sampleRequestDTO = ProductRequestDTO.builder()
                .name("Laptop Gamer")
                .description("Laptop potente con RTX 4080")
                .price(new BigDecimal("1899.99"))
                .stock(10)
                .active(true)
                .build();

        sampleResponseDTO = ProductResponseDTO.builder()
                .id(1L)
                .name("Laptop Gamer")
                .description("Laptop potente con RTX 4080")
                .price(new BigDecimal("1899.99"))
                .stock(10)
                .active(true)
                .createdAt(LocalDateTime.now())
                .build();
    }

    @Test
    @DisplayName("POST /api/v1/products - Debe crear un producto y retornar 201 Created")
    void testCreateProduct() throws Exception {
        when(productService.createProduct(any(ProductRequestDTO.class))).thenReturn(sampleResponseDTO);

        mockMvc.perform(post("/api/v1/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleRequestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Laptop Gamer"))
                .andExpect(jsonPath("$.price").value(1899.99))
                .andExpect(jsonPath("$.stock").value(10));
    }

    @Test
    @DisplayName("GET /api/v1/products - Debe listar todos los productos y retornar 200 OK")
    void testGetAllProducts() throws Exception {
        List<ProductResponseDTO> list = Arrays.asList(sampleResponseDTO);
        when(productService.getAllProducts()).thenReturn(list);

        mockMvc.perform(get("/api/v1/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Laptop Gamer"));
    }

    @Test
    @DisplayName("GET /api/v1/products/{id} - Debe retornar un producto existente con 200 OK")
    void testGetProductByIdFound() throws Exception {
        when(productService.getProductById(1L)).thenReturn(sampleResponseDTO);

        mockMvc.perform(get("/api/v1/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Laptop Gamer"));
    }

    @Test
    @DisplayName("GET /api/v1/products/{id} - Debe retornar 404 Not Found si no existe")
    void testGetProductByIdNotFound() throws Exception {
        when(productService.getProductById(99L))
                .thenThrow(new ResourceNotFoundException("Producto no encontrado con el ID: 99"));

        mockMvc.perform(get("/api/v1/products/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Producto no encontrado con el ID: 99"));
    }

    @Test
    @DisplayName("PUT /api/v1/products/{id} - Debe actualizar un producto y retornar 200 OK")
    void testUpdateProduct() throws Exception {
        ProductResponseDTO updatedResponse = ProductResponseDTO.builder()
                .id(1L)
                .name("Laptop Gamer Actualizada")
                .description("Descripción actualizada")
                .price(new BigDecimal("1799.99"))
                .stock(8)
                .active(true)
                .build();

        when(productService.updateProduct(eq(1L), any(ProductRequestDTO.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/api/v1/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleRequestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Laptop Gamer Actualizada"))
                .andExpect(jsonPath("$.price").value(1799.99));
    }

    @Test
    @DisplayName("DELETE /api/v1/products/{id} - Debe eliminar un producto y retornar 204 No Content")
    void testDeleteProduct() throws Exception {
        doNothing().when(productService).deleteProduct(1L);

        mockMvc.perform(delete("/api/v1/products/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("DELETE /api/v1/products/{id} - Debe retornar 404 Not Found si no existe al eliminar")
    void testDeleteProductNotFound() throws Exception {
        doThrow(new ResourceNotFoundException("Producto no encontrado con el ID: 99"))
                .when(productService).deleteProduct(99L);

        mockMvc.perform(delete("/api/v1/products/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}
