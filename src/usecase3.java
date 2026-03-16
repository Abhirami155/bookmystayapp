public class usecase3{

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        inventory.addRoom(new SingleRoom());
        inventory.addRoom(new DoubleRoom());
        inventory.addRoom(new SuiteRoom());

        inventory.displayRooms();
    }
}