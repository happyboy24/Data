package dsa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestGuest {

    Guest guest;
    @BeforeEach
    void setUp() {
        guest = new Guest();
    }
    @Test
    public void testCustomerHasNoNameByDefault() {
        assertNull(guest.getName());
    }

    @Test
    public void testCustomerCanGetAName(){
        guest.setName("jjk");
        assertNotNull(guest.getName());
    }


    @Test
    public void testSetNameOnlyTakesInAlphabets() {
        assertThrows(IllegalArgumentException.class, () -> guest.setName("jjk3"));
    }

    @Test
    public void testSetNameAlsoTakesInSpace(){
        guest.setName("jjk nnm");
        assertEquals("jjk nnm", guest.getName());
    }

    @Test
    public void customersPhoneNumberIsNullByDefault(){
        assertNull(guest.getPhoneNumber());
    }

    @Test
    public void testSetPhoneNumberOnlyTakesInOnlyDigits() {
        assertThrows(IllegalArgumentException.class, () -> guest.setPhoneNumber("j8w7"));
    }


    @Test
    public void testSetPhoneNumberOnlyCollectsInputWithElevenDigits() {
        assertThrows(IllegalArgumentException.class, () -> guest.setPhoneNumber("0342"));
    }

    @Test
    public void testSetPhoneNumberCanSetOnlyValidPhoneNumber() {
        assertThrows(IllegalArgumentException.class, ()  -> guest.setPhoneNumber("j8w7"));
        assertThrows(IllegalArgumentException.class, ()  -> guest.setPhoneNumber("0989"));
        assertThrows(IllegalArgumentException.class, ()  -> guest.setPhoneNumber("34563642343624643242662"));
        guest.setPhoneNumber("08138483954");
        assertEquals("08138483954", guest.getPhoneNumber());
    }

    @Test
    public void testGuestEmailIsNullByDefault(){
        assertNull(guest.getEmail());
    }

    @Test
    public void testCustomerCanSetEmail(){
        guest.setEmail("ilove@gmail.com");
        assertEquals("ilove@gmail.com", guest.getEmail());
    }


}