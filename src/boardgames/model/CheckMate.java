package boardgames.model;

import java.util.List;
import java.util.Optional;

import boardgames.model.board.Box;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.Pair;
import boardgames.view.game.GameView;

public interface CheckMate {

    /**
     * @param lastPieceMoved is the last piece moved which put the king in check
     * @return true if the king is in checkmate or check, otherwise false.
     */
    boolean isCheckMate(PieceImpl lastPieceMoved);
    
    /**
     * @return the possible moves that the king or an other piece can do in case of check to remove it, 
     * otherwise a Pair containing an empty Optional and an empty list
     */
    Pair<Optional<PieceImpl>,List<Box>> getMustMovements();

    /**
     * @return the king on which there is checking the check state
     */
    PieceImpl getKing();
    
    /**
     * Inserts a GameView in the observer list.
     * @param gv GameView to be notified in case of an event
     */
    void attach(GameView gv);
    
    /**
     * It notifies all observers in case of checkmate.
     */
    void notifyCheckMate();
    
    /**
     * It notifies all observers in case of check.
     */
    void notifyCheck();
}
