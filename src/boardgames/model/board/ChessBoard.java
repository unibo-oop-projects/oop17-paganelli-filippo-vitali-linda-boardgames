package boardgames.model.board;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.piece.*;
import boardgames.utility.Colour;


public class ChessBoard extends BoardImpl{

  
    private final static int PLAYER_PAWNS = 8;
    
    private final static int PLAYER_WHITE_PAWNS_ROW = 1;
    private final static int PLAYER_BLACK_PAWNS_ROW = 6;
    
    private final static int WHITE_KING_X = 4;
    private final static int WHITE_KING_Y = 0;
    
    private final static int BLACK_KING_X = 4;
    private final static int BLACK_KING_Y = 7;
    
    private final static int WHITE_QUEEN_X = 3;
    private final static int WHITE_QUEEN_Y = 0;
    
    private final static int BLACK_QUEEN_X = 3;
    private final static int BLACK_QUEEN_Y = 7;
    
    private final static int WHITE_1ROOK_X = 0;
    private final static int WHITE_1ROOK_Y = 0;
    
    private final static int WHITE_2ROOK_X = 7;
    private final static int WHITE_2ROOK_Y = 0;
    
    private final static int BLACK_1ROOK_X = 0;
    private final static int BLACK_1ROOK_Y = 7;
    
    private final static int BLACK_2ROOK_X = 7;
    private final static int BLACK_2ROOK_Y = 7;
    
    private final static int WHITE_1BISHOP_X = 2;
    private final static int WHITE_1BISHOP_Y = 0;
    
    private final static int WHITE_2BISHOP_X = 5;
    private final static int WHITE_2BISHOP_Y = 0;
    
    private final static int BLACK_1BISHOP_X = 2;
    private final static int BLACK_1BISHOP_Y = 7;
    
    private final static int BLACK_2BISHOP_X = 5;
    private final static int BLACK_2BISHOP_Y = 7;
    
    private final static int WHITE_1KNIGHT_X = 1;
    private final static int WHITE_1KNIGHT_Y = 0;
    
    private final static int WHITE_2KNIGHT_X = 6;
    private final static int WHITE_2KNIGHT_Y = 0;
    
    private final static int BLACK_1KNIGHT_X = 1;
    private final static int BLACK_1KNIGHT_Y = 0;
    
    private final static int BLACK_2KNIGHT_X = 6;
    private final static int BLACK_2KNIGHT_Y = 0;
    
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
           Pawn pW = new Pawn(this.board.get(i).get(y1),Colour.White);
           this.addWhiteStartPiece(pW);
           this.board.get(i).get(y1).setPiece(pW);
           
           /*   Initialization of black player's pawns
            */
           Pawn pB = new Pawn(this.board.get(i).get(y2),Colour.Black);
           this.addBlackStartPiece(pB);
           this.board.get(i).get(y2).setPiece(pB);
       }
       
       King kW = new King(this.board.get(WHITE_KING_X).get(WHITE_KING_Y), Colour.White);
       this.addWhiteStartPiece(kW);
       this.board.get(WHITE_KING_X).get(WHITE_KING_Y).setPiece(kW);
       
       King kB = new King(this.board.get(BLACK_KING_X).get(BLACK_KING_Y), Colour.White);
       this.addBlackStartPiece(kB);
       this.board.get(BLACK_KING_X).get(BLACK_KING_Y).setPiece(kB);
       
       Queen qW = new Queen(this.board.get(WHITE_QUEEN_X).get(WHITE_QUEEN_Y), Colour.White);
       this.addWhiteStartPiece(qW);
       this.board.get(WHITE_QUEEN_X).get(WHITE_QUEEN_Y).setPiece(qW);
       
       Queen qB = new Queen(this.board.get(BLACK_QUEEN_X).get(BLACK_QUEEN_Y), Colour.White);
       this.addBlackStartPiece(qB);
       this.board.get(BLACK_QUEEN_X).get(BLACK_QUEEN_Y).setPiece(qB);
       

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
