package boardgames.view;

import java.util.HashMap;
import java.util.Map;

import javax.swing.JButton;

import boardgames.controller.GameControllerImpl;
import boardgames.utility.Pair;

public abstract class BoardView {
    
    
  private static final int NUM_BUTTONS = 8;
  

  Map<Pair<Integer, Integer>, JButton> buttons;
  GameControllerImpl controller;
  protected Map<Pair<Integer, Integer>, JButton> whitePieces = new HashMap<>();
  protected Map<Pair<Integer, Integer>, JButton> blackPieces = new HashMap<>();
  
    public static int getNumButtons() {
    return NUM_BUTTONS;
}

    public BoardView(Map<Pair<Integer, Integer>, JButton> buttons, GameControllerImpl controller) {
        this.buttons = buttons;
        this.controller = controller;
    }

    abstract void arrangeInitPiecesIcon();
}
