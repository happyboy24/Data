package dsa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestGuest {
    private Guest guest;

    @BeforeEach
    void setUp() {
        guest = new Guest();
    }

    @Test
    void guestNameIsNullByDefault() {
        assertNull(guest.getName());
    }

    @Test
    void guestCanSetValidName() {
        guest.setName("Nelson Ebenezer");
        assertEquals("Nelson Ebenezer", guest.getName());
    }

    @Test
    void setNameRejectsNumbers() {
        assertThrows(IllegalArgumentException.class, () -> guest.setName("Nelson123"));
    }

    @Test
    void setNameAllowsSpaces() {
        guest.setName("Ada Lovelace");
        assertEquals("Ada Lovelace", guest.getName());
    }

    @Test
    void phoneNumberIsNullByDefault() {
        assertNull(guest.getPhoneNumber());
    }

    @Test
    void phoneMustBe11Digits() {
        assertThrows(IllegalArgumentException.class, () -> guest.setPhoneNumber("08123"));
        guest.setPhoneNumber("08123456789");
        assertEquals("08123456789", guest.getPhoneNumber());
    }

    @Test
    void phoneRejectsLetters() {
        assertThrows(IllegalArgumentException.class, () -> guest.setPhoneNumber("080abc12345"));
    }

    @Test
    void emailMustBeValidFormat() {
        assertThrows(IllegalArgumentException.class, () -> guest.setEmail("bademail"));
        guest.setEmail("nelson@example.com");
        assertEquals("nelson@example.com", guest.getEmail());
    }
}