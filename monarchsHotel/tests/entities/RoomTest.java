package entities;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {
    private Room room;

    @BeforeEach
    void setUp() {
        room = new Room(101, "Single", 10000);
    }

    @Test
    @DisplayName("Test to see the operation of the toString method")
    public void uselessTest(){
        System.out.println(room);
    }

    @Test
    @DisplayName("Test that room is created")
    public void createRoom(){
        assertNotNull(room);
        assertEquals(101, room.getRoomNumber());
        assertEquals(10000, room.getBasicPrice());
        assertEquals("Single", room.getRoomType());
        assertEquals(RoomStatus.AVAILABLE, room.getRoomStatus());
    }

    @Test
    @DisplayName("Test that room is available initially")
    public void testThatRoomIsInitiallyAvailable(){
        assertNotNull(room);
        assertTrue(room.isAvailable());
    }

    @Test
    @DisplayName("Calculate Price of room when it's not festive period")
    public void calculatePriceOfRoomWhenItIsNotFestivePeriod(){
        int numberOfNights = 5;
        boolean isFestive = false;
        double actualPrice = 50000;
        double expectedPrice = room.calculatePrice(numberOfNights, isFestive);
        assertEquals(actualPrice, expectedPrice);
    }

    @Test
    @DisplayName("Calculate Price of room when it's festive period")
    public void calculatePriceOfRoomWhenItIsFestivePeriod(){
        int numberOfNights = 5;
        boolean isFestive = true;
        double actualPrice = 60000;
        double expectedPrice = room.calculatePrice(numberOfNights, isFestive);
        assertEquals(actualPrice, expectedPrice);
    }

    @Test
    @DisplayName("Room Status Can be changed")
    public void roomStatusTest(){
        assertEquals(RoomStatus.AVAILABLE, room.getRoomStatus());
        room.changeRoomStatus(RoomStatus.OCCUPIED);
        assertEquals(RoomStatus.OCCUPIED, room.getRoomStatus());
    }


}