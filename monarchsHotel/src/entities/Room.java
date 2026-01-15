package entities;

public class Room {
    private int roomNumber;
    private String roomType;
    private double basicPrice;
    private RoomStatus roomStatus;

    public Room(int roomNumber, String roomType, double basicPrice) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.basicPrice = basicPrice;
        this.roomStatus = RoomStatus.AVAILABLE;
    }

    public boolean isAvailable(){
        return this.roomStatus == RoomStatus.AVAILABLE;
    }

    public double calculatePrice(int numberOfNights, boolean isFestive){
        double festiveSurcharge = isFestive ? 1.2 : 1.0;
//        if(isFestive){
//            festiveSurcharge = 1.2;
//        } else {
//            festiveSurcharge = 1.0;
//        }
        return basicPrice * numberOfNights * festiveSurcharge;

    }

    public void changeRoomStatus(RoomStatus newRoomStatus){
        this.roomStatus = newRoomStatus;
    }

    @Override
    public String toString() {
        return "entities.Room{" + "roomNumber=" + roomNumber + ", roomType=" + roomType + '}' + roomStatus.getDescription() + '}';
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getBasicPrice() {
        return basicPrice;
    }

    public RoomStatus getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(RoomStatus roomStatus) {
        this.roomStatus = roomStatus;
    }

    public void setBasicPrice(double basicPrice) {
        this.basicPrice = basicPrice;
    }

}
