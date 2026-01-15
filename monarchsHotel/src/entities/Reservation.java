package entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reservation {
    private String referenceNumber;
    private Guest guest;
    private Room room;
    private LocalDateTime checkInDate;
    private LocalDateTime checkOutDate;
    private int numberOfNights;
    private Payment payment;
    private boolean isCancelled;
    private static int counter = 1000;


    public Reservation(Guest guest, Room room, LocalDateTime checkInDate, int numberOfNights) {
        this.referenceNumber = generateReferenceNumber();
        this.guest = guest;
        this.room = room;
        this.checkInDate = LocalDateTime.now();
        this.checkOutDate = checkInDate.plusDays(numberOfNights) ;
        this.numberOfNights = numberOfNights;
        this.isCancelled = false;
    }


    public void cancel(){
        if(!isCancelled){
            isCancelled = true;
            room.changeRoomStatus(RoomStatus.AVAILABLE);
            System.out.println("Reservation " + referenceNumber + " has been cancelled");
        } else {
            System.out.println("Reservation " + referenceNumber + " has been cancelled");
        }
    }

    public void generateBookingDetails() {
        String display = """
                
                """;


    }

    @Override
    public String toString(){
        return "Reservation {\nReference Number: " + referenceNumber
                + "} \n Room " + room.getRoomNumber()
                + "\n Check In Date: " + checkInDate
                + "\n Check Out Date: " + checkOutDate
                + (isCancelled ? "\n Cancelled Reservation" : "\n Active Reservation");

    }

    public double calculateTotalCost() {
        return room.calculatePrice(numberOfNights,false);
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDateTime getCheckInDate() {
        return checkInDate;
    }

    public LocalDateTime getCheckOutDate() {
        return checkOutDate;
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public Payment getPayment() {
        return payment;
    }

    public boolean isCancelled() {
        return isCancelled;
    }

    private static String generateReferenceNumber() {
        return "RES " + counter++;
    }
}
