import java.util.ArrayList;

public class HelloWorld {

    public static void main(String[] args) {
        String greeting = "Hello World";
        System.out.println(greeting + "\n");

        ArrayList<String> myStuff;
        myStuff = new ArrayList<String>();
        myStuff.add(greeting);

        System.out.println(myStuff);
    }
}
