import java.util.Iterator;
import java.util.LinkedList;

public class MyHashMap<K, V> {
    /*
        Implementation of a simple HashMap generic using LinkedList to store Key Value pairs for each hash code value
         */
    static final int DEFAULT_CAPACITY = 16;
    private int size;
    private int capacity;
    private LinkedList<KVEntry<K, V>>[] hashtable;

    public MyHashMap() {
        hashtable = new LinkedList[DEFAULT_CAPACITY];
        size = 0;
        capacity = DEFAULT_CAPACITY;
    }

    /**
     * @param key
     * @param value
     * @return TODO   // IMPORTANT - complete this
     */

    /*
    TODO 1 Complete the put method consistently with the definition in Map<K, V> Interface; including correct return value
    write and include here high level pseudo code for the entire method.
    - Functions puts a new value related to a key in the hash map
    - Check if a bucket in the hashmap contains a specified key
    - If it does then replace the value at the key with the value the user inputs(parameter)
    - size increments every time a key and value is added to the hashmap
    - creates a key val node in case I need one
    - then it calculates the index within the hash table
    - use index to get current bucket
     */
    public V put(K key, V value) {
        int hashTableIndex;
        KVEntry<K, V> newEntry = new KVEntry<>(key, value); //this is the key value pair node if needed. won't always need it
        hashTableIndex = key.hashCode() % capacity; // calc index in hash table. Capacity is how big the array is
        //System.out.println(hashTableIndex);  //Useful to see what bucket
        LinkedList<KVEntry<K, V>> bucket = hashtable[hashTableIndex]; //index goes through each bucket

        // Case 1: bucket doesn't have anything in it; linked list is empty
        if (bucket == null) {
            //first match for this hashcode -> start new list of <key, value> pairs
            //there is possibly more that still needs to be done here
            // if theres's nothing in first bucket
            // make a new bucket which is a linked list
            // add an entry to that linked list
            LinkedList<KVEntry<K, V>> newBucket = new LinkedList<>();
            newBucket.add(newEntry);
            hashtable[hashTableIndex] = newBucket;
            return null;

        } else {
            //handle these cases when the bucket already has a list
            //key is already in the list, update value

            //Case 2: Linked List doesn't contain the value, so add node with value(parameter)
            Iterator<KVEntry<K, V>> bucket_itr = bucket.iterator(); // this iterates through the linked list in each bucket of the hash map
            KVEntry<K, V> current = bucket.getFirst(); // current gets the first node in bucket linked list


            while (bucket_itr.hasNext()) {
                // node does exist
                if (current.getKey().equals(key)) {

                    current.setValue(value);
                    return value;
                }
                current = bucket_itr.next(); // move onto the next node in linked list
            }

            // can use for each as well
            /**
             * get the old value from key val node and save in temp
             * use an iter to go through linked list
             * if node.getKey() == ...
             * update val by storing it in val for that node
             * return value
             */
            //key is not in list, add <key,value> to list (a collision has occurred)
            // node doesn't exist
            bucket.add(newEntry);
            return value;  //needs to be updated, perhaps
        }
    }

    /**
     * @return the size of the hashmap
     */
    public int size() {
        //TODO 2 Return the correct number of <key, value> pairs now in the Map
        int counter = 0;

        for (LinkedList<KVEntry<K, V>> bucket : hashtable) { // for every bucket linked list in the hashtable
            if (bucket == null) {
                continue;
            }
            Iterator<KVEntry<K, V>> bucket_itr = bucket.iterator(); // this iterates through the linked list in each bucket of the hash map

            while (bucket_itr.hasNext()) {
                counter++;
                bucket_itr.next();
            }
        }
        size = counter;
        return counter;
    }

    //TO DO 3 implement a full get method following the singature for the Map interface

    /**
     * @param key
     * @return value
     * First find whcih index in array of buckets I need to begin searching through
     * loop through FOUND bucket linked list to search for the key
     */
    public V get(K key) {
        // hashtable index finds where in the array of buckets I need to first search
        // I know where the bucket is right now
        int hashTableIndex = key.hashCode() % capacity;

        LinkedList<KVEntry<K, V>> bucket = hashtable[hashTableIndex];

        if (bucket == null) {
            return null; // return null if linked list is empty
        }

        Iterator<KVEntry<K, V>> bucket_itr = bucket.iterator(); // iterates over every node in the bucket linked list
        KVEntry<K, V> current = bucket.getFirst();


        while (bucket_itr.hasNext()) {
            if (current.getKey().equals(key)) {
                return current.getValue(); // return the value at that key in the node
            } else {
                current = bucket_itr.next(); // move onto the next node
            }
        }

        return null; // key isn't found in the bucket linked list
    }

    /**
     * @return String suitable for printing showing full hashtable including contents of each bucket list
     */
    public String toString() {
        String r = "{ ";
        for (LinkedList<KVEntry<K, V>> b : hashtable) {
            if (b != null) {
                r = r + b + ", ";
            } else {
                r = r + "empty, ";
            }
        }
        return r.substring(0, r.length() - 2) + " }";
    }


}
