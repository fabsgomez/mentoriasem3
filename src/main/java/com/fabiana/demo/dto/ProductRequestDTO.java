package com.fabiana.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Datos para la creación o actualización de un Producto")
public class ProductRequestDTO {

    @Schema(description = "Nombre o título del producto", example = "Monitor Dell UltraSharp 27 pulgadas", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @Schema(description = "Descripción detallada del producto", example = "Monitor 4K UHD con puerto USB-C y panel IPS")
    private String description;

    @Schema(description = "Precio unitario del producto en USD", example = "450.50", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal price;

    @Schema(description = "Cantidad disponible en inventario", example = "15", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer stock;

    @Schema(description = "Indica si el producto está activo para la venta", example = "true")
    @Builder.Default
    private Boolean active = true;
}
