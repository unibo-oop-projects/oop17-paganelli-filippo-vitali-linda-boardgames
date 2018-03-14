package boardgames.controller;

import javax.swing.SwingUtilities;

import boardgames.utility.stopwatch.MatchTime;
import boardgames.utility.stopwatch.MatchTimeImpl;

public class StopwatchImpl extends Thread {
    
    private MatchTime myTime;
    
    public StopwatchImpl(final MatchTime time) {
        this.myTime = time;
    }

    public MatchTime getCurrentTime() {
        return this.myTime;
    }

    public void advanceOneSecond() {
      this.myTime = new MatchTimeImpl(myTime.getHours(), myTime.getMinutes(), myTime.getSeconds()+1);
    }
    
    public void run() {
        while (true) {
            try {
                SwingUtilities.invokeAndWait(()->advanceOneSecond());
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error with the stopwatch!\n");
            }
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
                System.out.println("Error with the sleep method!\n");
            }
            System.out.print(myTime.getCurrentMatchTime() + "\n");
        }
    }
}
