public class usecase11{

    public static void main(String[] args) {

        ConcurrentBookingSimulation t1 =
                new ConcurrentBookingSimulation("Alice");

        ConcurrentBookingSimulation t2 =
                new ConcurrentBookingSimulation("Bob");

        t1.start();
        t2.start();
    }
}