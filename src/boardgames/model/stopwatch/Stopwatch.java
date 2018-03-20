package boardgames.model.stopwatch;

public interface Stopwatch {

    /**
     * This metod gives us the current time.
     * 
     * @return the current time
     */
    MatchTime getCurrentTime();
    
    
    /**
     * This method make the clock tick once,
     * advancing of one second each time.
     */
    void advanceOneSecond();
}
