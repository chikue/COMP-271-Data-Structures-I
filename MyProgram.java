public class MyProgram // copy this program to a new <name>.java file - right-click src
// use Refactor => Copy Class to do this; type in the new class name, then click OK
{
    public static void main(String[] args) {
        // print two messages on the console using sop and Console.println
        System.out.println("Hello from MyProgram!");
        Console.println("Hello from MyProgram using Console!");

        // now prompt the user for their name, read it into a Java String, and say hello to them
        Console.print("Please enter your name: ");
        String name = Console.nextLine();
        Console.println("Hello, " + name + "!");
    }
}
