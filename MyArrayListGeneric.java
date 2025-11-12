public class MyArrayListGeneric<E> {
    private static final int DEFAULT_SIZE = 10;
    private E[] list;
    private int length; // Index to use next time an element is added
    private int RESIZE_FACTOR = 2;

    /**
     * Constructor with an initial size
     *
     * @param l Initial capacity of the list
     */
    public MyArrayListGeneric(int l) {
        if (l < 1) {
            l = DEFAULT_SIZE;
        }
        this.list = (E[]) new Object[l];
        this.length = 0;
    }

    public MyArrayListGeneric() {
        this(DEFAULT_SIZE);
    }

    /*
     * Mutator method: add
     * Adds an element to the end of the ArrayList
     *
     * @param E element
     */
    public void add(E element) {
        if (length >= this.list.length) {
            E[] tempList = (E[]) new Object[RESIZE_FACTOR * this.list.length];
            for (int i = 0; i < this.list.length; i++) {
                tempList[i] = this.list[i];
            }
            this.list = tempList;
        }
        this.list[length] = element;
        length++;
    }

    /**
     * Mutator method: set
     * Sets a new element at a specific index
     *
     * @param element The new element
     * @param index   The position to modify
     * @return The old element at the index
     */
    public E set(E element, int index) {
        if (index >= length || index < 0) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        E old = this.list[index];
        this.list[index] = element;
        return old;
    }

    /**
     * Accessor method: get
     * Gets the element at the specified index
     *
     * @param index The index to retrieve
     * @return The element at the index
     */
    public E get(int index) {
        if (index >= length || index < 0) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        return this.list[index];
    }

    /**
     * Accessor method: size
     * Gets the size of the list
     *
     * @return int - Number of elements in the list
     */
    public int size() {
        return length;
    }

    /**
     * Mutator method: remove
     * Removes an element at the specified index
     *
     * @param index The index of the element to remove
     * @return The removed element
     */
    public E remove(int index) {
        if (index >= length || index < 0) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        E removed = list[index];
        for (int i = index; i < length - 1; i++) {
            list[i] = list[i + 1];
        }
        list[length - 1] = null;
        length--;
        return removed;
    }

    /**
     * Accessor method: indexOf
     * Returns the index of the given element
     *
     * @param element The element to search for
     * @return The index of the element, or -1 if not found
     */
    public int indexOf(E element) {
        for (int i = 0; i < length; i++) {
            if (list[i].equals(element)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Method: contains
     * Checks if the list contains a given element
     *
     * @param element The element to check
     * @return true if the element is found, false otherwise
     */
    public boolean contains(E element) {
        return indexOf(element) != -1;
    }

    /**
     * @return String representation of the list
     */
    public String toString() {
        if (list == null || length == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        sb.append(list[0]);
        for (int i = 1; i < length; i++) {
            sb.append(", ");
            sb.append(list[i]);
        }
        sb.append(']');
        return sb.toString();
    }
}
