public class TrainStation {
    private String name;
    private String streetAddress;
    private Boolean accessible;
    private TrainStation next;

    /**
     * Basic Constructor for a single Train Station node
     *
     * @param name
     */
    public TrainStation(String name) {
        this.name = name;
        this.streetAddress = null;
        this.accessible = false;
        this.next = null;
    }

    public void setNext(TrainStation nextStation) {
        this.next = nextStation;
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
    public TrainStation getNext() {
        return this.next;
    }

}
