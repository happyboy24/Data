package entities;

public enum RoomStatus {
    AVAILABLE("Available"),
    OCCUPIED("Occupied"),
    UNDERMAINTENANCE("Under Maintenance"),
    RESERVED("Reserved");

    private String description;

    RoomStatus(String description){
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
