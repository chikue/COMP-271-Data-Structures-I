import java.util.ArrayList;
import java.util.List;

public class TowersOfHanoiTester {
    public static void main(String[] args) {

        System.out.println("Towers Of Hanoi solution for 7 disks");
        List<TowersOfHanoiOOP.Move> solution;
        TowersOfHanoiOOP game = new TowersOfHanoiOOP(7);
        solution = game.solve(200);
        for (TowersOfHanoiOOP.Move m : solution) {
            System.out.println(m);
        }
        //TODO: Add a minimum of two other test cases, one smaller and one larger number of disks that shown above.
        //      (adjust max number of moves as necessary)
        //TODO: Add a summary print out of the number of moves for each test case and a note about what you observe about Big-Oh

        // Print how many moves it took to solve the 7-disk puzzle
        System.out.println("Total moves for 7 disks: " + solution.size());
        System.out.println();

        // smaller example with 2 disks
        System.out.println("Towers Of Hanoi solution for 2 disks");
        TowersOfHanoiOOP game2 = new TowersOfHanoiOOP(2); // make a new puzzle with 3 disks
        List<TowersOfHanoiOOP.Move> solution2 = game2.solve(200); // solve it and allows up to 20 moves
        for (TowersOfHanoiOOP.Move m : solution2) {
            System.out.println(m); // shows each move
        }
        // shows how many moves it takes to solve a 3-disk puzzle
        System.out.println("Total moves for 2 disks: " + solution2.size());
        System.out.println();

        // bigger example with 8 disks
        System.out.println("Towers Of Hanoi solution for 8 disks");
        TowersOfHanoiOOP game8 = new TowersOfHanoiOOP(8); // make a new puzzle with 8 disks
        List<TowersOfHanoiOOP.Move> solution8 = game8.solve(600); // solve it and allow up to 600 moves
        for (TowersOfHanoiOOP.Move m : solution8) {
            System.out.println(m); // show each move
        }
        // show how many moves it takes for 8-disk puzzle
        System.out.println("Total moves for 8 disks: " + solution8.size());
        System.out.println();

        // explanation of big oh
        System.out.println("every time 1 disk is added, the number of moves almost doubles.");
        System.out.println("The pattern is 2^n-1 moves (n = num of disks)"); // or might be big oh: 2^n I'm unsure
        System.out.println("gets harder to add more disks (bc of exponential growth)");

    }
}