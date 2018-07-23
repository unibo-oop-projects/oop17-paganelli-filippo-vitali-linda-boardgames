package boardgames.controller;

import javax.swing.Timer;
import org.apache.commons.lang3.time.StopWatch;

import java.text.SimpleDateFormat;

import javax.swing.SwingUtilities;

import boardgames.view.game.GameViewImpl;

public class GameStopwatch {

    /**
     * 
     */
    private Timer timer;
    private final SimpleDateFormat sdf;
    private StopWatch stopwatch;
 

    public GameStopwatch() {
        sdf = new SimpleDateFormat("mm:ss");
        stopwatch = new StopWatch();

        stopwatch.start();

    }

    public void start() {

        timer = new Timer(1000, e -> {
            
            Long l = stopwatch.getTime();

            SwingUtilities.invokeLater(() -> GameViewImpl.updateTimer(sdf.format(l)));

        });

        timer.setInitialDelay(0);
        timer.start();
    }
    
    
    public void stopStopwatch()
    {
        stopwatch.stop();
    }
}
