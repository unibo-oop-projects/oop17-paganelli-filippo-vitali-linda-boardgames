package boardgames.controller;

import javax.swing.SwingUtilities;

import boardgames.model.stopwatch.MatchTimeImpl;
import boardgames.model.stopwatch.StopwatchImpl;
import boardgames.view.BoardViewImpl;

public class StopwatchImplThread extends Thread {
    
    private StopwatchImpl myStopwatch; 
    private boolean shouldStop;
    
    public StopwatchImplThread() {
        super();
        this.myStopwatch = new StopwatchImpl(new MatchTimeImpl(0, 0, 0));
        this.shouldStop = false;
    }

    public void run() {
        while (!shouldStop) {
            try {
                sleep(1000); /*Waits 1000 milliseconds = 1 seconds*/
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            try {
                SwingUtilities.invokeLater(()-> { this.myStopwatch.advanceOneSecond(); BoardViewImpl.updateGUI(this.myStopwatch.getCurrentTime().getCurrentMatchTime()); });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setCounterOff() {
        this.myStopwatch = new StopwatchImpl(new MatchTimeImpl(0, 0, 0));
        this.shouldStop = true;
    }
}