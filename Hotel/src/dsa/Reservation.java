package dsa;

public class Reservation implements CharSequence {
    private final String referenceNumber;
    private final Guest guest;
    private final Room room;
    private final boolean isFestive;
    private final double totalPayment;
    private final String checkInDate;

    public Reservation(String ref, Guest guest, Room room, int nights, boolean isFestive, String checkIn) {
        this.referenceNumber = ref;
        this.guest = guest;
        this.room = room;
        this.isFestive = isFestive;
        this.checkInDate = checkIn;
        this.totalPayment = room.calculatePrice(nights, isFestive);
        room.occupy();
    }

    public void cancel() {
        room.vacate();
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

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public Room getRoom() {
        return room;
    }

    public Guest getGuest() {
        return guest;
    }

    public double getTotalPayment() {
        return totalPayment;
    }

    @Override
    public int length() {
        return 0;
    }

    @Override
    public char charAt(int index) {
        return 0;
    }

    @Override
    public CharSequence subSequence(int start, int end) {
        return null;
    }
}
