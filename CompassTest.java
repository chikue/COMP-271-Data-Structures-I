public class CompassTest {
    public static void main(String[] args) {
        Compass direction = Compass.NORTH;

        // Test turning right
        direction = direction.turnRight(); // Should be NORTHEAST
        System.out.println("Expected NORTHEAST: " + direction);

        direction = direction.turnRight(); // EAST
        System.out.println("Expected EAST: " + direction);

        direction = direction.turnRight(); // SOUTHEAST
        System.out.println("Expected SOUTHEAST: " + direction);

        direction = direction.turnRight(); // SOUTH
        System.out.println("Expected SOUTH: " + direction);

        direction = direction.turnRight(); // SOUTHWEST
        System.out.println("Expected SOUTHWEST: " + direction);

        direction = direction.turnRight(); // WEST
        System.out.println("Expected WEST: " + direction);

        direction = direction.turnRight(); // NORTHWEST
        System.out.println("Expected NORTHWEST: " + direction);

        direction = direction.turnRight(); // Wraps around to NORTH
        System.out.println("Expected NORTH after wrap: " + direction);

        // Test reset to NORTH
        direction = direction.reset(); // Should be NORTH
        System.out.println("Expected NORTH after reset: " + direction);

        // Test wraparound behavior (from SOUTHWEST to NORTH)
        direction = Compass.SOUTHWEST;
        System.out.println("Starting at SOUTHWEST: " + direction);
        direction = direction.turnRight(); // Should wrap to NORTH
        System.out.println("Expected NORTH after turning right from SOUTHWEST: " + direction);
    }
}
