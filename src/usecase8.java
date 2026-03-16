import java.util.Stack;

public class usecase8{

    public static void main(String[] args) {

        Stack<String> history = new Stack<>();

        history.push("Alice booked Single");
        history.push("Bob booked Double");

        while(!history.isEmpty()){
            System.out.println(history.pop());
        }
    }
}