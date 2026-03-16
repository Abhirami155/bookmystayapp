import java.io.FileWriter;
import java.io.IOException;

class BookingFileStorage {

    public void saveBooking(String data) {

        try {

            FileWriter writer = new FileWriter("bookings.txt", true);
            writer.write(data + "\n");
            writer.close();

            System.out.println("Booking saved.");

        } catch (IOException e) {
            System.out.println("Error saving booking.");
        }
    }
}