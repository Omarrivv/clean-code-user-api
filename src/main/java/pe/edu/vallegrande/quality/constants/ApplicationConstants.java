package pe.edu.vallegrande.quality.constants;

/**
 * Constantes de la aplicación para evitar valores mágicos
 */
public final class ApplicationConstants {
    
    private ApplicationConstants() {
        // Clase de utilidad no debe ser instanciada
    }
    
    // Valores por defecto
    public static final int DEFAULT_AGE = 0;
    
    // Mensajes de respuesta
    public static final String USER_CREATED_SUCCESSFULLY = "Usuario creado exitosamente";
    public static final String USER_DELETED_SUCCESSFULLY = "Usuario eliminado exitosamente";
    public static final String USER_NOT_FOUND = "Usuario no encontrado";
    public static final String USERS_RETRIEVED_SUCCESSFULLY = "Usuarios obtenidos exitosamente";
    public static final String USER_RETRIEVED_SUCCESSFULLY = "Usuario obtenido exitosamente";
    
    // Códigos de estado HTTP
    public static final int HTTP_OK = 200;
    public static final int HTTP_CREATED = 201;
    public static final int HTTP_NOT_FOUND = 404;
    public static final int HTTP_BAD_REQUEST = 400;
    public static final int HTTP_INTERNAL_SERVER_ERROR = 500;
}
