
package pe.edu.vallegrande.quality.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.edu.vallegrande.quality.constants.ApplicationConstants;
import pe.edu.vallegrande.quality.dto.CreateUserRequest;
import pe.edu.vallegrande.quality.exception.BusinessValidationException;
import pe.edu.vallegrande.quality.exception.ResourceNotFoundException;
import pe.edu.vallegrande.quality.model.User;
import pe.edu.vallegrande.quality.repository.UserRepository;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Servicio para la gestión de usuarios.
 * Aplicando inyección de dependencias y separación de responsabilidades.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    
    private final UserRepository userRepository;
    
    /**
     * Obtiene todos los usuarios ordenados por nombre
     * @return Lista de usuarios ordenada
     */
    public List<User> getAllUsers() {
        log.info("Obteniendo todos los usuarios");
        List<User> users = userRepository.findAll();
        return sortUsersByName(users);
    }
    
    /**
     * Crea un nuevo usuario
     * @param createUserRequest Datos del usuario a crear
     * @return Usuario creado
     */
    public User createUser(CreateUserRequest createUserRequest) {
        log.info("Creando usuario con email: {}", createUserRequest.getEmail());
        
        validateUserCreation(createUserRequest);
        
        User user = buildUserFromRequest(createUserRequest);
        user.setId(generateUserId());
        
        User savedUser = userRepository.save(user);
        log.info("Usuario creado exitosamente con ID: {}", savedUser.getId());
        
        return savedUser;
    }
    
    /**
     * Busca un usuario por ID
     * @param id ID del usuario
     * @return Usuario encontrado
     * @throws ResourceNotFoundException si no se encuentra el usuario
     */
    public User findUserById(String id) {
        log.info("Buscando usuario con ID: {}", id);
        
        validateUserId(id);
        
        return userRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Usuario no encontrado con ID: {}", id);
                    return new ResourceNotFoundException(ApplicationConstants.USER_NOT_FOUND);
                });
    }
    
    /**
     * Elimina un usuario por ID
     * @param id ID del usuario a eliminar
     * @return true si se eliminó correctamente
     * @throws ResourceNotFoundException si no se encuentra el usuario
     */
    public boolean deleteUser(String id) {
        log.info("Eliminando usuario con ID: {}", id);
        
        validateUserId(id);
        
        if (!userRepository.deleteById(id)) {
            log.warn("Intento de eliminar usuario inexistente con ID: {}", id);
            throw new ResourceNotFoundException(ApplicationConstants.USER_NOT_FOUND);
        }
        
        log.info("Usuario eliminado exitosamente con ID: {}", id);
        return true;
    }
    
    /**
     * Obtiene estadísticas de usuarios
     * @return Mapa con estadísticas
     */
    public Map<String, Object> getUserStatistics() {
        log.info("Obteniendo estadísticas de usuarios");
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userRepository.count());
        stats.put("timestamp", new Date());
        
        return stats;
    }
    
    // Métodos privados de utilidad
    
    private void validateUserCreation(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessValidationException("Ya existe un usuario con el email: " + request.getEmail());
        }
    }
    
    private void validateUserId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new BusinessValidationException("El ID del usuario no puede estar vacío");
        }
    }
    
    private User buildUserFromRequest(CreateUserRequest request) {
        return new User(
                request.getName().trim(),
                request.getEmail().toLowerCase().trim(),
                request.getAge() != null ? request.getAge() : ApplicationConstants.DEFAULT_AGE
        );
    }
    
    private String generateUserId() {
        return UUID.randomUUID().toString();
    }
    
    private List<User> sortUsersByName(List<User> users) {
        return users.stream()
                .sorted((user1, user2) -> {
                    String name1 = user1.getName() != null ? user1.getName() : "";
                    String name2 = user2.getName() != null ? user2.getName() : "";
                    return name1.compareToIgnoreCase(name2);
                })
                .collect(Collectors.toList());
    }
}
