package boardgames.controller;

import javax.swing.SwingUtilities;

import boardgames.model.stopwatch.MatchTimeImpl;
import boardgames.model.stopwatch.StopwatchImpl;
import boardgames.view.BoardViewImpl;

public class StopwatchImplThread extends Thread {
    
    private final StopwatchImpl myStopwatch; 
    
    public StopwatchImplThread() {
        super();
        this.myStopwatch = new StopwatchImpl(new MatchTimeImpl(0, 0, 0));
    }

    public void run() {
        while (!currentThread().isInterrupted()) {
            try {
                sleep(1000); /*Waits 1000 milliseconds = 1 seconds*/
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            try {
                SwingUtilities.invokeLater(()-> { myStopwatch.advanceOneSecond(); BoardViewImpl.updateGUI(); });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setCounterOff() {
        if (currentThread().isAlive()) {
            interrupt();
        }
    }
}