package boardgames.model;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import boardgames.model.board.Board;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.model.board.CheckersBoard;
import boardgames.model.piece.Dama;
import boardgames.model.piece.Piece;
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
        this.setPlayer(Colour.White, new PlayerImpl(Colour.White, this.getBoard()));
        this.setPlayer(Colour.Black, new PlayerImpl(Colour.Black, this.getBoard()));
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
        if (player.equals(Colour.White)) {
            if (this.getPlayer(Colour.Black).getPlayerPieces().isEmpty()) {
                return true;
                } 
            } else if (this.getPlayer(player).getPlayerPieces().isEmpty()) {
                return true;
        }
        return false;      
    }

    public void promotion(final Colour player, final String pieceUpgraded) {
        final Box box = this.getLastPieceMoved().get().getBox().get();
        final PieceImpl impl = new PieceImpl(box, player);
        box.setPiece(Optional.of(impl));

        impl.setPieceType(new Dama());

        this.getPlayer(player).getPlayerPieces().remove(this.getLastPieceMoved().get());
        this.getPlayer(player).getPlayerPieces().add(impl);
        System.out.println(this.getPlayer(player).getPlayerPieces());

        if (player == Colour.White) {
            this.getBoard().removeWhitePiece(this.getLastPieceMoved().get());
            this.getBoard().addWhitePiece(impl);
            this.setLastPieceMoved(Optional.of(impl));
        } else {
            if (player == Colour.Black) {
                this.getBoard().removeBlackPiece(this.getLastPieceMoved().get());
                this.getBoard().addBlackPiece(impl);
                this.setLastPieceMoved(Optional.of(impl));
            }
        }
    }

//    @Override
//    public void attach(final GameView gv) {
//        super.attach(gv);
//    }

    @Override
    public boolean checkEat(final Box newPosition, final PieceImpl pieceToMove) {
        if (pieceToMove.getName().equals(AllCheckersPieces.Pawn.toString())) {
            return this.checkEatCheckersPawn(newPosition, pieceToMove);
        } else {
            return this.checkEatDama(newPosition, pieceToMove);
        }
    }

    public void eat(final PieceImpl hungry, final PieceImpl pieceEaten) {
        //this.getLastPieceEated().clear();
        this.getLastPieceEated().add(pieceEaten);
        this.getPlayer( pieceEaten.getColour()).getPlayerPieces().remove(pieceEaten);
        if (( pieceEaten).getColour().equals(Colour.Black)) {
            this.getBoard().removeBlackPiece( pieceEaten);
            this.getBoard().getBox( pieceEaten.getBox().get().getX(),  pieceEaten.getBox().get().getY()).get()
            .setPiece(Optional.empty());;
        } else {
            this.getBoard().removeWhitePiece((PieceImpl) pieceEaten);
            this.getBoard().getBox(pieceEaten.getBox().get().getX(), pieceEaten.getBox().get().getY()).get()
                    .setPiece(Optional.empty());
        }
    }

    public Pair<Optional<PieceImpl>, List<Box>> getMustMoves(final Colour player) {
        return new PairImpl<Optional<PieceImpl>, List<Box>>(Optional.empty(), Collections.emptyList());
    }

    @Override
    public boolean checkMove(Box newPosition, PieceImpl pieceToMove) {
        if (pieceToMove.possibleMoves(this.getBoard()).contains(newPosition)) {
            return true;
        } else {
            return false;
        }
    }

    private boolean checkEatCheckersPawn(final Box newPosition, final PieceImpl pieceToMove) {
        final CheckersPawn piece = (CheckersPawn) pieceToMove.getPieceType().get();
        if (piece.getPossibleEated().isEmpty()) {
            return false;
        } else {
            piece.getPossibleEated().forEach(a -> {
                this.eat(pieceToMove, a);
            });
            return true;
        }     
//        if (piece.getPossibleEated().isEmpty()) {
//            return false;
//        } else if (!piece.getPossibleEated().isEmpty()) {
//            piece.getPossibleEated().forEach(a -> {
//                this.eat(pieceToMove, a);
//            });
//            return true;
//        } else if (piece.getPossibleEatedLeft().isEmpty()) {
//            return false;
//        } else if(!piece.getPossibleEatedLeft().isEmpty()) {
//            piece.getPossibleEatedLeft().forEach(b -> {
//                this.eat(pieceToMove, b);
//            });
//            return true;
//        } 
//        return false;
    }

    private boolean checkEatDama(final Box newPosition, final PieceImpl pieceToMove) {
        final Dama piece = (Dama) pieceToMove.getPieceType().get();

        if (piece.getPossibleEated().isEmpty()) {
            return false;
        } else if (!piece.getPossibleEated().isEmpty()) {
            piece.getPossibleEated().forEach(a -> {
                this.eat(pieceToMove, a);
            });
            return true;
        } else if (piece.getPossibleEatedLeft().isEmpty()) {
            return false;
        } else {
            piece.getPossibleEatedLeft().forEach(b -> {
                this.eat(pieceToMove, b);
            });
            return true;
        }
    }
}
