package boardgames.controller;

import javax.swing.SwingUtilities;

import boardgames.utility.stopwatch.MatchTime;
import boardgames.utility.stopwatch.MatchTimeImpl;
import boardgames.view.BoardViewImpl;

public class StopwatchImpl implements Runnable {
    
    private MatchTime myTime;
    
    public StopwatchImpl(final MatchTime time) {
        super();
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
                Thread.sleep(1000); /*Waits 1000 milliseconds = 1 seconds*/
            } catch (InterruptedException e) {
                e.printStackTrace();
                System.out.println("Error with sleep method!\n");
            }
            try {
                SwingUtilities.invokeLater(()-> { advanceOneSecond(); BoardViewImpl.updateGUI(); });
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Error with stopwatch method!\n");
            }
            System.out.print(this.myTime.getCurrentMatchTime() + "\n");
        }
    }
}