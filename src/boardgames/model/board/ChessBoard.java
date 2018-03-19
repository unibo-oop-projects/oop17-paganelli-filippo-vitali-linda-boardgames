package boardgames.model.board;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.Player;

/*
 *  inizializzano la scacchiera.
 *
 */
public class ChessBoard implements Board {

    private final static int BOARD_SIZE = 8;
    private final static int PLAYER_PAWNS = 8;
    private final static int PLAYER_ROOKS = 2;
    private final static int PLAYER_BISHOPS = 2;
    private final static int PLAYER_KNIGHTS = 2;
    private final static int PLAYER_KING = 1;
    private final static int PLAYER_QUEEN = 1;
    
    private Player white;
    private Player black;
    private List<List<Box>> board;
    
    
    
    public ChessBoard (Player white, Player black) {
        this.white = white;
        this.black = black;
        this.board = new LinkedList<>();
        
    }
    
    @Override
    public void reset() {
       

    }

    @Override
    public Box getBox(int x, int y) {
        this.checkBox(x,y);
        return this.board.get(x).get(y);
    }

    @Override
    public List<List<Box>> getAllBoxes() {
        return board;
    }

    @Override
    public boolean checkBox(int x, int y) {
        if(((x < 0) || (x >= BOARD_SIZE)) || ((y < 0) || (y >= BOARD_SIZE))){
            return false;
        }
        return true;
    }

}
