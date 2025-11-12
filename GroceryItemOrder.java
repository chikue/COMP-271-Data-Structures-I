public class GroceryItemOrder {
    private String name;
    private int quantity;
    private double pricePerUnit;

    /**
     * Constructor for an item
     *
     * @param name         name of food
     * @param quantity     desired quantity of food
     * @param pricePerUnit price per unit of the item.
     */
    public GroceryItemOrder(String name, int quantity, double pricePerUnit) {
        this.name = name;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
    }

    // accessor: retrieves info on cost of item
    // the cost of an item is the amount bought vs the cost of 1 item
    public double getCost() {
        return quantity * pricePerUnit;
    }

    // mutator: sets the quantity of this grocery item.
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // prints out the name quantity and price of each item
    public String toString() {
        return name + ": " + quantity + " @ $" + pricePerUnit + " each";
    }
}

