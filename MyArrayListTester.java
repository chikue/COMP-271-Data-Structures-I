public class MyArrayListTester {
    public static void main(String[] args) {
        // new arrayList
        MyArrayList list = new MyArrayList(5);

        /**
         * First Test: add method
         * add elements to the ArrayList
         * examples: "apples","eggs", "milk", "bread"
         */
        list.add("apples");
        list.add("bananas");
        list.add("grapes");
        list.add("oranges");
        list.add("kiwi");
        // continue adding elements
        //Print out list
        System.out.println("add method test " + list);

        /**
         * Second Test set method
         * change a string at a specific index
         */
        // write your test here
        list.set("pineapples", 0);
        list.set("mangoes", 3);
        //Print out list
        System.out.println("set method test " + list);

        /**
         * Third Test get method
         * get a string at specfic index
         */
        // write your test here
        String test_get = list.get(3);
        //Print out list
        System.out.println("get method test " + test_get);

        /**
         * Third Test size method
         * get size of arrayList
         */
        // write your test here
        System.out.println("size method test " + list.size());
    }
}
