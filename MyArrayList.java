public class MyArrayList {
    private static final int DEFAULT_SIZE = 10;
    private String[] list;
    private int length; // index to use next time i add
    private int RESIZE_FACTOR = 2;

    /**
     * Constructor with initial size given
     *
     * @param l
     */
    public MyArrayList(int l) {
        // pre-condition l must be larger than 0
        if (l < 1) {
            l = DEFAULT_SIZE;
        }
        this.list = new String[l];
        this.length = 0;
    }

    public MyArrayList() {
        this(DEFAULT_SIZE);
    }

    /*
     * this is a mutator
     * method add: add a string to the end of the arrayList
     * param@ String str
     */
    public void add(String str) {
        // check if we have enough space in the array
        if (length >= this.list.length) {
            // creating a larger array
            String[] tempList = new String[RESIZE_FACTOR * this.list.length];
            // copy the contents of the former array into the new array
            for (int i = 0; i < this.list.length; i++) {
                tempList[i] = this.list[i];
            }
            this.list = tempList;
        }
        this.list[length] = str;
        // increment length after adding a new str
        length++;
    }

    // get method: gets the string at a specific index
    // size method return length -1

    /**
     * Method set: setting the new string in the array at a specific index
     * mutator method
     *
     * @param str
     * @param index
     * @return the old String value
     */
    public String set(String str, int index) {
        // check step: is the index within the arraylist ?
        if (index >= length || index < 0) {
            throw new IndexOutOfBoundsException("invalid value: " + index);
        }
        // save the old string
        String old = this.list[index];
        // setting the new string at the specific index
        this.list[index] = str;
        return old;
    }

    /**
     * Method get: getting the String value at the position index
     *
     * @param index
     * @return String value
     */
    public String get(int index) {
        // TO DO: finish the code !!
        //check step: is the index within the arraylist ?
        if (index >= length || index < 0) {
            throw new IndexOutOfBoundsException("invalid value: " + index);
        }
        // get the value of the String at index

        // create a var to hold the value at that index
        String value = "";
        // access the value at the parameter index
        // place the accessed value into the variable
        value = this.list[index];
        //return the String value
        return value;
    }

    /**
     * Method size: get the size of the arraylist
     * accessor method
     *
     * @return int - size of the arraylist
     */
    public int size() {
        // TO DO: finish the code !!
        // return length
        // if the length of the array is bigger than 1 return the size
        if (list.length == 0) {
            return 0;
        }
        return list.length;
    }

    /**
     * @return string of the array list
     */
    public String toString() {
        if (list == null) {
            return "null";
        }
        if (list.length == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        sb.append(list[0]);
        for (int i = 1; i < list.length; i++) {
            sb.append(", ");
            sb.append(list[i]);
        }
        sb.append(']');
        return sb.toString();
    }
}
