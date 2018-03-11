package boardgames.utility;

/**
 * This class implements a stopwatch to record the time since a match 
 * has begun. The implementation uses a thread.
 */
public class Stopwatch implements Runnable {

    private int initialTime;


    /**
     * Constructor for the class.
     */
    public Stopwatch(final int initialTime) {
        this.initialTime = initialTime;

    }

    @Override
    public void run() {
        // TODO Auto-generated method stub

    }
}
