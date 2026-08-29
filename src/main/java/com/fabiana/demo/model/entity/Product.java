package com.fabiana.demo.model.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidad representativa de un Producto en el sistema")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único del producto", example = "1")
    private Long id;

    @Column(nullable = false, length = 150)
    @Schema(description = "Nombre o título del producto", example = "Laptop Lenovo ThinkPad", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @Column(length = 500)
    @Schema(description = "Descripción detallada del producto", example = "Laptop con procesador Intel Core i7, 16GB RAM, 512GB SSD")
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    @Schema(description = "Precio unitario del producto", example = "899.99", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal price;

    @Column(nullable = false)
    @Schema(description = "Cantidad disponible en inventario", example = "25", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer stock;

    @Column(nullable = false)
    @Schema(description = "Estado de disponibilidad del producto", example = "true", requiredMode = Schema.RequiredMode.REQUIRED)
    @Builder.Default
    private Boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Schema(description = "Fecha y hora de creación del registro", example = "2026-08-22T16:00:00")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @Schema(description = "Fecha y hora de la última actualización", example = "2026-08-22T16:30:00")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        if (this.active == null) {
            this.active = true;
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
