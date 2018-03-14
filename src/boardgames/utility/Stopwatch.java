package boardgames.utility;

import java.io.IOException;
import java.io.ObjectInputStream.GetField;

/**
 * This class implements a stopwatch to record the time since a match 
 * has begun. The implementation uses a thread.
 */
public class Stopwatch implements Runnable {

    private static final int MAX_SECONDS_AND_MINUTES = 60;
    private static final int MAX_HOURS = 24;
    private static final int LIMIT_FOR_ZERO = 10;
    
    private final int seconds; 
    private final int minutes; 
    private final int hours; 
    private final boolean isCounting; 

    /**
     * Constructor for the class.
     */
    public Stopwatch() {
        this.isCounting = true;
        this.seconds = 0;
        this.minutes = 0;
        this.hours = 0;
    }

    /*Methods*/
    public String getCurrentGameTime() {
        
    }
    
    /*Controls that seconds, minutes respect the standard limits*/ 
    public boolean timeLimitsSecondsMinutes(final int i) {
        return (i >= 0) && (i < MAX_SECONDS_AND_MINUTES);
    }
    
    /*Controls that hours respect the standard limits*/ 
    public boolean timeLimitsHours(final int i) {
        return (i >= 0) && (i < MAX_HOURS);
    }
    
    /*Controls if a zero should be put before the current seconds/minutes/hours*/
    public boolean withZeroOrNot(final int i) {
        return (i >= 0 && i < LIMIT_FOR_ZERO);
    }

    @Override
    public void run() {
        while (true) {
            
        }
    }
}
