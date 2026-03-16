public class usecase4{

    public static void main(String[] args) {

        RoomAllocationService service = new RoomAllocationService();

        service.bookRoom("Single Room","Alice");
        service.bookRoom("Single Room","Bob");

        service.showBookings();
    }
}