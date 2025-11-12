import java.util.Comparator;


public enum Compass implements Comparable<Compass> {
    // enum values for direction
    // i made the values go in a certain order on purpose
    NORTH(0), NORTHEAST(45), EAST(90), SOUTHEAST(135), SOUTH(180), SOUTHWEST(225), WEST(270), NORTHWEST(315);

    private final int degrees;
    // make it so that each enum has a degree associated with it eg NORTH: 0

    /**
     * Constructor: will be used to make a direction list and add different directions
     * Based on the direction if it matches one of the enums then it can also return a direction like NORTH
     *
     * @param deg
     */
    Compass(int deg) {
        this.degrees = deg;
    }
//
//    Compass() {
//        this.degrees = 0;
//    }


    public int getDegrees() {
        return this.degrees;
    }

//    // adds a degrees input by user
//    public void addDegrees(int deg) {
//        if (deg % 45 == 0) {
//            this.degrees += deg;
//        }
//        throw new IllegalArgumentException("Add a number divisible by 45!");
//    }
//
//    // sets degrees input by user
//    public void setDegrees(int deg) {
//        if (deg % 45 == 0) {
//            this.degrees = deg;
//        }
//        throw new IllegalArgumentException("Make sure number is divisible by 45!");
//    }

    // this is a mutator method for the Enum
    public static Compass enumTurnRight(Compass currDir) {
        // find the curr index w ordinal()
        int currentIndex = currDir.ordinal();

        // calculate the next index
        // this modulus makes sure to wrap around the enums
        int nextIndex = (currentIndex + 1) % Compass.values().length;

        return Compass.values()[nextIndex];
    }

    // accessor returns the current enum
    public String getName() {
        return this.name();
    }

    // this is a mutator method
    public Compass turnRight() {
        // find the curr index w ordinal()
        int currentIndex = this.ordinal();

        // calculate the next index
        // this modulus makes sure to wrap around the enums
        int nextIndex = (currentIndex + 1) % Compass.values().length;

        return Compass.values()[nextIndex];
    }

    // mutator method to reset to NORTH
    public Compass reset() {
        return Compass.NORTH;
    }

    public String toString() {
        return "degrees: " + this.degrees + " || " + "Direction: " + getName();
    }

    //public interface Comparable<Compass> {
    public int compareToo(Compass other) {//Compass deg = (Compass) other;
        if (this.degrees > other.degrees) {
            return 1;
        } else if (this.degrees < other.degrees) {
            return -1;
        } else return 0;
    }

    // tests to compare each variable to each other and to other values
//    public static void main(String[] args) {
//        Compass one = Compass.NORTH;
//        Compass two = Compass.SOUTH;
//        Compass three = Compass.SOUTHWEST;
//        Compass four = Compass.NORTHEAST;
//
//        System.out.println("Checking if direction one equals direction two: " + (one == two));
//        System.out.println("Checking if direction one equals direction NORTH: " + (one == Compass.NORTH));
//        System.out.println("Checking if direction three equals direction four: " + (three == four));
//        System.out.println("Checking if direction three doesn't equal 0: " + (three != null));
//        System.out.println("Checking if direction two equals direction East: " + (two == Compass.EAST));
//        System.out.println("Checking if direction four equals direction West: " + (four == Compass.WEST));
//        System.out.println("Checking if direction two equals direction Northwest: " + (two != Compass.NORTHWEST));
//        System.out.println("Checking if direction three equals direction Southeast: " + (three == Compass.SOUTHEAST));


//    }

}