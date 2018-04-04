package boardgames.model.board;

import java.util.LinkedList;
import java.util.List;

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
    
    private final static int WHITE_2KNIGHT_X = 4;
    private final static int WHITE_2KNIGHT_Y = 4;
    
    private final static int BLACK_1KNIGHT_X = 1;
    private final static int BLACK_1KNIGHT_Y = 7;
    
    private final static int BLACK_2KNIGHT_X = 6;
    private final static int BLACK_2KNIGHT_Y = 7;
    
    
    public ChessBoard () {
        this.board = new LinkedList<>();
        for(int i = 0; i <= BOARD_SIZE; i++) {
            this.board.add(new LinkedList<Box>());
            for(int y = 0; y <= BOARD_SIZE;y++) {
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
       
       King kB = new King(this.board.get(BLACK_KING_X).get(BLACK_KING_Y), Colour.Black);
       this.addBlackStartPiece(kB);
       this.board.get(BLACK_KING_X).get(BLACK_KING_Y).setPiece(kB);
       
       Queen qW = new Queen(this.board.get(WHITE_QUEEN_X).get(WHITE_QUEEN_Y), Colour.White);
       this.addWhiteStartPiece(qW);
       this.board.get(WHITE_QUEEN_X).get(WHITE_QUEEN_Y).setPiece(qW);
       
       Queen qB = new Queen(this.board.get(BLACK_QUEEN_X).get(BLACK_QUEEN_Y), Colour.Black);
       this.addBlackStartPiece(qB);
       this.board.get(BLACK_QUEEN_X).get(BLACK_QUEEN_Y).setPiece(qB);
       
       Rook r1W = new Rook(this.board.get(WHITE_1ROOK_X).get(WHITE_1ROOK_Y), Colour.White);
       this.addWhiteStartPiece(r1W);
       this.board.get(WHITE_1ROOK_X).get(WHITE_1ROOK_Y).setPiece(r1W);

       Rook r2W = new Rook(this.board.get(WHITE_2ROOK_X).get(WHITE_2ROOK_Y), Colour.White);
       this.addWhiteStartPiece(r2W);
       this.board.get(WHITE_2ROOK_X).get(WHITE_2ROOK_Y).setPiece(r2W);
       
       Rook r1B = new Rook(this.board.get(BLACK_1ROOK_X).get(BLACK_1ROOK_Y), Colour.Black);
       this.addBlackStartPiece(r1B);
       this.board.get(BLACK_1ROOK_X).get(BLACK_1ROOK_Y).setPiece(r1B);
       
       Rook r2B = new Rook(this.board.get(BLACK_2ROOK_X).get(BLACK_2ROOK_Y), Colour.Black);
       this.addBlackStartPiece(r2B);
       this.board.get(BLACK_2ROOK_X).get(BLACK_2ROOK_Y).setPiece(r2B);
       
       Bishop b1W = new Bishop(this.board.get(WHITE_1BISHOP_X).get(WHITE_1BISHOP_Y), Colour.White);
       this.addWhiteStartPiece(b1W);
       this.board.get(WHITE_1BISHOP_X).get(WHITE_1BISHOP_Y).setPiece(b1W);

       Bishop b2W = new Bishop(this.board.get(WHITE_2BISHOP_X).get(WHITE_2BISHOP_Y), Colour.White);
       this.addWhiteStartPiece(b2W);
       this.board.get(WHITE_2BISHOP_X).get(WHITE_2BISHOP_Y).setPiece(b2W);
       
       Bishop b1B = new Bishop(this.board.get(BLACK_1BISHOP_X).get(BLACK_1BISHOP_Y), Colour.Black);
       this.addBlackStartPiece(b1B);
       this.board.get(BLACK_1BISHOP_X).get(BLACK_1BISHOP_Y).setPiece(b1B);
       
       Bishop b2B = new Bishop(this.board.get(BLACK_2BISHOP_X).get(BLACK_2BISHOP_Y), Colour.Black);
       this.addBlackStartPiece(b2B);
       this.board.get(BLACK_2BISHOP_X).get(BLACK_2BISHOP_Y).setPiece(b2B);
       
       Knight k1W = new Knight(this.board.get(WHITE_1KNIGHT_X).get(WHITE_1KNIGHT_Y), Colour.White);
       this.addWhiteStartPiece(k1W);
       this.board.get(WHITE_1KNIGHT_X).get(WHITE_1KNIGHT_Y).setPiece(k1W);

       Knight k2W = new Knight(this.board.get(WHITE_2KNIGHT_X).get(WHITE_2KNIGHT_Y), Colour.White);
       this.addWhiteStartPiece(k2W);
       this.board.get(WHITE_2KNIGHT_X).get(WHITE_2KNIGHT_Y).setPiece(k2W);
       
       Knight k1B = new Knight(this.board.get(BLACK_1KNIGHT_X).get(BLACK_1KNIGHT_Y), Colour.Black);
       this.addBlackStartPiece(k1B);
       this.board.get(BLACK_1KNIGHT_X).get(BLACK_1KNIGHT_Y).setPiece(k1B);
       
       Knight k2B = new Knight(this.board.get(BLACK_2KNIGHT_X).get(BLACK_2KNIGHT_Y), Colour.Black);
       this.addBlackStartPiece(k2B);
       this.board.get(BLACK_2KNIGHT_X).get(BLACK_2KNIGHT_Y).setPiece(k2B);
       
       
    }

    public boolean isCheckMate(Piece King) {
        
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
        // TODO Auto-generated method stub
        return null;
    }
}
