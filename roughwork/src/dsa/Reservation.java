package dsa;

import java.util.ArrayList;

// Reservation.java
public class Reservation extends Hotel {
    private final String referenceNumber;
    final Guest guest;
    private final ArrayList<Object> room;
    private final int nights;
    private final boolean isFestive;
    final double totalPayment;
    private final String checkInDate;

    public Reservation(String ref, Guest guest, ArrayList<Object> room, int nights, boolean isFestive, String checkIn) {
        this.referenceNumber = ref;
        this.guest = guest;
        this.room = room;
        this.nights = nights;
        this.isFestive = isFestive;
        this.checkInDate = checkIn;
        this.totalPayment = room.calculatePrice(nights, isFestive);
        room.occupy();
        reservations.add(this);
    }

    public void cancel() {
        room.vacate();
        reservations.remove(this);
    }

    public String getConfirmation() {
        return """
            Booking Successful!
            Guest: %s
            Room %d (%s) - ₦%,.0f/night
            Total: ₦%,.0f (Festive: %s)
            Reference: %s
            Check-in: %s
            """.formatted(
                guest.getDetails(), room.getNumber(), room.getType(),
                room.getPricePerNight(), totalPayment,
                isFestive ? "Yes (+20%)" : "No", referenceNumber, checkInDate);
    }

    public String getReferenceNumber() { return referenceNumber; }
    public ArrayList<Object> getRoom() { return room; }
}
