public class CentralQueue {
    private static CentralQueue instance;
    private int currentNumber=0;

    private CentralQueue() {}

    public static CentralQueue getInstance() {
        if (instance == null) {
            instance = new CentralQueue();
        }
        return instance;
    }
    public synchronized int getNextNumber() {
        currentNumber++;
        return currentNumber;
    }

    public int getCurrentNumber() {
        return currentNumber;
    }

    public synchronized void resetNumber(int newNumber) {
        currentNumber = newNumber;
        System.out.println("Queue reset to number: " + newNumber);
    }
}
