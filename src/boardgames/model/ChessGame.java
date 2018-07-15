package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

public class ChessGame extends Game {

    private final static int WHITE_KING_X = 4;
    private final static int WHITE_KING_Y = 0; 
    private final static int BLACK_KING_X = 4;
    private final static int BLACK_KING_Y = 7;  
    private final CheckMateImpl kingW;
    private final CheckMateImpl kingB;

    public ChessGame(final boolean isTimed) {
        this.board = new ChessBoard();
        this.timed = isTimed;
        this.board.reset();
        this.whiteGraveyard = new LinkedList<>();
        this.blackGraveyard = new LinkedList<>();
        this.whitePlayer = new PlayerImpl(Colour.White, board);
        this.blackPlayer = new PlayerImpl(Colour.Black, board);
        this.kingW = new CheckMateImpl(this, this.board.getBox(WHITE_KING_X, WHITE_KING_Y).getPiece().get(), this.whitePlayer);
        this.kingB = new CheckMateImpl(this, this.board.getBox(BLACK_KING_X, BLACK_KING_Y).getPiece().get(), this.blackPlayer);
    }

    public boolean move(final Colour player, final Piece pieceToMove, final Box newPosition) {

        final Box currentPosition = pieceToMove.getBox();
        //controllo se il giocatore possiede il pezzo passato
        if (this.getPlayer(player).getPlayerPieces().contains(pieceToMove)) {
            //controllo se il pezzo può spostarsi nella nuova posizione indicata
            if(pieceToMove.possibleMoves(board).contains(newPosition)) {
                //se è presente un pezzo avversario lo mangia e si sposta
                if((!newPosition.isEmpty()) && (newPosition.getPiece().get().getColour() != pieceToMove.getColour())) {
                    this.eat(pieceToMove,newPosition.getPiece().get());                    
                } else {
                    //se no si sposta
                    pieceToMove.setBox(newPosition);
                    board.getBox(newPosition.getX(), newPosition.getY()).setPiece(Optional.of(pieceToMove));
                    //aggiorno il box precedente del pezzo spostato
                    currentPosition.setPiece(Optional.empty());
                    this.eated = false;
                    return true;
                }
                //aggiorno il box precedente del pezzo spostato
                currentPosition.setPiece(Optional.empty());
                return true;
            } else {
                return false;
            }
        }       
        return false;
    }


    public void eat(final Piece hungry,final Piece pieceEaten) { 
        if(pieceEaten.getColour() == Colour.Black) {
            //se il pezzo da mangiare è nero va aggiunto nel cimitero bianco
            this.whiteGraveyard.add(pieceEaten.getName());
        } else {
            this.blackGraveyard.add(pieceEaten.getName());
        }
        
        // il pezzo affamato si sposta sul pezzo avversario mangiandolo
        hungry.setBox(pieceEaten.getBox());
        // aggiorno il box
        pieceEaten.getBox().setPiece(Optional.of(hungry));
        // elimino il pezzo mangiato
        this.getPlayer(pieceEaten.getColour()).getPlayerPieces().remove(pieceEaten);
        this.eated = true;
    }

    @Override
    public boolean isWinner(Colour player) {
        if(player == Colour.White) {
            if(this.kingB.isCheckMate()) {
                return true;
            } else {
                return false;
            }
        } else {
            if(this.kingW.isCheckMate()) {
                return true;
            } else {
                return false;
            }
            
        }
    }
    
    


}

