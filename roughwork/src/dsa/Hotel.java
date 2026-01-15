package dsa;

import java.util.ArrayList;

public class Hotel {
    protected final ArrayList<Object> rooms = new ArrayList<>();
    protected final ArrayList<Reservation> reservations = new ArrayList<>();
    protected Object phone;

    public Hotel() {
        rooms.add(new Room(101, "Single", 10000));
        rooms.add(new Room(102, "Single", 10000));
        rooms.add(new Room(201, "Double", 15000));
        rooms.add(new Room(202, "Double", 15000));
        rooms.add(new Room(301, "Suite", 25000));
    }

    protected ArrayList<Object> findAvailableRoom(String type) {
        return rooms;
    }

    protected ArrayList<Object> getAvailableRoomsList() {
        return rooms;
    }
}
