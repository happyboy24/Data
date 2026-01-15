package dsa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestHotel {
    Hotel hotel;
    @BeforeEach
    public void setUp() {
        hotel = new Hotel();
    }
    @Test
    public void testThatHotelHasNoRoom() {
        assertEquals(0, hotel.getRoomCount());
    }

    @Test
    public void testThatHotelCanAddRoom() {
        hotel.addRoom(new Room(101, "Single", 1000));
        assertEquals(1, hotel.getRoomCount());
    }
}

