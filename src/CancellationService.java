import java.util.HashMap;

class CancellationService{

    HashMap<String, String> bookings = new HashMap<>();

    public void addBooking(String room, String guest) {
        bookings.put(room, guest);
    }

    public void cancelBooking(String room) {

        if (bookings.containsKey(room)) {
            bookings.remove(room);
            System.out.println("Booking cancelled for room: " + room);
        } else {
            System.out.println("No booking found for room: " + room);
        }
    }

    public void showBookings() {
        System.out.println("Current Bookings: " + bookings);
    }
}