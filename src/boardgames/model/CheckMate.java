package boardgames.model;

import java.util.List;

import boardgames.model.board.Box;
import boardgames.model.piece.King;
import boardgames.view.GameViewImpl;

public interface CheckMate {

    // ritorna true se il re è in scacco e quindi è obbligato a 
    // fare la mossa per liberarsi dallo scacco, altrimenti false
    public boolean isCheck();
    
    // ritorna true se il re è in scacco matto, quindi il giocatore 
    // avversario ha vinto. Altrimenti false
    public boolean isCheckMate();
    
    // ritorna le mosse che il re può fare per liberarsi dallo scacco
    public List<Box> movement();
    
    // ritorna il re su cui si sta controllando la situazione di scacco
    public King getKing();
    
    public void attach(final GameViewImpl gv);
    
    public void notifyCheckMate();
    
    public void notifyCheck();
}
