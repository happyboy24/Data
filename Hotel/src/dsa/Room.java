package dsa;


public class Room extends Hotel {
    private final int number;
    private final String type;
    private final double pricePerNight;
    private boolean isAvailable = true;
    private boolean isMaintenance = false;

    public Room(int number, String type, double pricePerNight) {
        this.number = number;
        this.type = type;
        this.pricePerNight = pricePerNight;
    }

    public double calculatePrice(int nights, boolean isFestive) {
        double total = pricePerNight * nights;
        return isFestive ? total * 1.20 : total;
    }

    public void occupy() { isAvailable = false; }
    public void vacate() { isAvailable = true; }
    public void setMaintenance(boolean status) {
        this.isMaintenance = status;
        if (status) isAvailable = false;
    }

    public boolean isAvailable() { return isAvailable && !isMaintenance; }

    public String getInfo() {
        return String.format("Room %d | Type: %-6s | Price: ₦%,.0f", number, type, pricePerNight);
    }

    public int getNumber() { return number; }
    public String getType() { return type; }
    public double getPricePerNight() { return pricePerNight; }
}