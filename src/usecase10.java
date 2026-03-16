public class usecase10{

    public static void main(String[] args) {

        CancellationService service = new CancellationService();

        service.addBooking("Single Room", "Alice");
        service.addBooking("Double Room", "Bob");

        service.showBookings();

        service.cancelBooking("Single Room");

        service.showBookings();
    }
}