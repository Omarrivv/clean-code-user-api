package pe.edu.vallegrande.quality.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pe.edu.vallegrande.quality.model.User;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class UserRepositoryTest {

    private UserRepository userRepository;
    private User testUser;

    @BeforeEach
    void setUp() {
        userRepository = new UserRepository();
        testUser = new User("1", "Test User", "test@example.com", 25);
    }

    @Test
    void save_ShouldStoreUser() {
        // Act
        User savedUser = userRepository.save(testUser);

        // Assert
        assertNotNull(savedUser);
        assertEquals(testUser.getId(), savedUser.getId());
        assertEquals(1, userRepository.count());
    }

    @Test
    void save_WithNullUser_ShouldThrowException() {
        // Act & Assert
        assertThrows(NullPointerException.class, () -> userRepository.save(null));
    }

    @Test
    void findById_WithExistingId_ShouldReturnUser() {
        // Arrange
        userRepository.save(testUser);

        // Act
        Optional<User> result = userRepository.findById("1");

        // Assert
        assertTrue(result.isPresent());
        assertEquals("1", result.get().getId());
    }

    @Test
    void findById_WithNonExistingId_ShouldReturnEmpty() {
        // Act
        Optional<User> result = userRepository.findById("999");

        // Assert
        assertFalse(result.isPresent());
    }

    @Test
    void findById_WithNullId_ShouldReturnEmpty() {
        // Act
        Optional<User> result = userRepository.findById(null);

        // Assert
        assertFalse(result.isPresent());
    }

    @Test
    void findAll_ShouldReturnAllUsers() {
        // Arrange
        User user2 = new User("2", "User 2", "user2@example.com", 30);
        userRepository.save(testUser);
        userRepository.save(user2);

        // Act
        List<User> users = userRepository.findAll();

        // Assert
        assertEquals(2, users.size());
        assertTrue(users.contains(testUser));
        assertTrue(users.contains(user2));
    }

    @Test
    void deleteById_WithExistingId_ShouldReturnTrue() {
        // Arrange
        userRepository.save(testUser);

        // Act
        boolean result = userRepository.deleteById("1");

        // Assert
        assertTrue(result);
        assertEquals(0, userRepository.count());
    }

    @Test
    void deleteById_WithNonExistingId_ShouldReturnFalse() {
        // Act
        boolean result = userRepository.deleteById("999");

        // Assert
        assertFalse(result);
    }

    @Test
    void existsByEmail_WithExistingEmail_ShouldReturnTrue() {
        // Arrange
        userRepository.save(testUser);

        // Act
        boolean result = userRepository.existsByEmail("test@example.com");

        // Assert
        assertTrue(result);
    }

    @Test
    void existsByEmail_WithNonExistingEmail_ShouldReturnFalse() {
        // Act
        boolean result = userRepository.existsByEmail("nonexistent@example.com");

        // Assert
        assertFalse(result);
    }

    @Test
    void existsByEmail_CaseInsensitive_ShouldReturnTrue() {
        // Arrange
        userRepository.save(testUser);

        // Act
        boolean result = userRepository.existsByEmail("TEST@EXAMPLE.COM");

        // Assert
        assertTrue(result);
    }

    @Test
    void count_ShouldReturnCorrectNumber() {
        // Arrange
        assertEquals(0, userRepository.count());
        
        userRepository.save(testUser);
        assertEquals(1, userRepository.count());
        
        User user2 = new User("2", "User 2", "user2@example.com", 30);
        userRepository.save(user2);
        assertEquals(2, userRepository.count());
        
        userRepository.deleteById("1");
        assertEquals(1, userRepository.count());
    }
}
