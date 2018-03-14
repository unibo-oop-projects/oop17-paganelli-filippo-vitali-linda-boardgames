package boardgames.utility.stopwatch;

import boardgames.utility.stopwatch.StopwatchUtilityMethods;

/**
 * This class implements an interface with different
 * basic methods to model time in the Stopwatch class.
 */
public class MatchTimeImpl implements MatchTime {
    
    private static final int LIMIT_ZERO = 10;
    
    private final int seconds;
    private final int minutes;
    private final int hours;
    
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
        if (!StopwatchUtilityMethods.timeLimitsSecondsMinutes(s) || !StopwatchUtilityMethods.timeLimitsSecondsMinutes(m) || !StopwatchUtilityMethods.timeLimitsHours(h)) {
            throw new IllegalArgumentException();
        } else {
            return true;
        }
    }
    
    @Override
    public String getCurrentMatchTime() {
        return checkStringZero(this.hours) + this.hours + ":" + checkStringZero(this.minutes) + this.minutes + ":" + checkStringZero(this.seconds) + this.seconds;
    }
    
    private String checkStringZero(final int i) {
        return i < LIMIT_ZERO ? "0" : "";
    }
}
