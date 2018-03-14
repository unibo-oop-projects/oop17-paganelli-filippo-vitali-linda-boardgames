package boardgames.utility;

/**
 * This class implements some utility methods
 * to generate a Stopwatch for the matches.
 */
public class StopwatchUtilityMethods {

    private static final int MAX_SECONDS_AND_MINUTES = 60;
    private static final int MAX_HOURS = 24;
    private static final int LIMIT_FOR_ZERO = 10;
    
    private StopwatchUtilityMethods() {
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
}
