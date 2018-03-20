package boardgames.model.board;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.piece.Pawn;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;


public class ChessBoard extends BoardImpl{

  
    private final static int PLAYER_PAWNS = 8;
    private final static int PLAYER_ROOKS = 2;
    private final static int PLAYER_BISHOPS = 2;
    private final static int PLAYER_KNIGHTS = 2;
    private final static int PLAYER_KING = 1;
    private final static int PLAYER_QUEEN = 1;
    
    private final static int PLAYER_WHITE_PAWNS_ROW = 1;
    private final static int PLAYER_BLACK_PAWNS_ROW = 6;
    
    private List<List<Box>> board = this.getAllBoxes();
    
    public ChessBoard () {
        this.board = new LinkedList<>();
        for(int i = 0; i < BOARD_SIZE; i++) {
            this.board.add(new LinkedList<Box>());
            for(int y = 0; y < BOARD_SIZE;y++) {
                this.board.get(i).add(new Box(i,y,null));
            }
        }
    }
    
    public void reset() {
       for(int i = 0, y1 = PLAYER_WHITE_PAWNS_ROW, y2 = PLAYER_BLACK_PAWNS_ROW; i<PLAYER_PAWNS;i++) {
           /*   Initialization of white player's pawns
            */
           Pawn pW = new Pawn(this.board.get(y1).get(i),Colour.White);
           this.addWhiteStartPiece(pW);
           this.board.get(y1).get(i).setPiece(pW);
           
           /*   Initialization of black player's pawns
            */
           Pawn pB = new Pawn(this.board.get(y2).get(i),Colour.Black);
           this.addBlackStartPiece(pB);
           this.board.get(y2).get(i).setPiece(pB);
           
       }

    }

    public boolean isCheckMate() {
        return false;
    }

    @Override
    public Piece promotion() {
        // TODO Auto-generated method stub
        return null;
    }
}
