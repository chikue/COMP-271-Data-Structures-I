public class MyArrayListGenericTester {
    public static void main(String[] args) {
        // new arrayList
        MyArrayListGeneric<String> list = new MyArrayListGeneric<>();

        // Add elements to your Generic Array List
        list.add("apples");
        list.add("banana");
        list.add("cherry");
        list.add("grapes");
        list.add("oranges");
        list.add("kiwi");

        /**
         * First Test indexOf method
         * return the index of the element
         */
        System.out.println("indexOf method test: " + list.indexOf("banana")); // Expected: 1

        /**
         * Second Test contains method
         * return a boolean if the element exists in the list
         */
        System.out.println("contains method test: " + list.contains("cherry")); // Expected: true
        System.out.println("contains method test: " + list.contains("grape")); // Expected: false

        /**
         * Third Test: remove method
         * remove elements from your list
         */
        list.remove(1);
        System.out.println("remove method test: " + list);
    }

}
