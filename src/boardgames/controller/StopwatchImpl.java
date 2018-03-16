package boardgames.controller;

import javax.swing.SwingUtilities;

import boardgames.model.stopwatch.MatchTime;
import boardgames.model.stopwatch.MatchTimeImpl;
import boardgames.view.BoardViewImpl;

public class StopwatchImpl implements Runnable {
    
    private MatchTime myTime;
    private boolean isCounting;
    
    public StopwatchImpl(final MatchTime time) {
        super();
        this.isCounting = true;
        this.myTime = time;
    }

    public MatchTime getCurrentTime() {
        return this.myTime;
    }

    public void advanceOneSecond() {
      this.myTime = new MatchTimeImpl(myTime.getHours(), myTime.getMinutes(), myTime.getSeconds()+1);
    }
    
    public void resetCurrentTime() {
        this.myTime = new MatchTimeImpl(0, 0, 0);
    }
    
    public void run() {
        while (isCounting) {
            try {
                Thread.sleep(1000); /*Waits 1000 milliseconds = 1 seconds*/
            } catch (InterruptedException e) {
                e.printStackTrace();
                System.out.println("Error with the Thread.sleep() method!\n");
            }
            try {
                SwingUtilities.invokeLater(()-> { advanceOneSecond(); BoardViewImpl.updateGUI(); });
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error with the stopwatch updateGUI() method!\n");
            }
        }
    }
    
    public void setCounterOff() {
        this.isCounting = false;
    }
    
    public void setCounterOn() {
        this.isCounting = true;
    }
}