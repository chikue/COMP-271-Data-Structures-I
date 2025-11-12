public class GroceryList {
    //The max is 10 foods.
    private GroceryItemOrder[] items;
    private int size;

    // Constructor to create a new grocery item
    public GroceryList() {
        // the items list has a standard array space of 10. This number doesn't change
        items = new GroceryItemOrder[10];
        size = 0;
    }

    /**
     * mutator: because it's changing the list
     * The add method checks whether the list has enough space to add an item using the if statement.
     * As long as the list has a size that's less than 10, it can add food.
     */
    public void add(GroceryItemOrder item) {
        if (size < 10) {
            items[size] = item;
            size++;
        } else {
            System.out.println("Can't add more items bc list is full.");
        }
    }

    // accessor because it returns the total cost of all items in the list.
    public double getTotalCost() {
        double total = 0;
        // through a loop, the cost of each item can be checked by accessing each ith value of the array
        for (int i = 0; i < size; i++) {
            total += items[i].getCost();
        }
        return total;
    }

}
