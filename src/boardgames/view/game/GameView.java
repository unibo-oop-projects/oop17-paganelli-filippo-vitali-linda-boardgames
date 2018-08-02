package boardgames.view.game;

import java.util.Optional;

import javax.swing.JButton;

import boardgames.model.board.Box;

/**
 * 
 *
 */
public interface GameView {

    /**
     * 
     */
    void drawGraphics();

    /**
     * @param from
     * @param to
     * @param isEated
     */
    void drawMove(Optional<Box> from, Optional<Box> to);



    /**
     * @param jb
     */
    void lightUpPossibleMoves(JButton jb);

    /**
     * 
     */
    void sendPieceToGraveyard();

    /**
     * 
     */
    void updateWinStatus();

    /**
     * 
     */
    void updatePromotionStatus();

    /**
     * 
     */
    void setTimerPanelVisible();

 

    /**
     * 
     */
    void updateCheckStatus();

}
