package pe.edu.vallegrande.quality.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import pe.edu.vallegrande.quality.dto.CreateUserRequest;
import pe.edu.vallegrande.quality.exception.ResourceNotFoundException;
import pe.edu.vallegrande.quality.model.User;
import pe.edu.vallegrande.quality.service.UserService;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllUsers_ShouldReturnUsersList() throws Exception {
        // Arrange
        List<User> users = Arrays.asList(
            new User("1", "Juan", "juan@test.com", 30),
            new User("2", "Ana", "ana@test.com", 25)
        );
        when(userService.getAllUsers()).thenReturn(users);

        // Act & Assert
        mockMvc.perform(get("/api/v1/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Usuarios obtenidos exitosamente"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data.length()").value(2))
                .andExpect(jsonPath("$.status").value(200));
    }

    @Test
    void createUser_WithValidData_ShouldCreateUser() throws Exception {
        // Arrange
        CreateUserRequest request = new CreateUserRequest();
        request.setName("Juan Pérez");
        request.setEmail("juan@test.com");
        request.setAge(30);

        User createdUser = new User("1", "Juan Pérez", "juan@test.com", 30);
        when(userService.createUser(any(CreateUserRequest.class))).thenReturn(createdUser);

        // Act & Assert
        mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Usuario creado exitosamente"))
                .andExpect(jsonPath("$.data.name").value("Juan Pérez"))
                .andExpect(jsonPath("$.status").value(201));
    }

    @Test
    void createUser_WithInvalidData_ShouldReturnBadRequest() throws Exception {
        // Arrange
        CreateUserRequest request = new CreateUserRequest();
        // Datos inválidos: nombre vacío

        // Act & Assert
        mockMvc.perform(post("/api/v1/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getUserById_WithValidId_ShouldReturnUser() throws Exception {
        // Arrange
        User user = new User("1", "Juan", "juan@test.com", 30);
        when(userService.findUserById("1")).thenReturn(user);

        // Act & Assert
        mockMvc.perform(get("/api/v1/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Usuario obtenido exitosamente"))
                .andExpect(jsonPath("$.data.id").value("1"))
                .andExpect(jsonPath("$.data.name").value("Juan"));
    }

    @Test
    void getUserById_WithInvalidId_ShouldReturnNotFound() throws Exception {
        // Arrange
        when(userService.findUserById("999")).thenThrow(new ResourceNotFoundException("Usuario no encontrado"));

        // Act & Assert
        mockMvc.perform(get("/api/v1/users/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Resource Not Found"));
    }

    @Test
    void deleteUser_WithValidId_ShouldReturnSuccess() throws Exception {
        // Arrange
        when(userService.deleteUser("1")).thenReturn(true);

        // Act & Assert
        mockMvc.perform(delete("/api/v1/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Usuario eliminado exitosamente"))
                .andExpect(jsonPath("$.data").value("Usuario con ID 1 eliminado"));
    }

    @Test
    void getUserStatistics_ShouldReturnStatistics() throws Exception {
        // Arrange
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", 10L);
        when(userService.getUserStatistics()).thenReturn(stats);

        // Act & Assert
        mockMvc.perform(get("/api/v1/users/statistics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Estadísticas obtenidas exitosamente"))
                .andExpect(jsonPath("$.data.totalUsers").value(10));
    }
}
