package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.Colour;
import boardgames.view.game.GameView;

public abstract class Game {

    protected final static int UPPER_BOUND = 7;
    protected final static int LOWER_BOUND = 0;
    protected BoardImpl board;
    protected Player whitePlayer;
    protected Player blackPlayer;
    protected final List<GameView> observers;
    private Optional<PieceImpl> lastPieceEated;
    private Optional<PieceImpl> lastPieceMoved;
    protected boolean timed = false;
    private boolean eated = false;
    
    public Game() {
        this.observers = new LinkedList<>();
        this.board = new BoardImpl();
    }
    
    /**
     * @return initialised board of selected game.
     */
    public BoardImpl getBoard() {
        return this.board;
    }
    
    public boolean move(final Colour player, final PieceImpl pieceToMove, final Box newPosition) {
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
                    this.eated = true;
                    return true;
                } else {
                    currentPosition.setPiece(Optional.empty());
                    this.eated = false;
                    return true;
                }
            } else {
                this.eated = false;
                return false;
            }
        }
        this.eated = false;
        return false;
    }

    public void updateMove(final PieceImpl pieceToMove, final Box newPosition) {
        pieceToMove.setBox(Optional.of(newPosition));
        board.getBox(newPosition.getX(), newPosition.getY()).setPiece(Optional.of(pieceToMove));
        this.lastPieceMoved = Optional.of(pieceToMove);
        this.checkWinner(pieceToMove.getColour());
        this.checkPromotion(pieceToMove, newPosition);
    }

    public abstract void checkPromotion(PieceImpl pieceToMove, Box newPosition);

    private void eat(final PieceImpl hungry, final PieceImpl pieceEaten) { 
        this.lastPieceEated = Optional.of(pieceEaten);
        this.getPlayer(pieceEaten.getColour()).getPlayerPieces().remove(pieceEaten);
        if (pieceEaten.getColour().equals(Colour.Black)) {
            this.board.removeBlackPiece(pieceEaten);
        } else {
            this.board.removeWhitePiece(pieceEaten);
        }
    }
    
    public boolean isEated() {
        return this.eated;
    }
   
    public void attach(final GameView gv) {
        this.observers.add(gv);
    }
    
    public void notifyEat() {
        this.observers.forEach(a -> a.sendPieceToGraveyard());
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

    public abstract void promotion(Colour player, String pieceUpgraded);
    
    // ritorna true se il giocatore passato ha vinto, altrimenti false
    public abstract boolean checkWinner(Colour player);

    public PieceImpl getLastPieceEated() {
        return this.lastPieceEated.get();
    }
    
    public PieceImpl getLastPieceMoved() {
        return this.lastPieceMoved.get();
    }
}
