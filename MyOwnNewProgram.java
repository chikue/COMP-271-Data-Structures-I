public class MyOwnNewProgram // copy this program to a new <name>.java file - right-click src
// use Refactor => Copy Class to do this; type in the new class name, then click OK
{
    public static void main(String[] args) {
        // print two messages on the console using sop and Console.println
        System.out.println("Hello from MyProgram!");
        Console.println("Hello from MyProgram using Console!");
        System.out.println("I am sure glad to see my students today!");

        // now prompt the user for their name, read it into a Java String, and say hello to them
        Console.print("Please enter your name: ");
        String name = Console.nextLine();
        //Console.println("Hello, " + name + "!");

        System.out.println("What will print if I say - add " + 3 + 2);
        System.out.println(3 + 2 * 4 / 6);
        //Java is dumb - it always worries about "TYPE"

        System.out.println("Hello Java");
        System.out.println("Hello Java number 2");
        System.out.println("Hello Java number " + 3);
        System.out.println("Hello Java number " + 3 + 1);
        System.out.println("Hello Java number " + (3 + 1));
    }
}