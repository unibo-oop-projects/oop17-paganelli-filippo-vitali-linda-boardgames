package boardgames.model;

import boardgames.model.board.Box;
import boardgames.model.piece.King;
import boardgames.view.GameView;

public interface CheckMate {

    // ritorna true se il re è in scacco e quindi è obbligato a 
    // fare la mossa per liberarsi dallo scacco, altrimenti false
    public boolean isCheck();
    
    // ritorna true se il re è in scacco matto, quindi il giocatore 
    // avversario ha vinto. Altrimenti false
    public boolean isCheckMate();
    
    // ritorna la mossa che il re deve fare per liberarsi dallo scacco
    public Box movement();
    
    // ritorna il re su cui si sta controllando la situazione di scacco
    public King getKing();
    
    public void attach(final GameView gv);
    
    public void notifyCheckMate();
    
    public void notifyCheck();
}
