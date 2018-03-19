package boardgames.model.board;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.Player;
import boardgames.model.piece.Pawn;
import boardgames.utility.Colour;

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
    
    private final static int PLAYER_WHITE_PAWNS_ROW = 1;
    private final static int PLAYER_BLACK_PAWNS_ROW = 6;
    
    
    private Player white;
    private Player black;
    private List<List<Box>> board;
    
    
    
    public ChessBoard (Player white, Player black) {
        this.white = white;
        this.black = black;
        this.board = new LinkedList<>();
        for(int i = 0; i < BOARD_SIZE; i++) {
            this.board.add(new LinkedList<Box>());
            for(int y = 0; y < BOARD_SIZE;y++) {
                this.board.get(i).add(new Box(i,y,null));
            }
        }
        
    }
    
    @Override
    public void reset() {
       for(int i = 0, y1 = PLAYER_WHITE_PAWNS_ROW, y2 = PLAYER_BLACK_PAWNS_ROW; i<PLAYER_PAWNS;i++) {
           /*   Initialization of white player's pawns
            */
           Pawn pW = new Pawn(this.board.get(y1).get(i),Colour.White);
           white.addPiece(pW);
           this.board.get(y1).get(i).setPiece(pW);
           
           /*   Initialization of black player's pawns
            */
           Pawn pB = new Pawn(this.board.get(y2).get(i),Colour.Black);
           black.addPiece(pB);
           this.board.get(y2).get(i).setPiece(pB);
           
       }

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
