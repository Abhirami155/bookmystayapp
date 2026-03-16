public class usecase9{

    public static void main(String[] args) {

        try{

            int guests = Integer.parseInt("abc");

        }
        catch(Exception e){

            System.out.println("Invalid input detected");
        }
    }
}
