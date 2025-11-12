public class ClassRoom {
    //state attributes for any classroom at Loyola
    private int roomNumber;
    private String building;
    private int roomCapacity;
    private boolean hasElectricInTable;
    private boolean hasWindows;
    private double sizeWhiteBoards; //whiteboard square meters
    private boolean isLightOn;
    private int currentOccupants;
    private double roomTemperature;


    //Constructor - no return type or void
    //default constructor - no parameters
    public ClassRoom() {
        roomNumber = 0;
        building = "No Name";
        roomCapacity = -1;
    }

    public ClassRoom(int rNumber, String build, int capacity) {
        roomNumber = rNumber;
        building = build;
        roomCapacity = capacity;
    }

    //Mutators - they change the internals or state of the object
    //
    public void addPerson() {
        currentOccupants++;
    }

    public int addPerson(String name) {
        addPerson();
        return currentOccupants;
    }

    //Accessors - they use information in the object but don't change it
    public boolean isLightOn() {
        return isLightOn;
    }

    public String toString() {
        return "Classroom " + building + " " + roomNumber + " has capacity of " + roomCapacity + " and currently " +
                currentOccupants + " are present.";
    }
}
