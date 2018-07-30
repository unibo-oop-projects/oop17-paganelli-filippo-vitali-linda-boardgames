package boardgames.controller;

import javax.swing.Timer;
import org.apache.commons.lang3.time.StopWatch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import javax.swing.SwingUtilities;

import boardgames.view.game.GameViewImpl;
import boardgames.view.game.TimedGameView;

/**
 * Class that implements the stopwatches for 2 players. It used to determinate
 * who wins before the time is up
 *
 */

public final class GameStopwatch {

    private static Timer timerW;
    private static Timer timerB;
    private static Timer timerP;
    private static StopWatch wStopwatch;
    private static StopWatch bStopwatch;
    private static StopWatch playTime;
    private static Integer maxMinutes;
    private static TimedGameView tgv;
    private static final String DATAPATTERN = "mm:ss";
    private static final Logger LOGGER = LogManager.getLogger(GameStopwatch.class.getName());

    // utility class for stopwatch
    private GameStopwatch() {
    }

    /**
     * @param minutes
     *            the maximum number of minutes available to a player
     * @param game
     *            chess or checkers
     */
    public static void configTimer(final Integer minutes) {
        GameStopwatch.maxMinutes = minutes;

    }

    /**
     * Method that create white stopwatch and execute it every second in a new
     * thread with a Timer that starts itself.
     */
    public static void wStart() {

        wStopwatch = StopWatch.createStarted();
        timerW = new Timer(1000, e -> {

            if (isTimeFinished(wStopwatch)) {
                LOGGER.trace("White timer is finished");
                timerW.stop();
                tgv.timedVictoryPanel();
            }

            final DateFormat timeFormat = new SimpleDateFormat(DATAPATTERN, Locale.ITALIAN);
            SwingUtilities.invokeLater(() -> GameViewImpl.updateWhiteTimer(timeFormat.format(wStopwatch.getTime())));
        });

        timerW.setInitialDelay(0);
        timerW.start();
    }

    /**
     * Method that create black stopwatch and execute it every second in a new
     * thread with a Timer that starts itself.
     */
    public static void bStart() {

        bStopwatch = StopWatch.createStarted();
        timerB = new Timer(1000, e -> {

            if (isTimeFinished(bStopwatch)) {
                LOGGER.trace("Black timer is finished");
                timerB.stop();
                tgv.timedVictoryPanel();
            }
            final DateFormat timeFormat = new SimpleDateFormat(DATAPATTERN, Locale.ITALIAN);
            SwingUtilities.invokeLater(() -> GameViewImpl.updateBlackTimer(timeFormat.format(bStopwatch.getTime())));
        });
        timerB.setInitialDelay(0);
        timerB.start();
    }

    /**
     * Method that create the play time stopwatch and execute it every second in a
     * new thread with a Timer that starts itself.
     */
    public static void playTimeStart() {

        playTime = StopWatch.createStarted();
        timerP = new Timer(1000, e -> {
            final DateFormat timeFormat = new SimpleDateFormat(DATAPATTERN, Locale.ITALIAN);
            SwingUtilities.invokeLater(() -> GameViewImpl.updatePlayTime(timeFormat.format(playTime.getTime())));
        });

        timerP.setInitialDelay(0);
        timerP.start();
    }

    /**
     * @return the white player stopwatch
     */
    public static StopWatch getWstopwatch() {
        return wStopwatch;
    }

    /**
     * @return the black player stopwatch
     */
    public static StopWatch getBstopwatch() {
        return bStopwatch;
    }

    /**
     * @return the current time of playtime stopwatch
     */
    public static StopWatch getPlayTime() {
        LOGGER.trace(" Getting how long the game lasted ");
        return playTime;
    }

    /**
     * Method that stops the play time timer.
     */
    public static void stopPlayTimer() {
        timerP.stop();
    }

    /**
     * @param s
     *            the stopwatch from which to evaluate the time
     * @return true if maxMinutes minutes have passed
     */
    private static boolean isTimeFinished(final StopWatch s) {
        return s.getTime(TimeUnit.MINUTES) == maxMinutes;
    }

    /**This method sets the view that will run the timed victory popUp.
     * @param t the view
     */
    public static void setTgv(final TimedGameView t) {
        tgv = t;
    }

}
