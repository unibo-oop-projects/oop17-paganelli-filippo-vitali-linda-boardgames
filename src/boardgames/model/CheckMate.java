package boardgames.model;

import java.util.List;
import boardgames.model.board.Box;
import boardgames.model.piece.King;

public interface CheckMate {

    // ritorna true se il re è in scacco e quindi è obbligato a 
    // fare la mossa per liberarsi dallo scacco, altrimenti false
    public boolean isCheck();
    
    // ritorna true se il re è in scacco matto, quindi il giocatore 
    // avversario ha vinto. Altrimenti false
    public boolean isCheckMate();
    
    // ritorna la lista di mosse che il re può(deve) fare per liberarsi dallo scacco
    public List<Box> movement();
    
    // ritorna il re su cui si sta controllando la situazione di scacco
    public King getKing();
    
}
