public class usecase2{

    public static void main(String[] args) {

        Room r1 = new SingleRoom();
        Room r2 = new DoubleRoom();
        Room r3 = new SuiteRoom();

        r1.displayRoom();
        r2.displayRoom();
        r3.displayRoom();
    }
}