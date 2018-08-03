package boardgames.view.game;

import javax.swing.JPanel;

public interface TimeGameView {
    
    
    JPanel getWhitePanel();
    
    JPanel getBlackPanel();
    
    JPanel getPlayPanel();
    /**
     * Method that shows the winning panel in a timed match that inform which player has won.
     */
    void setTimerPanelVisible();

}
