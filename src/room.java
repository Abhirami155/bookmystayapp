abstract class Room {

    private String roomType;
    private int beds;
    private double price;

    public Room(String roomType,int beds,double price){
        this.roomType = roomType;
        this.beds = beds;
        this.price = price;
    }

    public String getRoomType(){
        return roomType;
    }

    public void displayRoom(){
        System.out.println(roomType + " | Beds: " + beds + " | Price: " + price);
    }
}