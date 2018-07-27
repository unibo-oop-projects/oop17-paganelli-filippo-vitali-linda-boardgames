package boardgames.model;

import java.util.Optional;

import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.model.board.CheckersBoard;
import boardgames.model.piece.Dama;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.AllCheckersPieces;
import boardgames.utility.Colour;
import boardgames.view.game.GameView;

/**
 * Class that manages Checkers game.
 *
 */
public class CheckersGame extends GameImpl {
    /**
     * Constructor of the class.
     *
     */
    public CheckersGame() {
        super();
        this.board.setBoardType(new CheckersBoard());
        this.board.reset();
        this.whitePlayer = new PlayerImpl(Colour.White, board);
        this.blackPlayer = new PlayerImpl(Colour.Black, board);
    }

    /*
     * esegue la promozione del pezzo passato, che dovrà essere un pedone, schacchi
     * : tramite view viene indicato il nuovo pezzo che prenderà il suo posto fra
     * regina, torre, alfiere, cavallo >> viene visualizzato menù nella view con le
     * opzioni (checkbox) dama: il pedone diventa automaticamente un damone
     */

    public void checkPromotion(final PieceImpl pieceToMove, final Box newPosition) {
        if (pieceToMove.getName().equals(AllCheckersPieces.Pawn.toString())) {
            if (pieceToMove.getColour() == Colour.Black && newPosition.getY() == LOWER_BOUND) {
                this.notifyPromotion();
            } else if (pieceToMove.getColour() == Colour.White && newPosition.getY() == UPPER_BOUND) {
                this.notifyPromotion();
            }
        }
    }

    @Override
    public boolean checkWinner(final Colour player) {
        return false;
    }

    public void promotion(final Colour player, final String pieceUpgraded) {
        final Box box = this.getLastPieceMoved().getBox();
        final PieceImpl impl = new PieceImpl(box, player);
        box.setPiece(Optional.of(impl));
        if (pieceUpgraded == "Pawn") {
            impl.setPieceType(new Dama());
        }
        this.getPlayer(player).getPlayerPieces().remove(this.getLastPieceMoved());
        this.getPlayer(player).getPlayerPieces().add(impl);
        
        if(player.equals(Colour.White)) {
            this.board.removeWhitePiece(this.getLastPieceMoved());
            this.board.addWhitePiece(this.getLastPieceMoved());
        } else {
            this.board.removeBlackPiece(this.getLastPieceMoved());
            this.board.addBlackPiece(this.getLastPieceMoved());
        }
    }

    @Override
    public void attach(final GameView gv) {
        this.observers.add(gv);
    }

    @Override
    public boolean checkEat(final Box newPosition, final PieceImpl pieceToMove) {
        final BoardImpl bi = new BoardImpl();
        final int x = newPosition.getX();
        final int y = newPosition.getY();

        if ((!newPosition.isEmpty())
                && (newPosition.getPiece().get().getColour() != pieceToMove.getColour())) {
            this.eat(pieceToMove, newPosition.getPiece().get());
            return true;
        } else {
            return false;
        }
    }
}
