package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.utility.Colour;
import boardgames.utility.PieceUtilsImpl;

public class Dama implements PieceType {
    private final PieceUtilsImpl dm = new PieceUtilsImpl();
    private final static String NAME = "King";
    private final List<PieceImpl> eated1 = new LinkedList<>();
    private final List<PieceImpl> eated2 = new LinkedList<>();

    @Override
    public final List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour colour) {
        final int x = current.getX();
        final int y = current.getY();
        final List<Box> moves = new LinkedList<>();
        final List<Box> alleatedMoves = new LinkedList<>();
        final List<Box> eatedMovesN = new LinkedList<>();
        final List<Box> eatedMovesS = new LinkedList<>();

        // moves King N-E
        if (this.dm.checkRange(x + 1, y + 1) && b.getBox(x + 1, y + 1).get().isEmpty()) {
            moves.add(b.getBox(x + 1, y + 1).get());

        }
        // controllo se deve mangiare
        if (this.dm.checkRange(x + 1, y + 1) && !b.getBox(x + 1, y + 1).get().isEmpty()
                && b.getBox(x + 1, y + 1).get().getPiece().get().getColour() != colour) {
            if (this.dm.checkRange(x + 2, y + 2) && b.getBox(x + 2, y + 2).get().isEmpty()) {
                eated1.clear();
                alleatedMoves.add(b.getBox(x + 2, y + 2).get());
                eatedMovesN.add(b.getBox(x + 2, y + 2).get());
                eated1.add(b.getBox(x + 1, y + 1).get().getPiece().get());
            }
            if (this.dm.checkRange(x + 3, y + 3) && !b.getBox(x + 3, y + 3).get().isEmpty()
                    && b.getBox(x + 2, y + 2).get().isEmpty()
                    && b.getBox(x + 3, y + 3).get().getPiece().get().getColour() != colour) {
                if (this.dm.checkRange(x + 4, y + 4) && b.getBox(x + 4, y + 4).get().isEmpty()) {
                    eatedMovesN.remove(b.getBox(x + 2, y + 2).get());
                    eatedMovesS.add(b.getBox(x + 4, y + 4).get());
                    alleatedMoves.remove(b.getBox(x + 2, y + 2).get());
                    alleatedMoves.add(b.getBox(x + 4, y + 4).get());
                    eated1.add(b.getBox(x + 3, y + 3).get().getPiece().get());
                }
            }
            if (this.dm.checkRange(x + 5, y + 5) && !b.getBox(x + 5, y + 5).get().isEmpty()
                    && b.getBox(x + 4, y + 4).get().isEmpty()
                    && b.getBox(x + 5, y + 5).get().getPiece().get().getColour() != colour) {
                if (this.dm.checkRange(x + 6, y + 6) && b.getBox(x + 6, y + 6).get().isEmpty()) {
                    eatedMovesN.remove(b.getBox(x + 4, y + 4).get());
                    eatedMovesN.add(b.getBox(x + 6, y + 6).get());
                    alleatedMoves.add(b.getBox(x + 4, y + 4).get());
                    alleatedMoves.add(b.getBox(x + 6, y + 6).get());
                    eated1.add(b.getBox(x + 5, y + 5).get().getPiece().get());
                }

            }
        }

        // moves N-O
        if (this.dm.checkRange(x - 1, y + 1) && b.getBox(x - 1, y + 1).get().isEmpty()) {
            moves.add(b.getBox(x - 1, y + 1).get());
        }

        if (this.dm.checkRange(x - 1, y + 1) && !b.getBox(x - 1, y + 1).get().isEmpty()
                && b.getBox(x - 1, y + 1).get().getPiece().get().getColour() != colour) {
            if (this.dm.checkRange(x - 2, y + 2) && b.getBox(x - 2, y + 2).get().isEmpty()) {
                eated2.clear();
                eatedMovesN.add(b.getBox(x - 2, y + 2).get());
                alleatedMoves.add(b.getBox(x - 2, y + 2).get());
                eated2.add(b.getBox(x - 1, y + 1).get().getPiece().get());
            }
            if (this.dm.checkRange(x - 3, y + 3) && !b.getBox(x - 3, y + 3).get().isEmpty()
                    && b.getBox(x - 2, y + 2).get().isEmpty()
                    && b.getBox(x - 3, y + 3).get().getPiece().get().getColour() != colour) {
                if (this.dm.checkRange(x - 4, y + 4) && b.getBox(x - 4, y + 4).get().isEmpty()) {
                    eatedMovesN.remove(b.getBox(x - 2, y + 2).get());
                    eatedMovesN.add(b.getBox(x - 4, y + 4).get());
                    alleatedMoves.remove(b.getBox(x - 2, y + 2).get());
                    alleatedMoves.add(b.getBox(x - 4, y + 4).get());
                    eated2.add(b.getBox(x - 3, y + 3).get().getPiece().get());
                }
            }
            if (this.dm.checkRange(x - 5, y + 5) && !b.getBox(x - 5, y + 5).get().isEmpty()
                    && b.getBox(x - 4, y + 4).get().isEmpty()
                    && b.getBox(x - 5, y + 5).get().getPiece().get().getColour() != colour) {
                if (this.dm.checkRange(x - 6, y + 6) && b.getBox(x - 6, y + 6).get().isEmpty()) {
                    eatedMovesN.remove(b.getBox(x - 5, y + 5).get());
                    eatedMovesN.add(b.getBox(x - 6, y + 6).get());
                    eated2.add(b.getBox(x - 5, y + 5).get().getPiece().get());

                }

            }
        }
        System.out.println(eated1);
        System.out.println(eated2);
        // moves S-O
        if (this.dm.checkRange(x - 1, y - 1) && b.getBox(x - 1, y - 1).get().isEmpty()) {
            moves.add(b.getBox(x - 1, y - 1).get());

        }
        if (this.dm.checkRange(x - 1, y - 1) && !b.getBox(x - 1, y - 1).get().isEmpty()
                && b.getBox(x - 1, y - 1).get().getPiece().get().getColour() != colour) {
            if (this.dm.checkRange(x - 2, y - 2) && b.getBox(x - 2, y - 2).get().isEmpty()) {

                alleatedMoves.add(b.getBox(x - 2, y - 2).get());
                eatedMovesS.add(b.getBox(x - 2, y - 2).get());
                eated2.add(b.getBox(x - 1, y - 1).get().getPiece().get());
            }
            if (this.dm.checkRange(x - 3, y - 3) && !b.getBox(x - 3, y - 3).get().isEmpty()
                    && b.getBox(x - 2, y - 2).get().isEmpty()
                    && b.getBox(x - 3, y - 3).get().getPiece().get().getColour() != colour) {
                if (this.dm.checkRange(x - 4, y - 4) && b.getBox(x - 4, y - 4).get().isEmpty()) {
                    alleatedMoves.remove(b.getBox(x - 2, y - 2).get());
                    alleatedMoves.add(b.getBox(x - 4, y - 4).get());
                    eatedMovesS.remove(b.getBox(x - 2, y - 2).get());
                    eatedMovesS.add(b.getBox(x - 4, y - 4).get());
                    eated2.add(b.getBox(x - 3, y - 3).get().getPiece().get());
                }
            }
            if (this.dm.checkRange(x - 5, y - 5) && !b.getBox(x - 5, y - 5).get().isEmpty()
                    && b.getBox(x - 4, y - 4).get().isEmpty()
                    && b.getBox(x - 5, y - 5).get().getPiece().get().getColour() != colour) {
                if (this.dm.checkRange(x - 6, y - 6) && b.getBox(x - 6, y - 6).get().isEmpty()) {
                    alleatedMoves.remove(b.getBox(x - 4, y - 4).get());
                    alleatedMoves.add(b.getBox(x - 6, y - 6).get());
                    eatedMovesS.remove(b.getBox(x - 5, y - 5).get());
                    eatedMovesS.add(b.getBox(x - 6, y - 6).get());
                    eated2.add(b.getBox(x - 5, y - 5).get().getPiece().get());
                }

            }
        }

        // moves S-E
        if (this.dm.checkRange(x + 1, y - 1) && b.getBox(x + 1, y - 1).get().isEmpty()) {
            moves.add(b.getBox(x + 1, y - 1).get());

        }
        if (this.dm.checkRange(x + 1, y - 1) && !b.getBox(x + 1, y - 1).get().isEmpty()
                && b.getBox(x + 1, y - 1).get().getPiece().get().getColour() != colour) {
            if (this.dm.checkRange(x + 2, y - 2) && b.getBox(x + 2, y - 2).get().isEmpty()) {

                alleatedMoves.add(b.getBox(x + 2, y - 2).get());
                eatedMovesS.add(b.getBox(x + 2, y - 2).get());
                eated1.add(b.getBox(x + 1, y - 1).get().getPiece().get());
            }
            if (this.dm.checkRange(x + 3, y - 3) && !b.getBox(x + 3, y - 3).get().isEmpty()
                    && b.getBox(x + 2, y - 2).get().isEmpty()
                    && b.getBox(x + 3, y - 3).get().getPiece().get().getColour() != colour) {
                if (this.dm.checkRange(x + 4, y - 4) && b.getBox(x + 4, y - 4).get().isEmpty()) {
                    alleatedMoves.remove(b.getBox(x + 2, y - 2).get());
                    alleatedMoves.add(b.getBox(x + 4, y - 4).get());
                    eatedMovesS.remove(b.getBox(x + 2, y - 2).get());
                    eatedMovesS.add(b.getBox(x + 4, y - 4).get());
                    eated1.add(b.getBox(x + 3, y - 3).get().getPiece().get());
                }
            }
        }
        if (this.dm.checkRange(x + 5, y - 5) && !b.getBox(x + 5, y - 5).get().isEmpty()
                && b.getBox(x + 4, y - 4).get().isEmpty()
                && b.getBox(x + 5, y - 5).get().getPiece().get().getColour() != colour) {
            if (this.dm.checkRange(x + 6, y - 6) && b.getBox(x + 6, y - 6).get().isEmpty()) {
                alleatedMoves.remove(b.getBox(x + 4, y - 4).get());
                alleatedMoves.add(b.getBox(x + 6, y - 6).get());
                eatedMovesS.remove(b.getBox(x + 5, y - 5).get());
                eatedMovesS.add(b.getBox(x + 6, y - 6).get());
                eated1.add(b.getBox(x + 5, y - 5).get().getPiece().get());
            }

        }
        System.out.println(eated1);
        System.out.println(eated2);

        this.dm.checkRangeMoves(moves);
        this.dm.checkBoxMoves(colour, moves, b);

        if (!eated1.isEmpty() && !eated2.isEmpty()) {
            return alleatedMoves;
        } else if (eated1.isEmpty() && !eated2.isEmpty()) {
            return eatedMovesS;
        } else if (!eated1.isEmpty() && eated2.isEmpty()) {
            return eatedMovesN;
        } else {
            return moves;
        }
    }
    
    /*
     * 
     */
    public final List<PieceImpl> getPossibleEated() {
        if (!eated1.isEmpty() && eated2.isEmpty()) {
            return eated1;
        } else if (eated1.isEmpty() && !eated2.isEmpty()) {
            return eated2;
        } else if (!eated1.isEmpty() && !eated2.isEmpty()) {
            return eated1;
        } else {
            return eated2;
        }
    }

    @Override
    public final  String getName() {
        return NAME;
    }
}
