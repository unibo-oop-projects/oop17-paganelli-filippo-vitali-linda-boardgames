package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.utility.Colour;
import boardgames.utility.PieceUtils;

public class Dama implements PieceType {
    private final PieceUtils dm = new PieceUtils();
    private final static String name = "King";
     
    public List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour colour) {
        final int x = current.getX();
        final int y = current.getY();
        List<Box> moves = new LinkedList<>();

        
        if (colour == Colour.Black) {
            // black Dama moves N-E
            if (this.dm.checkRange(x + 1, y + 1)) {
                if (b.getBox(x + 1, y + 1).isEmpty())
                    moves.add(b.getBox(x + 1, y + 1));
            }

            // controllo se deve mangiare
            if (this.dm.checkRange(x + 1, y + 1)) {
                if (!b.getBox(x + 1, y + 1).isEmpty()
                        && b.getBox(x + 1, y + 1).getPiece().get().getColour() != colour) {
                    if (this.dm.checkRange(x + 2, y + 2)) {
                        if (b.getBox(x + 2, y + 2).isEmpty())
                            moves.add(b.getBox(x + 2, y + 2));
                    }
                }
            }

            // black Dama moves N-O
            if (this.dm.checkRange(x - 1, y + 1)) {
                if (b.getBox(x - 1, y + 1).isEmpty())
                    moves.add(b.getBox(x - 1, y + 1));
            }

            if (this.dm.checkRange(x - 1, y + 1)) {
                if (!b.getBox(x - 1, y + 1).isEmpty()) {
                    if (b.getBox(x - 1, y + 1).getPiece().get().getColour() != colour) {
                        if (this.dm.checkRange(x - 2, y + 2)) {
                            if (b.getBox(x - 2, y + 2).isEmpty())
                                moves.add(b.getBox(x - 2, y + 2));
                        }
                    }
                }
            }
        }

        if (colour == Colour.White) {
            // white Dama moves S-O
            if (this.dm.checkRange(x - 1, y - 1)) {
                if (b.getBox(x - 1, y - 1).isEmpty())
                    moves.add(b.getBox(x - 1, y - 1));
            }

            if (this.dm.checkRange(x - 1, y - 1)) {
                if (!b.getBox(x - 1, y - 1).isEmpty()) {
                    if (b.getBox(x - 1, y - 1).getPiece().get().getColour() != colour) {
                        if (this.dm.checkRange(x - 2, y - 2)) {
                            if (b.getBox(x - 2, y - 2).isEmpty())
                                moves.add(b.getBox(x - 2, y - 2));
                        }
                    }
                }
            }

            // white Dama moves S-E
            if (this.dm.checkRange(x + 1, y - 1)) {
                if (b.getBox(x + 1, y - 1).isEmpty())
                    moves.add(b.getBox(x + 1, y - 1));
            }

            if (this.dm.checkRange(x + 1, y - 1)) {
                if (!b.getBox(x + 1, y - 1).isEmpty()) {
                    if (b.getBox(x + 1, y - 1).getPiece().get().getColour() != colour) {
                        if (this.dm.checkRange(x + 2, y - 2)) {
                            if (b.getBox(x + 2, y - 2).isEmpty())
                                moves.add(b.getBox(x + 2, y - 2));
                        }
                    }
                }
            }
        }

        this.dm.checkRangeMoves(moves);
        this.dm.checkBoxMoves(colour, moves, b);
        return moves;

    }

    public String getName() {
        return name;
    }
}
