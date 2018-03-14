package boardgames.utility.stopwatch;

import boardgames.utility.stopwatch.StopwatchUtilityMethods;

/**
 * This class implements an interface with different
 * basic methods to model time in the Stopwatch class.
 */
public class MatchTimeImpl implements MatchTime {
    
    private static final int LIMIT_ZERO = 10;
    private static final int LIMIT_SECONDS_MINUTES = 59;
    
    private int seconds;
    private int minutes;
    private int hours;
    
    public MatchTimeImpl(final int h, final int m, final int s) {
        this.seconds = s;
        this.minutes = m;
        this.hours = h;
        checkMatchTime(this.seconds, this.minutes, this.hours);
    }

    @Override
    public int getSeconds() {
        return this.seconds;
    }

    @Override
    public int getMinutes() {
        return this.minutes;
    }

    @Override
    public int getHours() {
        return this.hours;
    }
    
    @Override
    public boolean checkMatchTime(final int s, final int m, final int h) {
        if (!StopwatchUtilityMethods.timeLimitsSecondsMinutes(s) || !StopwatchUtilityMethods.timeLimitsSecondsMinutes(m)) {
            throw new IllegalArgumentException();
        } else {
            return true;
        }
    }
    
    @Override
    public String getCurrentMatchTime() {
        if (checkSecondsMinutes59(this.seconds)) {
            this.seconds = 0;
            this.minutes++;
        } 
        if (checkSecondsMinutes59(this.minutes)) {
            this.minutes = 0;
            this.hours++;
        } 
        return checkStringZero(this.hours) + this.hours + ":" + checkStringZero(this.minutes) + this.minutes + ":" + checkStringZero(this.seconds) + this.seconds;
    }
    
    
    /**
     * This method check wheter seconds, minutes 
     * or hours are < 10 of >= 10.
     * 
     * @param i, the number to check
     * @return 0 if the number is <10, an empty string otherwise
     */
    private String checkStringZero(final int i) {
        return i < LIMIT_ZERO ? "0" : "";
    }
    
    /**
     * This method check wheter seconds or minutes 
     * are equal to 59 or still < 59.
     * 
     * @param i, the number to check
     * @return true if i < 59
     */
    private boolean checkSecondsMinutes59(final int i) {
        return i == LIMIT_SECONDS_MINUTES ? true : false;
    }
}
