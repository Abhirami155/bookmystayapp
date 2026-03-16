public class usecase12{

    public static void main(String[] args) {

        BookingFileStorage storage = new BookingFileStorage();

        storage.saveBooking("Alice booked Single Room");
        storage.saveBooking("Bob booked Double Room");
    }
}
