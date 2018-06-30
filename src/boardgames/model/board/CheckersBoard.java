package boardgames.model.board;

import java.util.LinkedList;
import java.util.Optional;

import boardgames.model.piece.*;
import boardgames.utility.Colour;

/**
 * inizializzano la scacchiera.
 *
 */
public class CheckersBoard extends Board {

    private final static int CHECKERS_PAWN = 4;
    private final static int FIRST_WHITE_ROW = 0;
    private final static int SECOND_WHITE_ROW = 1;
    private final static int THIRD_WHITE_ROW = 2;
    private final static int FIRST_BLACK_ROW = 7;
    private final static int SECOND_BLACK_ROW = 6;
    private final static int THIRD_BLACK_ROW = 5;  
     
    public CheckersBoard() {
        super();
        for(int x=0; x <= BOARD_SIZE; x++) {
            this.allPiecesOnBoard.add(new LinkedList<Box>() );
            for(int y=0; y <= BOARD_SIZE; y++) {
                this.allPiecesOnBoard.get(x).add(new Box(x,y,Optional.empty()));
            }
        }
    }
   
    public void reset() {
        for( int e=0; e <= CHECKERS_PAWN; e++ ) {
            for( int i=1; i < BOARD_SIZE; i+=2 ) {
                //initialization of first and third white row 
                final CheckersPawn cp0 = new CheckersPawn(this.allPiecesOnBoard.get(i).get(FIRST_WHITE_ROW),Colour.White);
                this.addWhiteStartPiece(cp0);
                this.allPiecesOnBoard.get(i).get(FIRST_WHITE_ROW).setPiece(Optional.of(cp0));            
                final CheckersPawn cp2 = new CheckersPawn(this.allPiecesOnBoard.get(i).get(THIRD_WHITE_ROW),Colour.White);
                this.addWhiteStartPiece(cp2);
                this.allPiecesOnBoard.get(i).get(THIRD_WHITE_ROW).setPiece(Optional.of(cp2));
            }
            for( int c=0; c < BOARD_SIZE; c+=2 ) {
                //initialization of second white raw          
                final CheckersPawn cp1 = new CheckersPawn(this.allPiecesOnBoard.get(c).get(SECOND_WHITE_ROW),Colour.White);
                this.addWhiteStartPiece(cp1);   
                this.allPiecesOnBoard.get(c).get(SECOND_WHITE_ROW).setPiece(Optional.of(cp1));
            }
            for( int d=0; d < BOARD_SIZE; d+=2 ) {
                //initialization of first and third black row
                final CheckersPawn cp7 = new CheckersPawn(this.allPiecesOnBoard.get(d).get(FIRST_BLACK_ROW),Colour.Black);
                this.addBlackStartPiece(cp7);
                this.allPiecesOnBoard.get(d).get(FIRST_BLACK_ROW).setPiece(Optional.of(cp7));
                final CheckersPawn cp5 = new CheckersPawn(this.allPiecesOnBoard.get(d).get(THIRD_BLACK_ROW),Colour.Black);
                this.addBlackStartPiece(cp5);
                this.allPiecesOnBoard.get(d).get(THIRD_BLACK_ROW).setPiece(Optional.of(cp5));               
            }
            for( int b=0; b < BOARD_SIZE; b+=2 ) {
                //initializatiom of second black row
                final CheckersPawn cp6 = new CheckersPawn(this.allPiecesOnBoard.get(b).get(SECOND_BLACK_ROW),Colour.Black);
                this.addBlackStartPiece(cp6);
                this.allPiecesOnBoard.get(b).get(SECOND_BLACK_ROW).setPiece(Optional.of(cp6));
            }
        }     
    }
}