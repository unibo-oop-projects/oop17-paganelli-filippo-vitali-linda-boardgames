package boardgames.model;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import boardgames.model.board.Box;
import boardgames.model.board.CheckersBoard;
import boardgames.model.piece.Dama;
import boardgames.model.piece.CheckersPawn;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.AllCheckersPieces;
import boardgames.utility.Colour;
import boardgames.utility.Pair;
import boardgames.utility.PairImpl;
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
        this.getBoard().setBoardType(new CheckersBoard());
        this.getBoard().reset();
        this.whitePlayer = new PlayerImpl(Colour.White, this.getBoard());
        this.blackPlayer = new PlayerImpl(Colour.Black, this.getBoard());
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

    public boolean checkWinner(final Colour player) {
        // final BoardImpl b = new BoardImpl();
        //
        // if (player == Colour.Black) {
        // if (b.getWhitePieces().toString() == null) {
        // return true;
        // }
        // } else {
        // if (b.getBlackPieces().toString() == null)
        // return true;
        // }
        return false;
    }

    public void promotion(final Colour player, final String pieceUpgraded) {
        final Box box = this.getLastPieceMoved().getBox();
        final PieceImpl impl = new PieceImpl(box, player);
        box.setPiece(Optional.of(impl));

        impl.setPieceType(new Dama());

        this.getPlayer(player).getPlayerPieces().remove(this.getLastPieceMoved());
        this.getPlayer(player).getPlayerPieces().add(impl);

        if (player == Colour.White) {
            this.getBoard().removeWhitePiece(this.getLastPieceMoved());
            this.getBoard().addWhitePiece(impl);
            this.setLastPieceMoved(Optional.of(impl));
        } else {
            if (player == Colour.Black) {
                this.getBoard().removeBlackPiece(this.getLastPieceMoved());
                this.getBoard().addBlackPiece(impl);
                this.setLastPieceMoved(Optional.of(impl));
            }
        }
    }

    @Override
    public void attach(final GameView gv) {
        this.observers.add(gv);
    }

    @Override
    public boolean checkEat(final Box newPosition, final PieceImpl pieceToMove) {
        CheckersPawn piece = (CheckersPawn) pieceToMove.getPieceType().get();
        if (piece.getPossibleEated().isEmpty()) {
            return false;
        } else {
            piece.getPossibleEated().forEach(a -> {
                this.eat(pieceToMove, a);
            });
            return true;
        }
    }
    
    public void eat(final PieceImpl hungry, final PieceImpl pieceEaten) { 
        this.lastPieceEated.add(pieceEaten);
        this.getPlayer(pieceEaten.getColour()).getPlayerPieces().remove(pieceEaten);
        if (pieceEaten.getColour().equals(Colour.Black)) {
            this.board.removeBlackPiece(pieceEaten);
            this.board.getBox(pieceEaten.getBox().getX(), pieceEaten.getBox().getY()).setPiece(Optional.empty());;
        } else {
            this.board.removeWhitePiece(pieceEaten);
            this.board.getBox(pieceEaten.getBox().getX(), pieceEaten.getBox().getY()).setPiece(Optional.empty());
        }
    }
    

    @Override
    public Pair<Optional<PieceImpl>, List<Box>> getMustMoves(Colour player) {
        return new PairImpl<Optional<PieceImpl>, List<Box>>(Optional.empty(), Collections.emptyList());
    }
}
