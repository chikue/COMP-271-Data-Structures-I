import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
/*
Complete the selectionSort method!  Your only time to implement your own sort.
 */

public class SortSelectionInteger {
    public static void main(String[] args) {
        //Simple test code, modify as you wish
        System.out.println("Hello my sorting world!");
        List a = new ArrayList(List.of(23, 18, 9, 12, 7));
        List b = new ArrayList<Integer>(10);
        selectionSort(a);
        System.out.println(a);

        System.out.println(selectionSort(makeList(50)));
    }

    /**
     * A naive selection sort
     * Q1:  What is Big-Oh? O(n^2)
     * Q2:  How would you make it work with a general reference type instead of Integer?
     * (say Person, Course, ...)? By creating a personalized compareTo
     *
     * @param l any List to be sorted (modified in place) into increasing order
     * @return the list is returned as well as modified in place
     * <p>
     * Algorithm:
     * Keep List in two parts sorted (lower indexes) and unsorted (higher indexes)
     * Loop finding the smallest in the unsorted part
     * remove it from unsorted
     * add it to sorted
     * (you can think of this as moving the boundary between sorted and unsorted to a higher index)
     */
    public static List<Integer> selectionSort(List<Integer> l) {
        // May not need both of these, but will need to have one or the other, seems to me
        Integer smallest;       //the smallest candidate value in the unsorted part
        int smallestIndex;  //index of the above smallest
        Integer temp;           //used to do a swap
        List<Integer> tempList = new ArrayList<>();
        for (int i = 0; i < l.size(); i++) {     //i is start of the unsorted part
            smallest = l.get(i);
            smallestIndex = i;
            // Go through the unsorted part, find the smallest in the unsorted part
            // loop is wrong
            for (int j = i + 1; j < l.size(); j++) {
                // TO DO: Is jth element a new smallest?  If so, keep it
                temp = l.get(j);
                // use compareTo instead of < or >
//                if (temp < smallest) {
//                    smallest = temp;
//
//                }
                if (temp.compareTo(smallest) < 0) {
                    smallest = temp;
                    //smallestIndex = j;
                }
            }
            // place the new sorted list into a copy
            tempList.add(smallestIndex, smallest);

            // must use E because it's an arraylist that uses INTEGERS not in(primitative type)
            // must use compareTo
            //  TO DO: Add the smallest one just found to the right end of the sorted part
            // (swap what was there with the new smallest)
            // And continue the outer loop (extending the sorted part by 1)


        }
        l = tempList;
        return l;
    }


    /**
     * Way to make a larger test case with numbers from 0 to howMany-1
     *
     * @param howMany numbers to put into the list
     * @return a random list howMany long
     */
    public static List<Integer> makeList(int howMany) {
        List myValues = new LinkedList();
        Random r;
        r = new Random();
        for (int i = 0; i < howMany; i++) {
            myValues.add(r.nextInt(howMany));
        }
        return myValues;
    }
}