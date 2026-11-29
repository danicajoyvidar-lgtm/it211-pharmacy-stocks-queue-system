public class QueueDisplay {
    private int currentNumber;
    private int waitingCount;

    public QueueDisplay() {
        this.currentNumber = 0;
        this.waitingCount = 0;
    }

    public int getCurrentNumber() { return currentNumber; }
    public int getWaitingCount() { return waitingCount; }

    public void refreshDisplay(int currentNumber, int waitingCount) {
        if (currentNumber < 0 || waitingCount < 0) {
            throw new IllegalArgumentException("Queue numbers cannot be negative.");
        }
        this.currentNumber = currentNumber;
        this.waitingCount = waitingCount;
    }

    public void displayQueue() {
        System.out.println("NOW SERVING: " + (currentNumber == 0 ? "-" : "#" + currentNumber)
                + "  |  WAITING: " + waitingCount);
    }
}
