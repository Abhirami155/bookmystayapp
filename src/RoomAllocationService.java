import java.util.HashMap;

class RoomAllocationService {

    HashMap<String,String> bookings = new HashMap<>();

    public void bookRoom(String roomType,String guest){

        if(bookings.containsKey(roomType)){
            System.out.println("Room already booked!");
        }
        else{
            bookings.put(roomType,guest);
            System.out.println("Booking confirmed for "+guest);
        }
    }

    public void showBookings(){
        System.out.println(bookings);
    }
}
