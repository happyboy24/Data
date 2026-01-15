package dsa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestReservation {

    private Hotel hotel;
    private Guest guest;
    private Room room;

    @BeforeEach
    void setUp() {
        hotel = new Hotel();
        guest = new Guest();
        room = (Room) hotel.getRooms();
    }

    @Test
    void reservationIsCreatedSuccessfully() {
        guest.setName("Ada Lovelace");
        guest.setPhoneNumber("08123456789");
        guest.setEmail("ada@example.com");

        Reservation reservation = new Reservation("RES9999", guest, room, 3, false, "10th January");

        assertNotNull(reservation);
        assertEquals("RES9999", reservation.getReferenceNumber());
        assertEquals(guest, reservation.getGuest());
        assertEquals(room, reservation.getRoom());
    }

    @Test
    void bookingARoomMarksItAsOccupied() {
        assertTrue(room.isAvailable());

        new Reservation("RES1000", guest, room, 1, false, "Today");

        assertFalse(room.isAvailable());
    }

    @Test
    void cancelReservationMakesRoomAvailableAgain() {
        Reservation reservation = new Reservation("RES8888", guest, room, 2, true, "25th Dec");

        assertFalse(room.isAvailable());

        reservation.cancel();

        assertTrue(room.isAvailable());
        assertFalse(hotel.hasReservation("RES8888"));
    }

    @Test
    void totalPaymentIsCalculatedCorrectlyWithoutFestive() {
        guest.setName("John");
        guest.setPhoneNumber("08011112222");
        guest.setEmail("john@test.com");

        Reservation res = new Reservation("RES7777", guest, room, 4, false, "5th Feb");


        assertEquals(40000.0, res.getTotalPayment());
    }

    @Test
    void totalPaymentAdds20PercentDuringFestivePeriod() {
        Room suite = hotel.rooms.get(4);
        guest.setName("Chioma");
        guest.setPhoneNumber("07088889999");
        guest.setEmail("chioma@xmas.com");
        Reservation festiveBooking = new Reservation("RES5555", guest, suite, 2, true, "24th Dec");
        assertEquals(60000.0, festiveBooking.getTotalPayment());
    }

    @Test
    void confirmationMessageContainsAllRequiredDetails() {
        guest.setName("Nelson Ebenezer");
        guest.setPhoneNumber("08123456789");
        guest.setEmail("nelson@example.com");

        Reservation res = new Reservation("RES1234", guest, room, 3, false, "15th March");

        String confirmation = res.getConfirmation();

        assertTrue(confirmation.contains("Nelson Ebenezer"));
        assertTrue(confirmation.contains("08123456789"));
        assertTrue(confirmation.contains("Room 101"));
        assertTrue(confirmation.contains("Single"));
        assertTrue(confirmation.contains("₦30,000"));
        assertTrue(confirmation.contains("RES1234"));
        assertTrue(confirmation.contains("15th March"));
    }
}
