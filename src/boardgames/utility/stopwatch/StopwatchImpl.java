package boardgames.utility.stopwatch;

//import boardgames.utility.stopwatch.StopwatchUtilityMethods;

public class StopwatchImpl implements Stopwatch {
    
    private MatchTime myTime;
    
    public StopwatchImpl(final MatchTime time) {
        this.myTime = time;
    }

    @Override
    public MatchTime getCurrentTime() {
        return this.myTime;
    }

    @Override
    public void advanceOneSecond() {
      this.myTime = new MatchTimeImpl(myTime.getHours(), myTime.getMinutes(), myTime.getSeconds()+1);
    }

}
