import java.util.LinkedList;
import java.util.Queue;

public class usecase6{

    public static void main(String[] args) {

        Queue<Reservation> queue = new LinkedList<>();
        RoomAllocationService service = new RoomAllocationService();

        queue.add(new Reservation("Alice","Single Room"));
        queue.add(new Reservation("Bob","Double Room"));

        while(!queue.isEmpty()){

            Reservation r = queue.poll();
            service.bookRoom(r.room,r.guest);
        }

        service.showBookings();
    }
}