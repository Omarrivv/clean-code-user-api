
package pe.edu.vallegrande.quality.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.vallegrande.quality.constants.ApplicationConstants;
import pe.edu.vallegrande.quality.dto.CreateUserRequest;
import pe.edu.vallegrande.quality.dto.SuccessResponse;
import pe.edu.vallegrande.quality.model.User;
import pe.edu.vallegrande.quality.service.UserService;

import java.util.List;
import java.util.Map;

/**
 * Controlador REST para la gestión de usuarios.
 * Aplicando inyección por constructor, nombres descriptivos y respuestas tipadas.
 */
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {
    
    private final UserService userService;
    
    /**
     * Obtiene todos los usuarios
     * @return Lista de usuarios
     */
    @GetMapping
    public ResponseEntity<SuccessResponse<List<User>>> getAllUsers() {
        log.info("Solicitada lista de todos los usuarios");
        
        List<User> users = userService.getAllUsers();
        SuccessResponse<List<User>> response = new SuccessResponse<>(
                ApplicationConstants.USERS_RETRIEVED_SUCCESSFULLY,
                users,
                ApplicationConstants.HTTP_OK
        );
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Crea un nuevo usuario
     * @param createUserRequest Datos del usuario a crear
     * @return Usuario creado
     */
    @PostMapping
    public ResponseEntity<SuccessResponse<User>> createUser(@Valid @RequestBody CreateUserRequest createUserRequest) {
        log.info("Solicitada creación de usuario con email: {}", createUserRequest.getEmail());
        
        User createdUser = userService.createUser(createUserRequest);
        SuccessResponse<User> response = new SuccessResponse<>(
                ApplicationConstants.USER_CREATED_SUCCESSFULLY,
                createdUser,
                ApplicationConstants.HTTP_CREATED
        );
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
     * Obtiene un usuario por ID
     * @param userId ID del usuario
     * @return Usuario encontrado
     */
    @GetMapping("/{userId}")
    public ResponseEntity<SuccessResponse<User>> getUserById(@PathVariable String userId) {
        log.info("Solicitado usuario con ID: {}", userId);
        
        User user = userService.findUserById(userId);
        SuccessResponse<User> response = new SuccessResponse<>(
                ApplicationConstants.USER_RETRIEVED_SUCCESSFULLY,
                user,
                ApplicationConstants.HTTP_OK
        );
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Elimina un usuario por ID
     * @param userId ID del usuario a eliminar
     * @return Confirmación de eliminación
     */
    @DeleteMapping("/{userId}")
    public ResponseEntity<SuccessResponse<String>> deleteUser(@PathVariable String userId) {
        log.info("Solicitada eliminación de usuario con ID: {}", userId);
        
        userService.deleteUser(userId);
        SuccessResponse<String> response = new SuccessResponse<>(
                ApplicationConstants.USER_DELETED_SUCCESSFULLY,
                "Usuario con ID " + userId + " eliminado",
                ApplicationConstants.HTTP_OK
        );
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtiene estadísticas de usuarios
     * @return Estadísticas del sistema
     */
    @GetMapping("/statistics")
    public ResponseEntity<SuccessResponse<Map<String, Object>>> getUserStatistics() {
        log.info("Solicitadas estadísticas de usuarios");
        
        Map<String, Object> statistics = userService.getUserStatistics();
        SuccessResponse<Map<String, Object>> response = new SuccessResponse<>(
                "Estadísticas obtenidas exitosamente",
                statistics,
                ApplicationConstants.HTTP_OK
        );
        
        return ResponseEntity.ok(response);
    }
}
