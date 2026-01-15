package entities;

import java.util.List;

public class Guest extends User {
    private String guestId;
    private Contact contact;
    private Reservation[] reservations;
    private int reservationsCount;
    private static final int MAX_RESERVATIONS = 5;
    private static int counter = 0;

    public Guest(String username, String password, Contact contact) {
        super(username, password);
        this.guestId = generateGuestId();
        this.contact = contact;
        this.reservations = new Reservation[MAX_RESERVATIONS];
        this.reservationsCount = 0;
    }

    public void addReservation(Reservation reservation) {
        if (reservationsCount < MAX_RESERVATIONS) {
            reservations[reservationsCount++] = reservation;
            System.out.println("Reservation added successfully");
        }
        else {
            System.out.println("Reservation already exists or limit reached");
        }
    }

    public void displayReservations() {
        if (reservationsCount == 0) {
            System.out.println("No reservations found");
            return;
        }
        System.out.println("See Your Reservations");
        for (int index = 0; index < reservationsCount; index++) {
            System.out.println("Reservation " + (index + 1) + ":/n" + reservations[index].toString());
        }
    }

    public Reservation findReservation(String referenceNumber) {
        for(Reservation reservation : reservations) {
            if(reservation.getReferenceNumber().equals(referenceNumber)){
                return reservation;
            }
        }
    }



















    public String getGuestId() {
        return guestId;
    }

    public Contact getContact() {
        return contact;
    }

    public int getReservationsCount() {
        return reservationsCount;
    }

    private static String generateGuestId() {
        return "Guest " + counter++;
    }

    @Override
    public String getRole() {
        return "guest";
    }


}
