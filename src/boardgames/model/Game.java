package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.utility.AllChessPieces;
import boardgames.utility.Colour;
import boardgames.view.GameView;
import boardgames.view.GameViewImpl;

public abstract class Game {

    protected Board board;
    protected Player whitePlayer;
    protected Player blackPlayer;
    protected List<GameView> observers;
    protected List<String> whiteGraveyard;
    protected List<String> blackGraveyard;
    protected boolean timed;
    protected boolean eated;
    
    /**
     * @return initialised board of selected game.
     */
    public Board getBoard() {
        return this.board;
    }
    
    public boolean move(final Colour player, final Piece pieceToMove, final Box newPosition) {
        final Box currentPosition = pieceToMove.getBox();
        //controllo se il giocatore possiede il pezzo passato
        if (this.getPlayer(player).getPlayerPieces().contains(pieceToMove)) {
            //controllo se il pezzo può spostarsi nella nuova posizione indicata
            if (pieceToMove.possibleMoves(board).contains(newPosition)) {
                //se è presente un pezzo avversario lo mangia e si sposta
                if ((!newPosition.isEmpty()) && (newPosition.getPiece().get().getColour() != pieceToMove.getColour())) {
                    this.eat(pieceToMove, newPosition.getPiece().get());
                    this.notifyEat();
                    //aggiorno il box precedente del pezzo spostato
                    currentPosition.setPiece(Optional.empty());
                    return true;
                } else {
                    currentPosition.setPiece(Optional.empty());
                    this.eated = false;
                    return true;
                }
            } else {
                return false;
            }
        }       
        return false;
    }
    
    public void updateMove(final Piece pieceToMove, final Box newPosition) {
        pieceToMove.setBox(newPosition);
        board.getBox(newPosition.getX(), newPosition.getY()).setPiece(Optional.of(pieceToMove));
        this.checkPromotion(pieceToMove, newPosition);
    }

    private void checkPromotion(final Piece pieceToMove, final Box newPosition) {
        if (pieceToMove.getName().equals(AllChessPieces.Pawn.toString())) {
            this.notifyPromotion();
        }
    }

    private void eat(final Piece hungry, final Piece pieceEaten) { 
        if (pieceEaten.getColour() == Colour.Black) {
            //se il pezzo da mangiare è nero va aggiunto nel cimitero bianco
            this.whiteGraveyard.add(pieceEaten.getName());
        } else {
            this.blackGraveyard.add(pieceEaten.getName());
        }
        this.getPlayer(pieceEaten.getColour()).getPlayerPieces().remove(pieceEaten);
        this.eated = true;
        
    }

    public void notifyEat() {
        this.observers.forEach(a -> a.updatePieceStatus());
    }
    
    public void notifyPromotion() {
        this.observers.forEach(a -> a.updatePromotionStatus());
    }

    public Player getPlayer(final Colour colourOfPlayer) {
        if (colourOfPlayer == Colour.Black) {
            return this.blackPlayer;
        } else {
            return this.whitePlayer;
        }
    }

    public boolean promotion(final Colour player, final Piece toUpgrade, final Piece upgraded) {      
        // se tutte due i pezzi indicati hanno lo stesso colore del giocatore effettuo la promozione
        if (toUpgrade.getColour() == player && upgraded.getColour() == player) {
            toUpgrade.getBox().setPiece(Optional.of(upgraded));
            upgraded.setBox(toUpgrade.getBox());
            this.getPlayer(player).getPlayerPieces().remove(toUpgrade);
            this.getPlayer(player).getPlayerPieces().add(upgraded);
            return true;
        }  else {
            return false;
        }
    }

    // ritorna true se il giocatore passato ha vinto, altrimenti false
    public abstract boolean isWinner(final Colour player);
    
    public boolean isEated() {
        return this.eated;
    }

    public List<String> getWhiteGraveyard() {
        return this.whiteGraveyard;
    }
    
    public List<String> getBlackGraveyard() {
        return this.blackGraveyard;
    }
    
    public void attach(final GameView gv) {
        this.observers.add(gv);
    }
}
