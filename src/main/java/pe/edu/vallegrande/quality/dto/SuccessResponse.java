package pe.edu.vallegrande.quality.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO para respuestas exitosas estandarizadas
 */
@Data
@AllArgsConstructor
public class SuccessResponse<T> {
    private String message;
    private T data;
    private int status;
    
    public SuccessResponse(String message, T data) {
        this.message = message;
        this.data = data;
        this.status = 200;
    }
}
