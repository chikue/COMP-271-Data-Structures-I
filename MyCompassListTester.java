import java.util.ArrayList;
import java.util.Collections;

public class MyCompassListTester {
    public static void main(String[] args) {
        /**
         * Findings: I noticed that because Enums are final I couldn't alter certain things like the  compareTo
         * I had trouble navigating how to use compareTo while indexing through the directions arraylist
         * the sorting function was super easy to use
         * I also felt like this project had to make me sit down and think hard because enums operate
         * differently from classes
         */
        ArrayList<Compass> directions = new ArrayList<>();

        directions.add(Compass.SOUTHWEST);
        directions.add(Compass.SOUTH);
        directions.add(Compass.EAST);
        directions.add(Compass.NORTH);

        directions.set(2, Compass.enumTurnRight(directions.get(2)));

        System.out.println("Before Sorting");
        System.out.println(directions + "\n");

        Collections.sort(directions);

        System.out.println("After Sorting");
        System.out.println(directions + "\n");

        //directions.Compass.WEST.compareToo(Compass.EAST);
        int result = directions.get(0).compareToo(directions.get(1)); // compare dirs at index 0 and 1

        System.out.print(result + ("\n"));

        System.out.println(directions.contains(Compass.NORTHEAST));
        System.out.println(Compass.NORTH.compareTo(directions.get(1)));
    }
}
