public class ListNode {
    private String name;
    private ListNode next;

    /**
     * Basic Constructor for a single Train Station node
     *
     * @param name
     */
    public ListNode(String name) {
        this.name = name;
        this.next = null;
    }

    public void setNext(ListNode nextVal) {
        this.next = nextVal;
    }

    /**
     * Predicate accessor for next
     **/
    public boolean hasNext() {
        return this.next != null;
    }

    /**
     * Plain accessor for next
     **/
    public ListNode getNext() {
        return this.next;
    }

    // get the name of the current node
    public String getName() {
        return this.name;
    }

}
