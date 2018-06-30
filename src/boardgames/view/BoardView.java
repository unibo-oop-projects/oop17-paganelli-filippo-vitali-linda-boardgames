package boardgames.view;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.swing.JButton;

import boardgames.controller.GameControllerImpl;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.utility.Pair;

public abstract class BoardView {
    
    
  private static final int NUM_BUTTONS = 8;
  

  protected Map<JButton,Box> buttons;
  
  protected GameControllerImpl controller;
  
/*GUARDARE ABRSTRACT METHOD E TEMPLATE METHOD*/
  
    public static int getNumButtons() {
    return NUM_BUTTONS;
}

    public BoardView(Map<JButton,Box> buttons, GameControllerImpl controller) {
        this.buttons = buttons;
        this.controller = controller;
    }

    abstract void arrangeInitPiecesIcon();
    
    abstract void setFirstBoxColor(JButton jb);
    
    abstract void setSecondBoxColor(JButton jb);
}
