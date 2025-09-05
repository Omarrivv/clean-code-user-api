package pe.edu.vallegrande.quality.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pe.edu.vallegrande.quality.constants.ApplicationConstants;
import pe.edu.vallegrande.quality.dto.CreateUserRequest;
import pe.edu.vallegrande.quality.exception.BusinessValidationException;
import pe.edu.vallegrande.quality.exception.ResourceNotFoundException;
import pe.edu.vallegrande.quality.model.User;
import pe.edu.vallegrande.quality.repository.UserRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private CreateUserRequest validCreateUserRequest;
    private User validUser;

    @BeforeEach
    void setUp() {
        validCreateUserRequest = new CreateUserRequest();
        validCreateUserRequest.setName("Juan Pérez");
        validCreateUserRequest.setEmail("juan@test.com");
        validCreateUserRequest.setAge(30);

        validUser = new User("1", "Juan Pérez", "juan@test.com", 30);
    }

    @Test
    void getAllUsers_ShouldReturnSortedUsers() {
        // Arrange
        List<User> unsortedUsers = Arrays.asList(
            new User("2", "Zuleyka", "z@test.com", 25),
            new User("1", "Ana", "a@test.com", 30)
        );
        when(userRepository.findAll()).thenReturn(unsortedUsers);

        // Act
        List<User> result = userService.getAllUsers();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Ana", result.get(0).getName());
        assertEquals("Zuleyka", result.get(1).getName());
    }

    @Test
    void createUser_WithValidData_ShouldCreateUser() {
        // Arrange
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(userRepository.save(any(User.class))).thenReturn(validUser);

        // Act
        User result = userService.createUser(validCreateUserRequest);

        // Assert
        assertNotNull(result);
        assertEquals("Juan Pérez", result.getName());
        assertEquals("juan@test.com", result.getEmail());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void createUser_WithExistingEmail_ShouldThrowException() {
        // Arrange
        when(userRepository.existsByEmail(anyString())).thenReturn(true);

        // Act & Assert
        BusinessValidationException exception = assertThrows(
            BusinessValidationException.class,
            () -> userService.createUser(validCreateUserRequest)
        );
        
        assertTrue(exception.getMessage().contains("Ya existe un usuario con el email"));
        verify(userRepository, never()).save(any());
    }

    @Test
    void findUserById_WithValidId_ShouldReturnUser() {
        // Arrange
        when(userRepository.findById("1")).thenReturn(Optional.of(validUser));

        // Act
        User result = userService.findUserById("1");

        // Assert
        assertNotNull(result);
        assertEquals("1", result.getId());
        assertEquals("Juan Pérez", result.getName());
    }

    @Test
    void findUserById_WithInvalidId_ShouldThrowException() {
        // Arrange
        when(userRepository.findById("999")).thenReturn(Optional.empty());

        // Act & Assert
        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> userService.findUserById("999")
        );
        
        assertEquals(ApplicationConstants.USER_NOT_FOUND, exception.getMessage());
    }

    @Test
    void findUserById_WithNullId_ShouldThrowException() {
        // Act & Assert
        BusinessValidationException exception = assertThrows(
            BusinessValidationException.class,
            () -> userService.findUserById(null)
        );
        
        assertTrue(exception.getMessage().contains("ID del usuario no puede estar vacío"));
    }

    @Test
    void deleteUser_WithValidId_ShouldDeleteUser() {
        // Arrange
        when(userRepository.deleteById("1")).thenReturn(true);

        // Act
        boolean result = userService.deleteUser("1");

        // Assert
        assertTrue(result);
        verify(userRepository).deleteById("1");
    }

    @Test
    void deleteUser_WithInvalidId_ShouldThrowException() {
        // Arrange
        when(userRepository.deleteById("999")).thenReturn(false);

        // Act & Assert
        ResourceNotFoundException exception = assertThrows(
            ResourceNotFoundException.class,
            () -> userService.deleteUser("999")
        );
        
        assertEquals(ApplicationConstants.USER_NOT_FOUND, exception.getMessage());
    }

    @Test
    void getUserStatistics_ShouldReturnCorrectData() {
        // Arrange
        when(userRepository.count()).thenReturn(5L);

        // Act
        var result = userService.getUserStatistics();

        // Assert
        assertNotNull(result);
        assertEquals(5L, result.get("totalUsers"));
        assertTrue(result.containsKey("timestamp"));
    }
}
