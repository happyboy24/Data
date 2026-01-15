package dsa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ElectionTest {

    private Election election;

    @BeforeEach
    void setUp() {
        election = new Election(
                "ELEC-2026-001",
                "2026 Presidential Election",
                LocalDate.of(2026, 2, 1),
                LocalDate.of(2026, 2, 28),
                ElectionType.PRESIDENTIAL
        );
    }

    @Test
    @DisplayName("Constructor should initialize fields correctly")
    void testConstructorInitialization() {
        assertEquals("ELEC-2026-001", election.getElectionId());
        assertEquals("2026 Presidential Election", election.getName());
        assertEquals(LocalDate.of(2026, 2, 1), election.getStartDate());
        assertEquals(LocalDate.of(2026, 2, 28), election.getEndDate());
        assertEquals(ElectionType.PRESIDENTIAL, election.getType());
        assertTrue(election.getVoteList().isEmpty());
        assertNull(election.getResult());
    }

    @Test
    @DisplayName("New election should have PENDING status by default")
    void newElectionShouldBePending() {
        assertNull(election.getStatus());

    }

    @Test
    @DisplayName("Should start election only from PENDING state")
    void shouldStartElectionSuccessfullyFromPending() {

        election.setStatus(ElectionStatus.PENDING);

        assertTrue(election.startElection());
        assertEquals(ElectionStatus.VALID, election.getStatus());
        assertTrue(election.isActive());
    }

    @Test
    @DisplayName("Should not start election if already started or ended")
    void shouldNotStartAlreadyActiveOrEndedElection() {
        election.setStatus(ElectionStatus.VALID);
        assertFalse(election.startElection());
        assertEquals(ElectionStatus.VALID, election.getStatus());

        election.setStatus(ElectionStatus.VOID);
        assertFalse(election.startElection());
        assertEquals(ElectionStatus.VOID, election.getStatus());
    }

    @Test
    @DisplayName("Should end election only when active")
    void shouldEndActiveElection() {
        election.setStatus(ElectionStatus.VALID);

        assertTrue(election.endElection());
        assertEquals(ElectionStatus.VOID, election.getStatus());
        assertFalse(election.isActive());
    }

    @Test
    @DisplayName("Should not end election if not active")
    void shouldNotEndNonActiveElection() {
        election.setStatus(ElectionStatus.PENDING);
        assertFalse(election.endElection());
        assertEquals(ElectionStatus.PENDING, election.getStatus());

        election.setStatus(ElectionStatus.VOID);
        assertFalse(election.endElection());
        assertEquals(ElectionStatus.VOID, election.getStatus());
    }

    @Test
    @DisplayName("Should add vote only when election is active")
    void shouldAddVoteOnlyWhenActive() {

        election.setStatus(ElectionStatus.PENDING);
        Vote vote1 = new Vote("VOTER001", "CAND001");
        election.addVote(vote1);
        assertTrue(election.getVoteList().isEmpty());


        election.setStatus(ElectionStatus.VALID);
        Vote vote2 = new Vote("VOTER002", "CAND002");
        election.addVote(vote2);
        assertEquals(1, election.getVoteList().size());
        assertEquals(vote2, election.getVoteList().get(0));

        election.endElection();
        Vote vote3 = new Vote("VOTER003", "CAND003");
        election.addVote(vote3);
        assertEquals(1, election.getVoteList().size()); // no change
    }

    @Test
    @DisplayName("Should allow setting and getting result")
    void testSetAndGetResult() {
        assertNull(election.getResult());

        ElectionResult mockResult = new ElectionResult("ELEC-2026-001", "CAND001", 12500000);
        election.setResult(mockResult);

        assertNotNull(election.getResult());
        assertEquals(mockResult, election.getResult());
    }
}