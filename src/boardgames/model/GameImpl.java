package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.Colour;
import boardgames.view.game.GameView;

public abstract class GameImpl implements Game {
    
    protected static final int UPPER_BOUND = 7;
    protected static final int LOWER_BOUND = 0;
    private BoardImpl board;
    private Player whitePlayer;
    private Player blackPlayer;
    protected final List<GameView> observers;
    protected List<PieceImpl> lastPieceEated;
    private Optional<PieceImpl> lastPieceMoved;

    public GameImpl() {
        this.lastPieceEated = new LinkedList<>();
        this.observers = new LinkedList<>();
        this.board = new BoardImpl();
    }

    public BoardImpl getBoard() {
        return this.board;
    }
    
    public boolean move(final Colour player, final PieceImpl pieceToMove, final Optional<Box> newPosition) {
        final Box currentPosition = pieceToMove.getBox().get();
        this.lastPieceEated.clear();
        //controllo se il giocatore possiede il pezzo passato
        if (this.getPlayer(player).getPlayerPieces().contains(pieceToMove)) {
            //controllo se il pezzo può spostarsi nella nuova posizione indicata
            if (this.checkMove(newPosition.get(), pieceToMove)) {
                //se è presente un pezzo avversario lo mangia e si sposta
              if (this.checkEat(newPosition.get(), pieceToMove)) {
                    this.notifyEat();
                    //aggiorno il box precedente del pezzo spostato
                    currentPosition.setPiece(Optional.empty());
                    return true;
                } else {
                    currentPosition.setPiece(Optional.empty());
                    return true;
                }
            } else {
                return false;
            }
        }
        return false;
    }

    /**
     * Checks if pieceToMove can move in newPosition.
     * @param newPosition the Box indicating the move of pieceToMove
     * @param pieceToMove the Piece that has to be moved
     * @return true if pieceToMove can moves in newPosition, otherwise false
     */
    public abstract boolean checkMove(final Box newPosition, final PieceImpl pieceToMove);
    
    public void updateMove(final PieceImpl pieceToMove, final Optional<Box> newPosition) {
        pieceToMove.setBox(newPosition);
        board.getBox(newPosition.get().getX(), newPosition.get().getY()).get().setPiece(Optional.of(pieceToMove));
        this.lastPieceMoved = Optional.of(pieceToMove);
        this.checkWinner(pieceToMove.getColour());
        this.checkPromotion(pieceToMove, newPosition.get());
    }

    /**
     * Establishes and verifies the conditions for the promotion
     * @param pieceToMove the Piece that has to be promoted
     * @param newPosition the Box indicating the move of pieceToMove
     */
    public abstract void checkPromotion(final PieceImpl pieceToMove, final Box newPosition);

    /**
     * Establishes and verifies the conditions for eat pieces
     * @param newPosition the Box indicating the move of pieceToMove
     * @param pieceToMove the Piece that has to be moved in newPosition
     * @return true if pieceToMove must eat a Piece, otherwise false
     */
    public abstract boolean checkEat(final Box newPosition, final PieceImpl pieceToMove);
    
    public void eat(final PieceImpl hungry, final PieceImpl pieceEaten) { 
        this.lastPieceEated.add(pieceEaten);
        this.getPlayer(pieceEaten.getColour()).getPlayerPieces().remove(pieceEaten);
        if (pieceEaten.getColour().equals(Colour.Black)) {
            this.board.removeBlackPiece(pieceEaten);
        } else {
            this.board.removeWhitePiece(pieceEaten);
        }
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
    
    public void notifyConsole(final String arg) {
        this.observers.forEach(a -> a.updateConsole(arg));
    }

    public Player getPlayer(final Colour colourOfPlayer) {
        if (colourOfPlayer.equals(Colour.Black)) {
            return this.blackPlayer;
        } else {
            return this.whitePlayer;
        }
    }

    public void setPlayer(final Colour colourOfPlayer, final Player player) {
        if (player.getColour().equals(colourOfPlayer)) {
            if (colourOfPlayer.equals(Colour.White)) {
                this.whitePlayer = player;
            } else {
                this.blackPlayer = player;
            }
        } else {
            throw new IllegalArgumentException();
        }
    }
    
    /**
     * Update the last Piece moved in the piece indicated by pieceUpgraded.
     * @param player the Colour of the Player that has to do promotion
     * @param pieceUpgraded the name of the new Piece upgraded
     */
    public abstract void promotion(final Colour player, final String pieceUpgraded);

    /**
     * @param player the Color of the Player on which we are controlling the winnings.
     * @return true if the indicated player is the winner, otherwise false
     */
    public abstract boolean checkWinner(final Colour player);

    public List<PieceImpl> getLastPieceEated() {
        return this.lastPieceEated;
    }
    
    public PieceImpl getLastPieceMoved() {
        return this.lastPieceMoved.get();
    }
    
    public void setLastPieceEated(final PieceImpl lastPieceEated) {
        this.lastPieceEated.add(lastPieceEated);
    }
    
    public void setLastPieceMoved(final Optional<PieceImpl> lastPieceMoved) {
        this.lastPieceMoved = lastPieceMoved;
    }
}
