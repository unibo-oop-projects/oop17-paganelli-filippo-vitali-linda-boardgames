package boardgames.utility.stopwatch;

/**
 * This class implements some utility methods
 * to generate a Stopwatch for the matches.
 */
public final class StopwatchUtilityMethods {

    private static final int MAX_SECONDS_AND_MINUTES = 60;
    private static final int MAX_HOURS = 24;
    
    private StopwatchUtilityMethods() {
    }
    
    /*Controls that seconds, minutes respect the standard limits*/ 
    static boolean timeLimitsSecondsMinutes(final int i) {
        return (i >= 0) && (i < MAX_SECONDS_AND_MINUTES);
    }
    
    /*Controls that hours respect the standard limits*/ 
    static boolean timeLimitsHours(final int i) {
        return (i >= 0) && (i < MAX_HOURS);
    }
}
