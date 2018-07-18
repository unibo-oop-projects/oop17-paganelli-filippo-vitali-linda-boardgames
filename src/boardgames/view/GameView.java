package boardgames.view;

import javax.swing.JButton;

import boardgames.model.board.Box;

public interface GameView {
    
    void drawGraphics();
    
    
    void drawMove(final Box from, final Box to, final boolean isEated);
    
    
    void setMovement(final JButton b);
    
    void lightUpPossibleMoves(final JButton jb);
    
    void updatePieceStatus();

    void updateCheckStatus();
    

    void updateCheckMateStatus();
    
    void updatePromotionStatus();


}
