package boardgames.model;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

public class ChessGame implements Game {

    private final Board cb;
    private final Player whitePlayer;
    private final Player blackPlayer;
    private final List<String> whiteGraveyard;
    private final List<String> blackGraveyard;
    private Colour gameTurn;
    
    public ChessGame() {
        this.cb = new ChessBoard();
        this.cb.reset();
        this.whiteGraveyard = new LinkedList<>();
        this.blackGraveyard = new LinkedList<>();
        this.whitePlayer = new PlayerImpl(Colour.White, cb);
        this.blackPlayer = new PlayerImpl(Colour.Black, cb);
        this.gameTurn = Colour.White;
    }
    
    @Override
    public Board getBoard() {
        return this.cb;
    }

    @Override
    public Colour getGameTurn() {
        return this.gameTurn;
    }

    public void setGameTurn(final Colour turn) {
        if(this.gameTurn != turn) {
            this.gameTurn = turn;
        }
    }
    
    public void promotion(final Colour player, final Piece toUpgrade, final Piece upgraded) {
        this.getPlayer(player).promotion(toUpgrade, upgraded);
    }

    
    public void move(final Colour player, final Piece pieceToMove, final Box newPosition) {
        //controllo se è il turno del giocatore passato
        if(player == this.gameTurn) {
            final Box currentPosition = pieceToMove.getBox();
            //controllo se il giocatore possiede il pezzo passato
            if (this.getPlayer(player).getPlayerPieces().contains(pieceToMove)) {
                //controllo se nella nuova posizione è presente un pezzo avversario
                if(pieceToMove.possibleMoves(cb).contains(newPosition)) {
                    //se si mangia e si sposta
                    if(newPosition.getPiece().getColour() != pieceToMove.getColour()) {
                        this.eat(pieceToMove,newPosition.getPiece());
                    } else {
                        //se no si sposta
                        pieceToMove.setBox(newPosition);
                        cb.getBox(newPosition.getX(), newPosition.getY()).setPiece(pieceToMove);
                    }
                    //aggiorno il box precedente del pezzo spostato
                    currentPosition.setPiece(null);
                }
            }
        }
    }
    
    public void eat(final Piece hungry,Piece pieceEaten) { 
        if(pieceEaten.getColour() == Colour.Black) {
            //se il pezzo da mangiare è nero va aggiunto nel cimitero bianco
            this.whiteGraveyard.add(pieceEaten.getName());
        } else {
            this.blackGraveyard.add(pieceEaten.getName());
        }
        
        // il pezzo affamato si sposta sul pezzo avversario mangiandolo
        hungry.setBox(pieceEaten.getBox());
        // aggiorno il box
        pieceEaten.getBox().setPiece(hungry);
        // elimino il pezzo mangiato
        this.getPlayer(pieceEaten.getColour()).getPlayerPieces().remove(pieceEaten);
        
    }
    
    
    public Player getPlayer(final Colour colourOfPlayer) {
        if(colourOfPlayer == Colour.Black) {
            return this.blackPlayer;
        } else {
            return this.whitePlayer;
        }
    }
    
}

