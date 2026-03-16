class ConcurrentBookingSimulation extends Thread {

    String guest;

    public ConcurrentBookingSimulation(String guest) {
        this.guest = guest;
    }

    public void run() {
        System.out.println(guest + " is attempting to book a room.");
    }
}