public class GroceryTester {
    //Tests the GroceryList and GroceryItemOrder classes using 5 foods.
    public static void main(String[] args) {
        // Make a grocery list
        GroceryList list = new GroceryList();
        // uses the add method from the GroceryList class to add an item from the GroceryItemOrder
        list.add(new GroceryItemOrder("Apples", 5, 0.99));
        list.add(new GroceryItemOrder("Bananas", 3, 0.59));
        list.add(new GroceryItemOrder("Milk", 2, 2.50));
        list.add(new GroceryItemOrder("Bread", 1, 3.00));
        list.add(new GroceryItemOrder("Eggs", 12, 0.25));

        // Print list and total
        System.out.println(list);
        System.out.println("Total cost: $" + list.getTotalCost());

    }
}

