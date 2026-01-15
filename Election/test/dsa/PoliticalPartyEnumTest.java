package dsa;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PoliticalPartyTest {

    @Test
    @DisplayName("Should contain PDP value")
    void testPDPExists() {
        assertNotNull(PoliticalParty.valueOf("PDP"));
    }

    @Test
    @DisplayName("Should contain APC value")
    void testAPCExists() {
        assertNotNull(PoliticalParty.valueOf("APC"));
    }

    @Test
    @DisplayName("Should contain ANPP value")
    void testANPPExists() {
        assertNotNull(PoliticalParty.valueOf("ANPP"));
    }

    @Test
    @DisplayName("Should contain APGA value")
    void testAPGAExists() {
        assertNotNull(PoliticalParty.valueOf("APGA"));
    }

    @Test
    @DisplayName("Should have exactly 4 parties")
    void testPartyCount() {
        assertEquals(4, PoliticalParty.values().length);
    }

    @Test
    @DisplayName("Should throw exception for invalid party")
    void testInvalidParty() {
        assertThrows(IllegalArgumentException.class, () -> {
            PoliticalParty.valueOf("INVALID_PARTY");
        });
    }
}