package boardgames.utility.stopwatch;

/**
 * This interface implements the stopwatch,
 * deisgned with a thread.
 */
public interface Stopwatch {

    /**
     * Method used to get the current time.
     * 
     * @return the current time
     */
    MatchTime getCurrentTime();
    
    /**
     * Method used to advance of one
     * second the current time.
     */
    void advanceOneSecond();
}
