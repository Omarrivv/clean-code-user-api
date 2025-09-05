
package pe.edu.vallegrande.quality.repository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import pe.edu.vallegrande.quality.model.User;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Repositorio para el manejo de usuarios en memoria.
 * Aplicando thread-safety y encapsulación.
 */
@Repository
@Slf4j
public class UserRepository {
    
    // Uso de ConcurrentHashMap para thread-safety
    private final Map<String, User> userStorage = new ConcurrentHashMap<>();
    
    /**
     * Obtiene todos los usuarios
     * @return Lista defensiva de usuarios
     */
    public List<User> findAll() {
        log.debug("Obteniendo todos los usuarios. Total: {}", userStorage.size());
        return new ArrayList<>(userStorage.values());
    }
    
    /**
     * Guarda un usuario
     * @param user Usuario a guardar
     * @return Usuario guardado
     */
    public User save(User user) {
        Objects.requireNonNull(user, "El usuario no puede ser nulo");
        Objects.requireNonNull(user.getId(), "El ID del usuario no puede ser nulo");
        
        log.debug("Guardando usuario con ID: {}", user.getId());
        userStorage.put(user.getId(), user);
        return user;
    }
    
    /**
     * Busca un usuario por ID
     * @param id ID del usuario
     * @return Optional con el usuario encontrado
     */
    public Optional<User> findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return Optional.empty();
        }
        
        log.debug("Buscando usuario con ID: {}", id);
        return Optional.ofNullable(userStorage.get(id));
    }
    
    /**
     * Elimina un usuario por ID
     * @param id ID del usuario a eliminar
     * @return true si se eliminó, false si no existía
     */
    public boolean deleteById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        
        log.debug("Eliminando usuario con ID: {}", id);
        return userStorage.remove(id) != null;
    }
    
    /**
     * Verifica si existe un usuario con el email dado
     * @param email Email a verificar
     * @return true si existe
     */
    public boolean existsByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        
        return userStorage.values().stream()
                .anyMatch(user -> email.equalsIgnoreCase(user.getEmail()));
    }
    
    /**
     * Cuenta el total de usuarios
     * @return Número total de usuarios
     */
    public long count() {
        return userStorage.size();
    }
}
