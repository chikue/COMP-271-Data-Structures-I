import java.util.*;

public class COMP_271_FINAL {
    /**
     * Testing code
     *
     * @param args
     */
    public static void main(String[] args) {
        //System.out.println(randomGenerator());
        //List a = new ArrayList(List.of(23, 18, 9, 12, 7));
        List b = new ArrayList<Integer>(sortedList(randomGenerator()));
        //someNumbers(b);
        //System.out.println(b);


        //System.out.println(sortedList(randomGenerator()));
        System.out.println(b);

        System.out.println();
        System.out.println(someNumbers(b));
        System.out.println(generated(b));


    }

    /**
     * Finds the smallest and largest numbers in the list
     *
     * @returns list of smallest and largest
     */
    public static List<Integer> generated(List<Integer> l) {
        List<Integer> tempList = new ArrayList<>();
        tempList = l;
        someNumbers(tempList);
        // return total amount of generated numbers
        Integer smallestNum = tempList.get(0);
        Integer largestNum = tempList.get(tempList.size() - 1);


        List<Integer> a = new ArrayList<>();

        a.add(smallestNum);
        a.add(largestNum);

        return a;
    }

    /**
     * This method sorts the list to be used later in someNumbers
     *
     * @param l
     * @return
     */
    public static List<Integer> sortedList(List<Integer> l) {
        Integer smallest;       // smallest num in the unsorted list
        int smallestIndex;  // index of the smallest num
        Integer temp;           // used to sort list
        for (int i = 0; i < l.size(); i++) {     //i is start of the unsorted part
            smallest = l.get(i);
            smallestIndex = i;
            // Go through the unsorted part, find the smallest in the unsorted part
            // loop is wrong
            for (int j = i + 1; j < l.size(); j++) {
                // TO DO: Is jth element a new smallest?  If so, keep it
                temp = l.get(j);

                // must use compareTo
                if (temp.compareTo(smallest) < 0) {
                    // (swap what was there with the new smallest)
                    smallest = temp;
                    smallestIndex = j;
                }
            }

            // swap the numbers
            // l gets the value at i
            temp = l.get(i);
            // changes the value at at i to the new smallest
            l.set(i, smallest);
            // sets the smallest index which is i + 1 = temp (former i)
            l.set(smallestIndex, temp);

        }
        return l;
    }

    /**
     * This will be a data structure that holds unique numbers
     * someNumbers should be sorted
     * <p>
     * checks if a value was added once or multiple times to the list by comparing whether the
     * add method(a boolean) returns true of false
     * if it returns false, that means that the value was removed from the set because its a duplicate
     * <p>
     * I'm taking all the duplicate values that were removed from the set and adding it to another set.
     * Then I will remove the duplicates that I've found from the set of mixed unique values and duplicate values
     * So I only get the true unique values
     *
     * @return a list of unique values from the orginal list
     * // must use E because it's an arraylist that uses INTEGERS not in(primitive type)
     */
    public static Set<Integer> someNumbers(List<Integer> l) {
        sortedList(l); // from previous method
        Set<Integer> once = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();
        Iterator<Integer> itr = l.iterator();


//        for (Integer search: l) {
//            if(once.) {
//
//            }
//        }

        // can iterate over a list of values
        while (itr.hasNext()) {
            Integer unique_num = itr.next();
            // this adds the numbers from the list to the set(without duplicates)
            // it also checks if there are repeat numbers and adds it to another set called duplicates
            if (once.add(unique_num) == false) {
                duplicates.add(unique_num);
            }
            //once.add(unique_num);
        }

        once.removeAll(duplicates);

        return once;
    }

    /**
     * Random number generator
     *
     * @return
     */
    public static List<Integer> randomGenerator() {
        List randomValues = new ArrayList();
        int r;
        int upper = 999;
        int lower = 0;

        // for loop to generate a random number and add it to the list
        for (int i = 0; i < 1001; i++) {
            // the bounds are 0 - 999
            r = (int) (Math.random() * (upper - lower));
            randomValues.add(r);
        }

        return randomValues;
    }

}
