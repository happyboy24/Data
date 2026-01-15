package dsa;

import javax.naming.directory.Attribute;
import java.util.ArrayList;
import java.util.List;

public class Hotel {
    public List<Room> rooms;
    public String reservations;

    public Hotel() {
        this.rooms = new ArrayList<>();
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public int getRoomCount() {
        return rooms.size();
    }

    public List<Room> getRooms() {
        return new ArrayList<>(rooms);
    }

    public boolean hasReservation(String res8888) {
    return false;
    }
}
