public enum Symbol {
    GOOG("Google class C"),
    AAPL("Apple Inc"),
    T("AT&*T"),
    AMZN("Amazon Inc"),
    QQQ("Invesco QQQ Trust");

    private String stockName;
    //private Symbol s;

    /**
     * Creates a Symbol enum with a given stock name.
     *
     * @param n The name of the stock.
     * @throws NullPointerException if n is null.
     */
    private Symbol(String n) {
        if (n.equals(null)) {
            throw new NullPointerException("Cannot create symbol with null name");
        }
        stockName = n;
    }

    /**
     * gets the stock name related to the symbol.
     *
     * @return The stock name.
     */
    public String getStockName() {
        return stockName;
    }

    /**
     * prints out the stock name
     *
     * @return
     */
    public String toString() {
        return super.toString() + " (" + stockName + ")";
    }

    /**
     * Checks if a name corresponds to the Symbol enum.
     * eg Amazon Inc -> AMZN
     *
     * @param n The name to check.
     * @return True if the name exists in the enum, otherwise false.
     */
    public static boolean isValidName(String n) {
        for (Symbol sym : Symbol.values()) {
            if (sym.stockName.equals(n)) {
                return true;
            }
        }
        return false;
    }

    /**
     * gets the symbol related to the name.
     *
     * @param n
     * @return the Symbol.
     * @throws IllegalArgumentException if the stock name is invalid.
     */
    public static Symbol getSymbol(String n) {
        for (Symbol sym : Symbol.values()) {
            //System.out.println(sym.getStockName());
            if (sym.getStockName().equals(n)) {
                return sym;
            }
        }
        throw new IllegalArgumentException("Invalid stock name: " + n);
    }
}