package boardgames.model.piece;

import java.util.*;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.*;

public class CheckersPawn extends Piece {

    public CheckersPawn(final Box piecePosition, final Colour pieceColour) {
        super(piecePosition, pieceColour);
        this.setName("Pawn");
    }

    public List<Box> possibleMoves(final Board b) {
        final int x = this.getBox().getX();
        final int y = this.getBox().getY();
        final List<Box> moves = new LinkedList<>();

        // white checkerspawn moves N-E
        if (this.checkRange(x + 1, y + 1) && b.getBox(x + 1, y + 1).isEmpty()) {
            moves.add(b.getBox(x + 1, y + 1));
        } else {
            if (!b.getBox(x + 1, y + 1).isEmpty()
                    // controllo se il box è occupato da un pezzo del colore opposto
                    && this.checkOpponent(x + 1, y + 1, this.getColour(), b)
                    // controllo se il box dopo è occupato
                    && b.getBox(x + 2, y + 2).isEmpty() && this.checkRange(x + 2, y + 2))
                moves.add(b.getBox(x + 2, y + 2));
        }

        // white checkerspawn moves N-O
        if (this.checkRange(x - 1, y + 1) && b.getBox(x - 1, y + 1).isEmpty()) {
            moves.add(b.getBox(x - 1, y + 1));
        } else {
            if (!b.getBox(x - 1, y + 1).isEmpty()
                    // controllo se il box è occupato da un pezzo del colore opposto
                    && this.checkOpponent(x - 1, y + 1, this.getColour(), b)
                    // controllo se il box dopo è occupato
                    && b.getBox(x - 2, y + 2).isEmpty() && this.checkRange(x - 2, y + 2))
                moves.add(b.getBox(x - 2, y + 2));
        }

        // black checerkspawn moves S-O
        if (this.checkRange(x - 1, y - 1) && b.getBox(x - 1, y - 1).isEmpty()) {
            moves.add(b.getBox(x - 1, y - 1));
        } else {
            if (!b.getBox(x - 1, y - 1).isEmpty() && this.checkOpponent(x - 1, y - 1, this.getColour(), b)
                    && b.getBox(x - 2, y - 2).isEmpty() && this.checkRange(x - 2, y - 2))
                moves.add(b.getBox(x - 2, y - 2));
        }

        // black checerkspawn moves S-E
        if (this.checkRange(x + 1, y - 1) && b.getBox(x + 1, y - 1).isEmpty()) {
            moves.add(b.getBox(x + 1, y - 1));
        } else {
            if (!b.getBox(x + 1, y - 1).isEmpty() && this.checkOpponent(x + 1, y - 1, this.getColour(), b)
                    && b.getBox(x + 2, y - 2).isEmpty() && this.checkRange(x + 2, y - 2))
                moves.add(b.getBox(x + 2, y - 2));
        }

        checkRangeMoves(moves);
        checkBoxMoves(this, moves, b);
        return moves;
    }

}
