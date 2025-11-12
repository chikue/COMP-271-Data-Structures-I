public class StockV2Tester {
    public static void main(String[] args) {
        // create each stock
        StockV2 stock1 = new StockV2(Symbol.GOOG);
        StockV2 stock2 = new StockV2(Symbol.QQQ, 10);

        StockV2 stock3 = new StockV2("Apple Inc");
        StockV2 stock4 = new StockV2("AT&*T");

        StockV2 stock5 = new StockV2(Symbol.AMZN);

        // assign shares and prices to the stocks
        // 2 purchases
        stock1.purchase(10, 5.25);
        stock1.purchase(5, 10.50);

        // no purchases
        // also AT&*T doesn't have a purchase
        stock3.purchase(0, 0.00);

        // single purchase
        stock5.purchase(1, 3.27);

        // purchase with tax rate implemented
        stock2.purchase(100, 5.00);

        // print out the stocks
        System.out.println("After tax\n");
        System.out.println(stock1);
        System.out.println(stock2);
        System.out.println(stock3);
        System.out.println(stock4);
        System.out.println(stock5);

    }
}
