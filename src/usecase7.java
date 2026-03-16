public class usecase7{

    public static void main(String[] args) {

        AddOnService wifi = new AddOnService("WiFi",200);
        AddOnService breakfast = new AddOnService("Breakfast",300);

        wifi.display();
        breakfast.display();
    }
}