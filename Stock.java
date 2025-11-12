// A Stock object represents purchases of shares of a stock.

public class Stock {
    // invariants because a stock must always have these values
    private String symbol;        // stock symbol, e.g. "YHOO"
    private int totalShares;      // total shares purchased
    private double totalCost;     // total cost for all shares
    private double taxRate;
    private double finalProfit;

    // Initializes a new Stock with no shares purchased.
    // Precondition: symbol != null
    /*
        this is a constructor
     */

    public static void main(String[] args) {
        Stock Google = new Stock("GOOG", 10);
        System.out.println(Google);
    }

    //    public StockV2(String n) {
//        if (theSymbol == null) {
//            throw new NullPointerException();
//        }
//
//        name = theSymbol;
//        totalShares = 0;
//        totalCost = 0.0;
//        taxRate = 0.0;
//        finalProfit = 0.0;
//    }

    /**
     * @param theSymbol this constructor initializes a new stock
     */
    public Stock(String theSymbol) {
        if (theSymbol == null) {
            throw new NullPointerException();
        }

        symbol = theSymbol;
        totalShares = 0;
        totalCost = 0.0;
        taxRate = 0.0;
        finalProfit = 0.0;
    }

    /**
     * @param theSymbol
     * @param taxRate   this is a secondary constructor that takes in taxRate in addition to the Stock symbol
     *                  user can input tax rate
     */
    public Stock(String theSymbol, int taxRate) {
        if (theSymbol == null) {
            throw new NullPointerException();
        }

        symbol = theSymbol;
        totalShares = 0;
        totalCost = 0.0;
        // method to convert the tax from a whole number percentage to a decimal value
        taxes(taxRate);
        finalProfit = 0.0;
    }

    /**
     * @param currentPrice Returns the total profit or loss earned on this stock,
     *                     based on the given price per share.
     *                     precondition: currentPrice >= 0.0
     *                     accessor because it retrieves final profit
     * @return finalProfit
     */

    /**
     * postcondition
     *
     * @param currentPrice this function calculates and stores the profit val before returning it.
     * @return final profit
     */
    public double getProfit(double currentPrice) {
        if (currentPrice < 0.0) {
            throw new IllegalArgumentException();
        }

        double marketValue = totalShares * currentPrice;
        // the final profit is the current market value - total initial cost - total taxes on initial cost
        finalProfit = marketValue - totalCost - (totalCost * taxRate);
        return finalProfit;
    }

    /**
     * @param taxRate find the total taxes for purchasing a stock
     *                <p>
     *                mutator
     *                post-condition: user inputs integer and this method converts it from percentage to decimal
     */
    public void taxes(int taxRate) {
        this.taxRate = (taxRate * 0.01);
    }

    // Records purchase of the given shares at the given price.
    // precondition: shares >= 0 && pricePerShare >= 0.0

    /**
     * mutator because it changes the state
     * may throw an IllegalArgumentException
     *
     * @param shares
     * @param pricePerShare
     */
    public void purchase(int shares, double pricePerShare) {
        if (shares < 0 || pricePerShare < 0.0) {
            throw new IllegalArgumentException();
        }

        totalShares += shares;
        totalCost += (shares * pricePerShare); // I want to substract taxes from total cost
        finalProfit = totalCost - (totalCost * taxRate);
    }


    // accessor to return total number of shares
    public int getTotalShares() {
        return totalShares;
    }

    // accessor because it retrieves internal info and prints it out
    public String toString() {
        String message = "You've made a profit of " + finalProfit + " from the stock: " + symbol;
        return message;
    }

    /*
    // purpose for this method?
    technically an accessor since it retrieves internal state of 2 different stocks
    */
    // the keyword Object isn't working in the parameter
    // Why is that?
    public boolean equals(Stock other) {
        return this.totalShares == other.totalShares;
    }

    //    public boolean equals(Object other) {
//        return true;
//    }
}