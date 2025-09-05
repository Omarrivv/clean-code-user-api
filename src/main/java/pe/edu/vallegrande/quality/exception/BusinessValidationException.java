package pe.edu.vallegrande.quality.exception;

/**
 * Excepción personalizada para validaciones de negocio
 */
public class BusinessValidationException extends RuntimeException {
    
    public BusinessValidationException(String message) {
        super(message);
    }
    
    public BusinessValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
