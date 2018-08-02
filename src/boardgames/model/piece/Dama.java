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
    private final List<PieceImpl> eated = new LinkedList<>();

    public List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour colour) {
        final int x = current.getX();
        final int y = current.getY();
        final List<Box> moves = new LinkedList<>();
        final List<Box> eatedMoves = new LinkedList<>();

        if (colour == Colour.White) {
            eated.clear();
            // N-E
            if (this.dm.checkRange(x + 1, y + 1) && b.getBox(x + 1, y + 1).get().isEmpty()) {
                moves.add(b.getBox(x + 1, y + 1).get());
            }
            // controllo se deve mangiare
            if (this.dm.checkRange(x + 1, y + 1)) {
                if (!b.getBox(x + 1, y + 1).get().isEmpty()
                        && b.getBox(x + 1, y + 1).get().getPiece().get().getColour() != colour) {
                    if (this.dm.checkRange(x + 2, y + 2) && b.getBox(x + 2, y + 2).get().isEmpty()) {
                        eatedMoves.add(b.getBox(x + 2, y + 2).get());
                        eated.add(b.getBox(x + 1, y + 1).get().getPiece().get());
                    }
                    if (this.dm.checkRange(x + 3, y + 3)) {
                        if (!b.getBox(x + 3, y + 3).get().isEmpty() && b.getBox(x + 2, y + 2).get().isEmpty()
                                && b.getBox(x + 3, y + 3).get().getPiece().get().getColour() != colour) {
                            if (this.dm.checkRange(x + 4, y + 4) && b.getBox(x + 4, y + 4).get().isEmpty()) {
                                eatedMoves.remove(b.getBox(x + 2, y + 2).get());
                                eatedMoves.add(b.getBox(x + 4, y + 4).get());
                                eated.add(b.getBox(x + 3, y + 3).get().getPiece().get());
                            }
                        }
                    }
                    if (this.dm.checkRange(x + 5, y + 5)) {
                        if (!b.getBox(x + 5, y + 5).get().isEmpty() && b.getBox(x + 4, y + 4).get().isEmpty()
                                && b.getBox(x + 5, y + 5).get().getPiece().get().getColour() != colour) {
                            if (this.dm.checkRange(x + 6, y + 6) && b.getBox(x + 6, y + 6).get().isEmpty()) {
                                eatedMoves.remove(b.getBox(x + 5, y + 5).get());
                                eatedMoves.add(b.getBox(x + 6, y + 6).get());
                                eated.add(b.getBox(x + 5, y + 5).get().getPiece().get());
                            }
                        }
                    }
                }
            }
            // N-O
            if (this.dm.checkRange(x - 1, y + 1) && b.getBox(x - 1, y + 1).get().isEmpty()) {
                moves.add(b.getBox(x - 1, y + 1).get());
            }
            if (this.dm.checkRange(x - 1, y + 1)) {
                if (!b.getBox(x - 1, y + 1).get().isEmpty()
                        && b.getBox(x - 1, y + 1).get().getPiece().get().getColour() != colour) {
                    if (this.dm.checkRange(x - 2, y + 2) && b.getBox(x - 2, y + 2).get().isEmpty()) {
                        moves.add(b.getBox(x - 2, y + 2).get());
                        eated.add(b.getBox(x - 1, y + 1).get().getPiece().get());
                    }
                    if (this.dm.checkRange(x - 3, y + 3)) {
                        if (!b.getBox(x - 3, y + 3).get().isEmpty() && b.getBox(x - 2, y + 2).get().isEmpty()
                                && b.getBox(x - 3, y + 3).get().getPiece().get().getColour() != colour) {
                            if (this.dm.checkRange(x - 4, y + 4) && b.getBox(x - 4, y + 4).get().isEmpty()) {
                                moves.remove(b.getBox(x - 2, y + 2).get());
                                moves.add(b.getBox(x - 4, y + 4).get());
                                eated.add(b.getBox(x - 3, y + 3).get().getPiece().get());
                            }
                        }
                    }
                    if (this.dm.checkRange(x - 5, y + 5)) {
                        if (!b.getBox(x - 5, y + 5).get().isEmpty() && b.getBox(x - 4, y + 4).get().isEmpty()
                                && b.getBox(x - 5, y + 5).get().getPiece().get().getColour() != colour) {
                            if (this.dm.checkRange(x - 6, y + 6) && b.getBox(x - 6, y + 6).get().isEmpty()) {
                                eatedMoves.remove(b.getBox(x - 5, y + 5).get());
                                eatedMoves.add(b.getBox(x - 6, y + 6).get());
                                eated.add(b.getBox(x - 5, y + 5).get().getPiece().get());
                            }
                        }
                    }
                }
            }
            // eated.clear();
            // S-O
            if (this.dm.checkRange(x - 1, y - 1) && b.getBox(x - 1, y - 1).get().isEmpty()) {
                moves.add(b.getBox(x - 1, y - 1).get());
            }
            if (this.dm.checkRange(x - 1, y - 1)) {
                if (!b.getBox(x - 1, y - 1).get().isEmpty()
                        && b.getBox(x - 1, y - 1).get().getPiece().get().getColour() != colour) {
                    if (this.dm.checkRange(x - 2, y - 2) && b.getBox(x - 2, y - 2).get().isEmpty()) {
                        moves.add(b.getBox(x - 2, y - 2).get());
                        eated.add(b.getBox(x - 1, y - 1).get().getPiece().get());
                    }
                    if (this.dm.checkRange(x - 3, y - 3)) {
                        if (!b.getBox(x - 3, y - 3).get().isEmpty() && b.getBox(x - 2, y - 2).get().isEmpty()
                                && b.getBox(x - 3, y - 3).get().getPiece().get().getColour() != colour) {
                            if (this.dm.checkRange(x - 4, y - 4) && b.getBox(x - 4, y - 4).get().isEmpty()) {
                                moves.remove(b.getBox(x - 2, y - 2).get());
                                moves.add(b.getBox(x - 4, y - 4).get());
                                eated.add(b.getBox(x - 3, y - 3).get().getPiece().get());
                            }
                        }
                    }
                    if (this.dm.checkRange(x - 5, y - 5)) {
                        if (!b.getBox(x - 5, y - 5).get().isEmpty() && b.getBox(x - 4, y - 4).get().isEmpty()
                                && b.getBox(x - 5, y - 5).get().getPiece().get().getColour() != colour) {
                            if (this.dm.checkRange(x - 6, y - 6) && b.getBox(x - 6, y - 6).get().isEmpty()) {
                                eatedMoves.remove(b.getBox(x - 5, y - 5).get());
                                eatedMoves.add(b.getBox(x - 6, y - 6).get());
                                eated.add(b.getBox(x - 5, y - 5).get().getPiece().get());
                            }
                        }
                    }
                }
            }
            // S-E
            if (this.dm.checkRange(x + 1, y - 1) && b.getBox(x + 1, y - 1).get().isEmpty()) {
                moves.add(b.getBox(x + 1, y - 1).get());
            }
            if (this.dm.checkRange(x + 1, y - 1)) {
                if (!b.getBox(x + 1, y - 1).get().isEmpty()
                        && b.getBox(x + 1, y - 1).get().getPiece().get().getColour() != colour) {
                    if (this.dm.checkRange(x + 2, y - 2) && b.getBox(x + 2, y - 2).get().isEmpty()) {
                        moves.add(b.getBox(x + 2, y - 2).get());
                        eated.add(b.getBox(x + 1, y - 1).get().getPiece().get());
                    }
                    if (this.dm.checkRange(x + 3, y - 3)) {
                        if (!b.getBox(x + 3, y - 3).get().isEmpty() && b.getBox(x + 2, y - 2).get().isEmpty()
                                && b.getBox(x + 3, y - 3).get().getPiece().get().getColour() != colour) {
                            if (this.dm.checkRange(x + 4, y - 4) && b.getBox(x + 4, y - 4).get().isEmpty()) {
                                moves.remove(b.getBox(x + 2, y - 2).get());
                                moves.add(b.getBox(x + 4, y - 4).get());
                                eated.add(b.getBox(x + 3, y - 3).get().getPiece().get());
                            }
                        }
                    }
                    if (this.dm.checkRange(x + 5, y - 5)) {
                        if (!b.getBox(x + 5, y - 5).get().isEmpty() && b.getBox(x + 4, y - 4).get().isEmpty()
                                && b.getBox(x + 5, y - 5).get().getPiece().get().getColour() != colour) {
                            if (this.dm.checkRange(x + 6, y - 6) && b.getBox(x + 6, y - 6).get().isEmpty()) {
                                eatedMoves.remove(b.getBox(x + 5, y - 5).get());
                                eatedMoves.add(b.getBox(x + 6, y - 6).get());
                                eated.add(b.getBox(x + 5, y - 5).get().getPiece().get());
                            }
                        }
                    }
                }
            }
        }

        this.dm.checkRangeMoves(moves);
        this.dm.checkBoxMoves(colour, moves, b);
        return moves;

    }

    public List<PieceImpl> getPossibleEated() {
        return eated;
    }

    public String getName() {
        return name;
    }
}
