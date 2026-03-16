import java.util.LinkedList;
import java.util.Queue;

public class usecase5{

    public static void main(String[] args) {

        Queue<Reservation> queue = new LinkedList<>();

        queue.add(new Reservation("Alice","Single"));
        queue.add(new Reservation("Bob","Double"));

        while(!queue.isEmpty()){

            Reservation r = queue.poll();
            System.out.println(r.guest + " requested " + r.room);
        }
    }
}
