import java.util.Stack;

public class SetNode {
    //IMPORTANT: change the name of this file and class to SetNode at the start of your work using Refactor
    //See the TODOs for what you need to complete. (there are three here and one in the tester)

    /*
    A very simple implementation of a set as a binary tree.
    Set contains only single char values, no duplicates.
    The implicit object is assumed to be the head of the tree.
    There is no separate header. Tree supports insert but does not maintain balance.
    Empty set is not supported.
    N.B. This example implementation is much simpler than Java TreeSet.
     */
    //data attributes
    private char contents;
    private SetNode left;
    private SetNode right;

    //constructors

    /**
     * Create a new TreeSet with a single initial node
     *
     * @param value the char to be the contents of the node which will be the head of the tree
     */
    public SetNode(char value) {
        contents = value;
        left = null;
        right = null;
    }

    //mutators

    /**
     * Add (if not currently in the Set) this value, maintaining ordering
     *
     * @param value the char to be the value of the newly inserted node
     * @return boolean true if added; false if already in set
     */

    /*
    Pseudo Code:
       TODO 1: write pseudo code at the CONCEPT level for the code given in the starter
       AND extend it for the part you need to add at TO DO 2
       Be very specific but write in human speak not Java, explain what is going on here
       DO NOT CHANGE this code to use recursion

       1) Sets value of current node to the top of the tree set
       2) Sets value of parent node to null
       3) Creates a new node that will be added to Tree set
       4) New Node compares to current Node and sees if its before or after current node in the alphabet
       5) If it's before then the value is less than current value
       6) If it's after, then the value is greater than current value
       7) The current node then moves in the right or left direction (depending on #5 and #6)
       8) After current tracker moves must check if that spot is empty or has a node there
       9) If current node is empty then adds the value to the left or right of the parent(which is at previous current)
       10) If current node is NOT empty, then while loop continues to traverse the tree until it finds an empty spot in the tree
       11) If the current node runs into a node that has the same value as the input, then loop returns false
       11.1) That means that value is a duplicate of what's already in the tree. Doesn't need to be added again.
     */
    public boolean add(char value) {
        SetNode current = this; // the node I'm now looking at
        SetNode parent = null; // whichever letter is above the current
        SetNode newNode = new SetNode(value);
        if (current == null) {
            throw new RuntimeException("Empty Set Not Supported");
        }
        while (current != null) {
            parent = current;
            if (value < current.contents) {
                current = current.left;
                if (current == null) {
                    //found place for value to left of parent
                    parent.left = newNode;
                    return true;
                }
            } else if (value > current.contents) {
                //TODO 2 adapt the code above so that the value gets added correctly
                current = current.right;
                if (current == null) {
                    parent.right = newNode;
                    return true;
                }
            } else {
                //value already present, do nothing (current is a match)
                return false;
            }
        }
        throw new RuntimeException("Execution reached impossible point");
    }

    //accessors

    /*
    TODO 3 add a fully functioning contains method consistent with the Java Set interface definition
    See the header for contains in the interface you can assume E is primitive char (don't use wrapper)
    DO NOT USE RECURSION; adapt an iterative method similar to code used above in insert
    Write full pseudo code, including Javadoc for the header
     */

    /*
     * a suitable toString
     * DON'T CHANGE; uses techniques we have not covered in class to date
     * InOrder Traversal without recursion to generate contents as currently ordered
     */

    /**
     * @param value
     * @return exists
     * Pseudo Code:
     * Similar to add method
     * 1) Creates a current SetNode to traverse tree and check for value
     * 2) Exists boolean confirms whether or not the char is in the tree
     * 3) Method works as long as the tree isn't empty
     * 4) While the current node isn't empty and exists isn't false a loop checks if the input value equals the
     * current node value and returns true if it does
     * 5) If it doesn't it then checks if the input value is less than the current node value and moves current
     * to the left side of the tree. Then restarts the loop at the left node carrying out the instructions from #4
     * 6) If the value is grater than the current node, current node is moved to the right side of the tree. Then the loop
     * restarts at the right node carrying out the instructions from #4.
     * 7) If value doesn't match the current node, then exists returns as false
     */
    public boolean contains(char value) {
        SetNode current = this;
        boolean exists = false;

        if (current == null) {
            throw new RuntimeException("Empty Set Not Supported");
        }

        while (current != null && !exists) {
            if (value == current.contents) {
                exists = true;
            } else if (value < current.contents) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return exists;
    }

    public String toString() {
        SetNode current = this;
        Stack<SetNode> s = new Stack<SetNode>();
        String r = "[";
        if (current == null) {
            throw new RuntimeException("Empty Set Not Supported");
        }
        while (current != null || !s.isEmpty()) {
            while (current != null) {
                s.push(current);
                current = current.left;
            }
            current = s.pop();
            r = r + current.contents + ", ";
            current = current.right;
        }
        return r.substring(0, r.length() - 2) + "]";
    }

}