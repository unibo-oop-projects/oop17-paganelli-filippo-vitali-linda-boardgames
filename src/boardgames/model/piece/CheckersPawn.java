package boardgames.model.piece;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.utility.CheckersUtilsImpl;
import boardgames.utility.Colour;

/**
 *
 */
public class CheckersPawn implements PieceType {

    private final CheckersUtilsImpl cu;
    private static final  String NAME = "Pawn";
    private final List<Box> moves;

    /**
     * @param position
     */
    public CheckersPawn(final Box position) {
        this.cu = new CheckersUtilsImpl();
        this.moves = new LinkedList<>();
    }

    @Override
    public List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour colour) {
        this.moves.clear();
        this.cu.getPaths().clear();

        this.cu.calcEatMoves(b, current, colour);
        this.cu.getPaths().forEach((destination, path) -> this.moves.add(destination));
        if (this.moves.isEmpty()) {
            if (colour == Colour.White) {
                this.cu.whiteMoves(b, current, colour, moves);
            } else {
                this.cu.blackMoves(b, current, colour, moves);
            }
        }
        System.out.println("possible moves: ");
        this.moves.forEach(a -> System.out.println(a.toString()));
        System.out.println("possible piece eating: ");
        this.cu.getPaths().forEach((destination, path) -> System.out.println(destination.toString() + path.toString()));
        return this.moves;
    }

    /**
     * @param newPosition
     * @return
     */
    public final List<PieceImpl> getPossibleEated(final Box newPosition) {
        if (this.cu.getPaths().containsKey(newPosition)) {
            return this.cu.getPaths().get(newPosition);
        } else {
            return Collections.emptyList();
        }
    }

    @Override
    public final String getName() {
        return CheckersPawn.NAME;
    }
}
