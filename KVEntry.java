public class KVEntry<K, V> {
    /*
    One Key Value pair
    */

    private K key;
    private V value;

    public KVEntry(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V val) {
        value = val;
    }

    public String toString() {
        return "<" + key + ", " + value + ">";
    }
}