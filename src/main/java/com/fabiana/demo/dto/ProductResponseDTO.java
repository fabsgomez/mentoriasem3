package com.fabiana.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Respuesta con los datos detallados del Producto")
public class ProductResponseDTO {

    @Schema(description = "Identificador único del producto", example = "1")
    private Long id;

    @Schema(description = "Nombre o título del producto", example = "Monitor Dell UltraSharp 27 pulgadas")
    private String name;

    @Schema(description = "Descripción detallada del producto", example = "Monitor 4K UHD con puerto USB-C y panel IPS")
    private String description;

    @Schema(description = "Precio unitario del producto", example = "450.50")
    private BigDecimal price;

    @Schema(description = "Cantidad disponible en inventario", example = "15")
    private Integer stock;

    @Schema(description = "Estado de actividad del producto", example = "true")
    private Boolean active;

    @Schema(description = "Fecha y hora de creación", example = "2026-08-22T16:00:00")
    private LocalDateTime createdAt;

    @Schema(description = "Fecha y hora de última modificación", example = "2026-08-22T16:30:00")
    private LocalDateTime updatedAt;
}
