// A Stock object represents purchases of shares of a stock.

public class StockV2 {
    // invariants because a stock must always have these values
    private int totalShares;      // total shares purchased
    private double totalCost;     // total cost for all shares
    private double taxRate;
    private double finalProfit;
    private Symbol s;

    /**
     * Initializes a new Stock object with Symbol enum
     * no shares purchased.
     * Precondition: symbol != null
     * this is a constructor
     *
     * @param sym The stock symbol.
     * @throws NullPointerException if sym is null.
     */
    public StockV2(Symbol sym) {
        if (sym == null) {
            throw new NullPointerException("Symbol cannot be null");
        }

        s = sym;
        totalShares = 0;
        totalCost = 0.0;
        // method to convert the tax from a whole number percentage to a decimal value
        taxRate = 0.0;
        finalProfit = 0.0;
    }

    /**
     * //@param theSymbol this constructor initializes a new stock
     * Precondition: symbol != null
     */
    // this is a constructor for stocks entered by users
    public StockV2(String n) {
        if (n == null || n.equals(" ") || !Symbol.isValidName(n)) {
            throw new IllegalArgumentException("Unknown stock name: " + n);
        }

        totalShares = 0;
        totalCost = 0.0;
        taxRate = 0.0;
        finalProfit = 0.0;
        s = Symbol.getSymbol(n);

//        for (Symbol sym : Symbol.values()) {
//            if (sym.getStockName().equals(n)) {
//                s = sym;
//                new StockV2(sym.toString());
//                return;
//            }
//            throw new IllegalArgumentException("Unknown stock name: " + n);
//        }
    }

    /**
     * Precondition: symbol != null
     *
     * @param sym
     * @param taxRate this is a secondary constructor that takes in taxRate in addition to the Stock symbol
     *                user can input tax rate
     */
    public StockV2(Symbol sym, int taxRate) {
        if (sym == null) {
            throw new NullPointerException();
        }
        s = sym;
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

    public double getFinalProfit() {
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
        if (s == null) {
            return "Unknown stock";
        } else {
            return "You've made a profit of " + finalProfit + " from the stock: " + s.toString() + " Shares - " + totalShares + " Total Cost - " + totalCost;
        }
    }

    /*
    // purpose for this method?
    technically an accessor since it retrieves internal state of 2 different stocks
    */
    // the keyword Object isn't working in the parameter
    // Why is that?
    public boolean equals(StockV2 other) {
        return this.totalShares == other.getTotalShares();
    }

    //    public boolean equals(Object other) {
//        return true;
//    }

    // if asked to use comparable interface must override
    public int compareTo(StockV2 other) {
        if (this.finalProfit > other.getFinalProfit()) {
            return 1;
        } else if (this.finalProfit == other.getFinalProfit()) {
            return 0;
        } else {
            return -1;
        }
    }


    public int hashCode() {
        return Math.abs(101 * s.ordinal() + s.toString().hashCode());
    }
}