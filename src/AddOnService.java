class AddOnService {

    String serviceName;
    double price;

    public AddOnService(String serviceName, double price) {
        this.serviceName = serviceName;
        this.price = price;
    }

    public void display() {
        System.out.println(serviceName + " - ₹" + price);
    }
}