package boardgames.utility.stopwatch;

import javax.swing.SwingUtilities;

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
                
                this.myTime = new MatchTimeImpl(myTime.getHours(), myTime.getMinutes(), myTime.getSeconds()+1);
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error with the stopwatch!\n");
            }
        }
    }
}
