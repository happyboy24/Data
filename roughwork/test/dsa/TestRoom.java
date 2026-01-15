package dsa;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestRoom {
    @Test
    void roomIsAvailableByDefault() {
        Room room = new Room(101, "Single", 10000);
        assertTrue(room.isAvailable());
    }

    @Test
    void festivePriceAdds20Percent() {
        Room room = new Room(301, "Suite", 25000);
        double price = room.calculatePrice(2, true);
        assertEquals(60000.0, price); // 25k * 2 * 1.2
    }

    @Test
    void occupyMakesRoomUnavailable() {
        Room room = new Room(101, "Single", 10000);
        room.occupy();
        assertFalse(room.isAvailable());
        room.vacate();
        assertTrue(room.isAvailable());
    }
}