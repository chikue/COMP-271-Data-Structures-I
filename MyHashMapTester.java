public class MyHashMapTester {
    public static void main(String[] args) {
        //TODO 1. add at least three more Stock items and be sure you have at least one collision
        //(with my Symbol file, Symbol.T and Apple Inc cause a collision now)
        //  2. Fully test your get method including getting first item in a bucket, later item in a bucket and unknown key
        // I'm using Stockv2 but you should use your own Stock class.  Be sure you have compareTo and equals implemented fully.
        MyHashMap<StockV2, Integer> table;  //imagine integer is the current value of the holding.
        StockV2 s1 = new StockV2(Symbol.T);
        StockV2 s2 = new StockV2("Google class C");
        StockV2 s3 = new StockV2("Apple Inc");
        StockV2 s4 = new StockV2("Invesco QQQ Trust");
        StockV2 s5 = new StockV2("Amazon Inc");


        table = new MyHashMap<>();
        table.put(s1, 2000);
        table.put(s2, 10000);
        table.put(s3, 3000);
        table.put(s4, 5);
        table.put(s5, 1);

        // Display hashtable once all items added
        System.out.println("Full hashtable contents");
        System.out.println(table);
        // Do your get testing here

        System.out.println("The size is: " + table.size());

        System.out.println("Get the value in the s2 bucket: " + table.get(s2));


    }
}
//NB probably needs to use StockV2UPDATED to get correct hashCode