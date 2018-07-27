package boardgames.controller;

import javax.swing.Timer;
import org.apache.commons.lang3.time.StopWatch;

import java.text.SimpleDateFormat;
import java.util.concurrent.TimeUnit;

import javax.swing.SwingUtilities;

import boardgames.view.game.GameViewImpl;

/**
 * Class that implements the stopwatches for 2 players. It used to determinate who wins before the time is up
 *
 */

public class GameStopwatch {

    private Timer timer;
    private final SimpleDateFormat timeFormat;
    private StopWatch wStopwatch;
    private StopWatch bStopwatch;
    private final Integer maxMinutes;

    /**
     * @param sdf the format of the stopwatch that will be displayed on the gui
     * @param minutes the maximum number of minutes available to a player
     */
    public GameStopwatch(final SimpleDateFormat sdf, final Integer minutes) {
        this.timeFormat = sdf;
        this.maxMinutes = minutes;
    }

    /**
     * Method that create black stopwatch and execute it every second in a new thread with a Timer
     * that starts itself.
     */
    public void wStart() {

        wStopwatch = StopWatch.createStarted();
        timer = new Timer(1000, e -> {

            if (this.isTimeFinished(wStopwatch)) {
                timer.stop();
                //frame che dice chi ha vinto
            }
            SwingUtilities.invokeLater(() -> GameViewImpl.updateWhiteTimer(timeFormat.format(wStopwatch.getTime())));
        });

        timer.setInitialDelay(0);
        timer.start();
    }

    /**
     * Method that create black stopwatch and execute it every second in a new thread with a Timer
     * that starts itself.
     */
    public void bStart() {

        bStopwatch = StopWatch.createStarted();
        timer = new Timer(1000, e -> {

            if (this.isTimeFinished(bStopwatch)) {
                timer.stop();
                //frame che dice chi ha vinto
            }
            SwingUtilities.invokeLater(() -> GameViewImpl.updateBlackTimer(timeFormat.format(bStopwatch.getTime())));
        });

        timer.setInitialDelay(0);
        timer.start();
    }

    /**
     * @return the white player stopwatch
     */
    public StopWatch getWstopwatch() {
        return this.wStopwatch;
    }

    /**
     * @return the black player stopwatch
     */
    public StopWatch getBstopwatch() {
        return this.bStopwatch;
    }

    /**
     * @param s the stopwatch from which to evaluate the time
     * @return true if maxMinutes minutes have passed
     */
    private boolean isTimeFinished(final StopWatch s) {
        return s.getTime(TimeUnit.MINUTES) == this.maxMinutes;
    }

}
