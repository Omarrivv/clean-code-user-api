package pe.edu.vallegrande.quality.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO para respuestas de error estandarizadas
 */
@Data
@AllArgsConstructor
public class ErrorResponse {
    private String error;
    private String message;
    private int status;
}
