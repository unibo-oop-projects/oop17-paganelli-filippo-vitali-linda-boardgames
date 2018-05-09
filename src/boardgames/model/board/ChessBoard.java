package boardgames.model.board;

import java.util.LinkedList;
import boardgames.model.piece.*;
import boardgames.utility.Colour;


public class ChessBoard extends Board{
 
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
    private final static int WHITE_1ROOK_Y = 2;
    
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
    private final static int BLACK_1KNIGHT_Y = 7;
    
    private final static int BLACK_2KNIGHT_X = 6;
    private final static int BLACK_2KNIGHT_Y = 7;
    
    
    public ChessBoard () {
        super();
        for(int i = 0; i <= BOARD_SIZE; i++) {
            this.allPiecesOnBoard.add(new LinkedList<Box>());
            for(int y = 0; y <= BOARD_SIZE;y++) {
                this.allPiecesOnBoard.get(i).add(new Box(i,y,null));
            }
        }
    }
    
    public void reset() {
        final int y1 = PLAYER_WHITE_PAWNS_ROW;
        final int y2 = PLAYER_BLACK_PAWNS_ROW;
       for(int i = 0; i<PLAYER_PAWNS;i++) {
           /*   Initialization of white player's pawns
            */
           final Pawn pW = new Pawn(this.allPiecesOnBoard.get(i).get(y1),Colour.White);
           this.addWhiteStartPiece(pW);
           this.allPiecesOnBoard.get(i).get(y1).setPiece(pW);
           
           /*   Initialization of black player's pawns
            */
           final Pawn pB = new Pawn(this.allPiecesOnBoard.get(i).get(y2),Colour.Black);
           this.addBlackStartPiece(pB);
           this.allPiecesOnBoard.get(i).get(y2).setPiece(pB);
       }
       
       final King kW = new King(this.allPiecesOnBoard.get(WHITE_KING_X).get(WHITE_KING_Y), Colour.White);
       this.addWhiteStartPiece(kW);
       this.allPiecesOnBoard.get(WHITE_KING_X).get(WHITE_KING_Y).setPiece(kW);
       
       final King kB = new King(this.allPiecesOnBoard.get(BLACK_KING_X).get(BLACK_KING_Y), Colour.Black);
       this.addBlackStartPiece(kB);
       this.allPiecesOnBoard.get(BLACK_KING_X).get(BLACK_KING_Y).setPiece(kB);
       
       final Queen qW = new Queen(this.allPiecesOnBoard.get(WHITE_QUEEN_X).get(WHITE_QUEEN_Y), Colour.White);
       this.addWhiteStartPiece(qW);
       this.allPiecesOnBoard.get(WHITE_QUEEN_X).get(WHITE_QUEEN_Y).setPiece(qW);
       
       final Queen qB = new Queen(this.allPiecesOnBoard.get(BLACK_QUEEN_X).get(BLACK_QUEEN_Y), Colour.Black);
       this.addBlackStartPiece(qB);
       this.allPiecesOnBoard.get(BLACK_QUEEN_X).get(BLACK_QUEEN_Y).setPiece(qB);
       
       final Rook r1W = new Rook(this.allPiecesOnBoard.get(WHITE_1ROOK_X).get(WHITE_1ROOK_Y), Colour.White);
       this.addWhiteStartPiece(r1W);
       this.allPiecesOnBoard.get(WHITE_1ROOK_X).get(WHITE_1ROOK_Y).setPiece(r1W);

       final Rook r2W = new Rook(this.allPiecesOnBoard.get(WHITE_2ROOK_X).get(WHITE_2ROOK_Y), Colour.White);
       this.addWhiteStartPiece(r2W);
       this.allPiecesOnBoard.get(WHITE_2ROOK_X).get(WHITE_2ROOK_Y).setPiece(r2W);
       
       final Rook r1B = new Rook(this.allPiecesOnBoard.get(BLACK_1ROOK_X).get(BLACK_1ROOK_Y), Colour.Black);
       this.addBlackStartPiece(r1B);
       this.allPiecesOnBoard.get(BLACK_1ROOK_X).get(BLACK_1ROOK_Y).setPiece(r1B);
       
       final Rook r2B = new Rook(this.allPiecesOnBoard.get(BLACK_2ROOK_X).get(BLACK_2ROOK_Y), Colour.Black);
       this.addBlackStartPiece(r2B);
       this.allPiecesOnBoard.get(BLACK_2ROOK_X).get(BLACK_2ROOK_Y).setPiece(r2B);
       
       final Bishop b1W = new Bishop(this.allPiecesOnBoard.get(WHITE_1BISHOP_X).get(WHITE_1BISHOP_Y), Colour.White);
       this.addWhiteStartPiece(b1W);
       this.allPiecesOnBoard.get(WHITE_1BISHOP_X).get(WHITE_1BISHOP_Y).setPiece(b1W);

       final Bishop b2W = new Bishop(this.allPiecesOnBoard.get(WHITE_2BISHOP_X).get(WHITE_2BISHOP_Y), Colour.White);
       this.addWhiteStartPiece(b2W);
       this.allPiecesOnBoard.get(WHITE_2BISHOP_X).get(WHITE_2BISHOP_Y).setPiece(b2W);
       
       final Bishop b1B = new Bishop(this.allPiecesOnBoard.get(BLACK_1BISHOP_X).get(BLACK_1BISHOP_Y), Colour.Black);
       this.addBlackStartPiece(b1B);
       this.allPiecesOnBoard.get(BLACK_1BISHOP_X).get(BLACK_1BISHOP_Y).setPiece(b1B);
       
       final Bishop b2B = new Bishop(this.allPiecesOnBoard.get(BLACK_2BISHOP_X).get(BLACK_2BISHOP_Y), Colour.Black);
       this.addBlackStartPiece(b2B);
       this.allPiecesOnBoard.get(BLACK_2BISHOP_X).get(BLACK_2BISHOP_Y).setPiece(b2B);
       
       final Knight k1W = new Knight(this.allPiecesOnBoard.get(WHITE_1KNIGHT_X).get(WHITE_1KNIGHT_Y), Colour.White);
       this.addWhiteStartPiece(k1W);
       this.allPiecesOnBoard.get(WHITE_1KNIGHT_X).get(WHITE_1KNIGHT_Y).setPiece(k1W);

       final Knight k2W = new Knight(this.allPiecesOnBoard.get(WHITE_2KNIGHT_X).get(WHITE_2KNIGHT_Y), Colour.White);
       this.addWhiteStartPiece(k2W);
       this.allPiecesOnBoard.get(WHITE_2KNIGHT_X).get(WHITE_2KNIGHT_Y).setPiece(k2W);
       
       final Knight k1B = new Knight(this.allPiecesOnBoard.get(BLACK_1KNIGHT_X).get(BLACK_1KNIGHT_Y), Colour.Black);
       this.addBlackStartPiece(k1B);
       this.allPiecesOnBoard.get(BLACK_1KNIGHT_X).get(BLACK_1KNIGHT_Y).setPiece(k1B);
       
       final Knight k2B = new Knight(this.allPiecesOnBoard.get(BLACK_2KNIGHT_X).get(BLACK_2KNIGHT_Y), Colour.Black);
       this.addBlackStartPiece(k2B);
       this.allPiecesOnBoard.get(BLACK_2KNIGHT_X).get(BLACK_2KNIGHT_Y).setPiece(k2B);
       
       
    }

    public boolean isCheckMate(final Piece king) {
        
        /*
         *    INSERISCO TUTTE LE POSSIBILI MOSSE DEI PEZZI DELL AVVERSARIO (CIOE' GIOCATORE
         *    CON COLORE OPPOSTO A QUELLO DEL RE PASSATO COME ARGOMENTO)IN UNA LISTA: SE 
         *    QUESTA LISTA CONTIENE TUTTE LE MOSSE DEL RE PASSATO COME ARGOMENTO 
         *    SIGNIFICA CHE E' SCACCO MATTO
         */
        
        return false;
    }

    @Override
    public Piece promotion() {
        return null;
    }
}
