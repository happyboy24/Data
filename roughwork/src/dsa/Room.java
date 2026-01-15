package dsa;

public class Room extends Hotel{
    private final int roomNumber;
    private final String roomType;
    private double pricePerNight;
    private boolean isOccupied;

    public Room(int roomNumber, String roomType, int amount) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.isOccupied = false;
        setPriceBasedOnType(roomType);
    }

    private void setPriceBasedOnType(String type) {
        switch (type.toLowerCase()) {
            case "single" -> this.pricePerNight = 15000;
            case "double" -> this.pricePerNight = 25000;
            case "suite" -> this.pricePerNight = 50000;
            default -> this.pricePerNight = 20000;
        }
    }

    public int getNumber() {
        return roomNumber;
    }

    public String getType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void occupy() {
        this.isOccupied = true;
    }

    public void vacate() {
        this.isOccupied = false;
    }

    public double calculatePrice(int nights, boolean isFestive) {
        double basePrice = pricePerNight * nights;
        return isFestive ? basePrice * 1.20 : basePrice;
    }
}
