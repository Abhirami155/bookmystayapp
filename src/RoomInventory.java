import java.util.ArrayList;

class RoomInventory {

    ArrayList<Room> rooms = new ArrayList<>();

    public void addRoom(Room r){
        rooms.add(r);
    }

    public void displayRooms(){

        for(Room r : rooms){
            r.displayRoom();
        }
    }
}