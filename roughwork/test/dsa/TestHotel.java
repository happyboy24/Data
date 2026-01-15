package dsa;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class TestHotel {

    private Hotel hotel;
    private Guest guest;

    @BeforeEach
    void setUp() {
        hotel = new Hotel();
        guest = new Guest();
    }

    @Test
    void hotelHasFiveRoomsByDefault() {
        assertEquals(5, hotel.rooms.size());
    }

    @Test
    void allRoomsAreAvailableAtStart() {
        int availableRooms = 0;
        for (Object room : hotel.rooms) {

            if (room.isAvailable()) {
                availableRooms++;
            }
        }
        assertEquals(5, availableRooms);
    }

    @Test
    void canFindAvailableSingleRoom() {
        ArrayList<Object> room = hotel.findAvailableRoom("Single");
        assertNotNull(room);
        assertEquals("Single", room.getType());
        assertTrue(room.isAvailable());
    }

    @Test
    void cannotFindRoomWhenTypeDoesNotExist() {
        ArrayList<Object> room = hotel.findAvailableRoom("Presidential");
        assertNull(room);
    }

    @Test
    void bookingSuccessfulWhenRoomIsAvailable() {
        guest.setName("Nelson Ebenezer");
        guest.setPhoneNumber("08123456789");
        guest.setEmail("nelson@example.com");

        Reservation res = new Reservation("RES1000", guest, hotel.rooms.get(0), 3, false, "10th January");

        assertNotNull(res);
        assertEquals("RES1000", res.getReferenceNumber());
        assertFalse(hotel.rooms.get(0).isAvailable());
        assertEquals(1, hotel.reservations.size());
    }

    @Test
    void bookingFailsWhenNoRoomAvailable() {

        Guest temp1 = new Guest(); temp1.setName("A"); temp1.setPhoneNumber("08011111111"); temp1.setEmail("a@x.com");
        Guest temp2 = new Guest(); temp2.setName("B"); temp2.setPhoneNumber("08022222222"); temp2.setEmail("b@x.com");

        ArrayList<Object> single1 = hotel.findAvailableRoom("Single");
        ArrayList<Object> single2 = hotel.findAvailableRoom("Single");

        new Reservation("RES1", temp1, single1, 1, false, "Today");
        new Reservation("RES2", temp2, single2, 1, false, "Today");


        ArrayList<Object> shouldBeNull = hotel.findAvailableRoom("Single");
        assertNull(shouldBeNull);
    }

    @Test
    void cancelReservationFreesTheRoomAndRemovesFromList() {
        guest.setName("Chioma");
        guest.setPhoneNumber("07088888888");
        guest.setEmail("chioma@xmas.com");

        ArrayList<Object> suite = hotel.findAvailableRoom("Suite");
        Reservation res = new Reservation("RES9999", guest, suite, 2, true, "24th December");

        assertFalse(suite.isAvailable());
        assertEquals(1, hotel.reservations.size());

        res.cancel();

        assertTrue(suite.isAvailable());
        assertEquals(0, hotel.reservations.size());
    }

    @Test
    void getAvailableRoomsListShowsOnlyFreeRooms() {
        ArrayList<Object> list = hotel.getAvailableRoomsList();
        assertTrue(list.contains("101"));
        assertTrue(list.contains("301"));

        Guest g = new Guest(); g.setName("Test"); g.setPhoneNumber("08100000000"); g.setEmail("t@x.com");
        new Reservation("RES777", g, hotel.rooms.get(0), 1, false, "Today");

        ArrayList<Object> updatedList = hotel.getAvailableRoomsList();
        assertFalse(updatedList.contains("101"));
        assertTrue(updatedList.contains("102"));
    }

    @Test
    void maintenanceRoomIsNotAvailableForBooking() {
        Room room201 = hotel.rooms.get(2);
        room201.setMaintenance(true);

        ArrayList<Object> found = hotel.findAvailableRoom("Double");

        assertNotNull(found);
        assertEquals(202, found.getNumber());

        hotel.rooms.get(3).setMaintenance(true);

        ArrayList<Object> none = hotel.findAvailableRoom("Double");
        assertNull(none);
    }

    @Test
    void festiveSurchargeIsAppliedCorrectlyInReservation() {
        guest.setName("Ada");
        guest.setPhoneNumber("09055555555");
        guest.setEmail("ada@festive.com");

        ArrayList<Object> suite = hotel.findAvailableRoom("Suite");
        Reservation festiveBooking = new Reservation("FEST2025", guest, suite, 3, true, "25th December");

        assertEquals(90000.0, festiveBooking.totalPayment);
    }
}
