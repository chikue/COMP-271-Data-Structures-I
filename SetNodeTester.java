public class SetNodeTester {
    public static void main(String[] args) {
		/*
		Don't change the provided testing code
		TODO 4  create two more sets (set3 set4) and do some interesting testing, including using contains 3 times;
		print the result of the contains and print all sets at the end
		If this does not compile you may have not changed the SetNodeStarter file correctly to be SetNode
		 */
        SetNode set1 = new SetNode('m');
        SetNode set2 = new SetNode('b');
        SetNode set3 = new SetNode('o');
        SetNode set4 = new SetNode('h');

        set1.add('b');
        set1.add('w');
        set1.add('z');
        set1.add('m');
        set1.add('a');
        set1.add('z');
        set1.add('m');
        set1.add('c');

        //System.out.println(set1.contains('d'));

        set2.add('w');


        // Add to set 3
        set3.add('l');
        set3.add('h');
        set3.add('y');
        set3.add('r');
        set3.add('y');
        set3.add('d');

        // Check to see if set 3 contains these 3 chars
        boolean container_3_1 = set3.contains('g');
        boolean container_3_2 = set3.contains('q');
        boolean container_3_3 = set3.contains('y');


        // Add to set 4
        set4.add('v');
        set4.add('e');
        set4.add('i');
        set4.add('u');
        set4.add('a');
        set4.add('c');

        // Check to see if set 4 contains these 3 chars
        boolean container_4_1 = set4.contains('e');
        boolean container_4_2 = set4.contains('h');
        boolean container_4_3 = set4.contains('a');


        System.out.println("Set 1: " + set1);
        System.out.println("Set 2: " + set2);
        System.out.println("Set 3: " + set3);
        System.out.println("Set 4: " + set4);

        System.out.println("\nDoes Set 3 contain 'g'? " + container_3_1);
        System.out.println("Does Set 3 contain 'q'? " + container_3_2);
        System.out.println("Does Set 3 contain 'y'? " + container_3_3);

        System.out.println("\nDoes Set 4 contain 'e'? " + container_4_1);
        System.out.println("Does Set 4 contain 'h'? " + container_4_2); // set the head as h
        System.out.println("Does Set 4 contain 'a'? " + container_4_3);


    }
}