package dsa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdminTest {
    private Admin admin;

    @BeforeEach
    void setUp() {
        admin = new Admin("1", "Default Admin", "admin@test.com", "pass123", 1);
    }

    @Test
    @DisplayName("Should set and get admin level")
    void testSetAndGetAdminLevel() {
        admin.setAdminLevel(5);
        assertEquals(5, admin.getAdminLevel());
    }

    @Test
    @DisplayName("Should add political party")
    void testAddPoliticalParty() {
        PoliticalParty party =  PoliticalParty();
        party.setName("Democratic Party");
        assertDoesNotThrow(() -> admin.addPoliticalParty(party));
    }

    @Test
    @DisplayName("Should start election")
    void testStartElection() {
        ElectionStatus election = ElectionStatus();
        election.setName("2024 Presidential Election");
        assertDoesNotThrow(() -> admin.startElection(election));
    }

    @Test
    @DisplayName("Should end election")
    void testEndElection() {
        ElectionStatus election =  ElectionStatus();
        election.setName("2024 Presidential Election");
        assertDoesNotThrow(() -> admin.endElection(election));
    }

    @Test
    @DisplayName("Admin should inherit User properties")
    void testAdminInheritsUser() {
        admin.setName("Admin User");
        admin.setEmail("admin@election.com");
        assertEquals("Admin User", admin.getName());
        assertEquals("admin@election.com", admin.getEmail());
    }
}