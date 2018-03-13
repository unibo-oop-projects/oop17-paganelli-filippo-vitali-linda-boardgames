package boardgames.controller;

public class GameControllerImpl implements GameController {

    private String gameName;
    private boolean isTimed;

    public GameControllerImpl(String gameName, boolean isTimed) {
        this.gameName = gameName;
        this.isTimed = isTimed;
    }

    @Override
    public boolean setGame(boolean timeGame) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void getStatistics() {
        // TODO Auto-generated method stub

    }

}
