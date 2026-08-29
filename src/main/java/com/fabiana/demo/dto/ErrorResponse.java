package com.fabiana.demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Estructura estándar de respuesta de error")
public class ErrorResponse {

    @Schema(description = "Fecha y hora en que ocurrió el error", example = "2026-08-22T16:15:00")
    private LocalDateTime timestamp;

    @Schema(description = "Código de estado HTTP", example = "404")
    private Integer status;

    @Schema(description = "Nombre o descripción del error HTTP", example = "Not Found")
    private String error;

    @Schema(description = "Mensaje explicativo del error", example = "Producto no encontrado con ID: 10")
    private String message;

    @Schema(description = "Ruta o endpoint donde se originó la petición", example = "/api/v1/products/10")
    private String path;
}
