public class ListNodeTester {
    ListNode head;

    // Main method to run the code
    public static void main(String[] args) {
        // Create a ListNodeTester instance
        ListNodeTester tester = new ListNodeTester();

        // Add some stations
        tester.add("Node 1");
        tester.add("Node 2");
        tester.add("Node 3");

        System.out.println("Linked List after adding:");
        tester.printList(); // Print the list after adding

        // Delete a station
        tester.delete("Node 2");

        System.out.println("\nLinked List after deleting Node 2:");
        tester.printList(); // Print the list after deletion
    }

    // create the name of the new station
    public void add(String name) {
        // add a train station using the
        ListNode newNode = new ListNode(name);
        if (this.head == null) {
            this.head = newNode;
        } else {
            // like saying int i
            ListNode list = this.head;
            while (list.hasNext()) {
                list = list.getNext();
            }
            // train stops at the end of the line

            list.setNext(newNode);
        }
    }

    // delete a train station by name
    public void delete(String name) {
        if (head == null) { // if list is empty return nothing
            return;
        }

        // if the head node is the one to delete
        if (head.getName().equals(name)) {
            head = head.getNext();
            return;
        }

        ListNode prev = head;
        ListNode current = head.getNext();

        while (current != null) {
            if (current.getName().equals(name)) {
                prev.setNext(current.getNext()); // skips over deleted node
                return;
            }
            prev = current;
            current = current.getNext();
        }
    }

    // prints the list to test
    public void printList() {
        ListNode current = head;
        while (current != null) {
            System.out.println(current.getName());
            current = current.getNext();
        }
    }

}
