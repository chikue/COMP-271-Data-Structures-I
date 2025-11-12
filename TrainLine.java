public class TrainLine {
    TrainStation head;

    // create the name of the new station
    public void add(String name) {
        // add a train station using the
        TrainStation newStation = new TrainStation(name);
        if (this.head == null) {
            this.head = newStation;
        } else {
            // like saying int i
            TrainStation train = this.head;
            while (train.hasNext()) {
                train = train.getNext();
            }
            // train stops at the end of the line

            train.setNext(newStation);
        }
    }
}
