package dsa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    public User user;

    @BeforeEach
    void setUp() {
        user = new User();
    }

    @Test
    @DisplayName("Should set and get user ID")
    void testSetAndGetId() {
        user.setId("USER001");
        assertEquals("USER001", user.getId());
    }

    @Test
    @DisplayName("Should set and get name")
    void testSetAndGetName() {
        user.setName("John Doe");
        assertEquals("John Doe", user.getName());
    }

    @Test
    @DisplayName("Should set and get email")
    void testSetAndGetEmail() {
        user.setEmail("john@example.com");
        assertEquals("john@example.com", user.getEmail());
    }

    @Test
    @DisplayName("Should set and get password")
    void testSetAndGetPassword() {
        user.setPassword("securePass123");
        assertEquals("securePass123", user.getPassword());
    }

    @Test
    @DisplayName("Should authenticate with correct credentials")
    void testAuthenticateSuccess() {
        user.setId("USER001");
        user.setPassword("password123");
        assertTrue(user.authenticate("USER001", "password123"));
    }

    @Test
    @DisplayName("Should fail authentication with wrong credentials")
    void testAuthenticateFail() {
        user.setId("USER001");
        user.setPassword("password123");
        assertFalse(user.authenticate("USER001", "wrongPassword"));
        assertFalse(user.authenticate("WRONG_ID", "password123"));
    }

    @Test
    @DisplayName("Should reset email")
    void testResetEmail() {
        user.setEmail("old@example.com");
        user.resetEmail("new@example.com");
        assertEquals("new@example.com", user.getEmail());
    }
}
