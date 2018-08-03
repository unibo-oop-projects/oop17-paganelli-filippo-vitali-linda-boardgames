package boardgames.view.game;

import javax.swing.JPanel;

public interface TimeGameView {
    
    
    JPanel getWhitePanel();
    
    JPanel getBlackPanel();
    
    JPanel getPlayPanel();
 
    void setTimerPanelVisible();

}
