package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.utility.Colour;
import boardgames.utility.PieceUtilsImpl;

/**
 *
 */
public class CheckersPawn implements PieceType {

    private final PieceUtilsImpl cp = new PieceUtilsImpl();
    private static final String NAME = "Pawn";
    private final List<PieceImpl> eated1;
    private final List<PieceImpl> eated2;

    /**
     * @param position
     */
    public CheckersPawn(final Box position) {
        this.eated1 = new LinkedList<>();
        this.eated2 = new LinkedList<>();
    }

    @Override
    public List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour colour) {
        final int x = current.getX();
        final int y = current.getY();
        final List<Box> moves = new LinkedList<>();
        
        if (colour == Colour.White) {
            if (this.cp.checkRange(x + 1, y + 1) && b.getBox(x + 1, y + 1).get().isEmpty()) {
                moves.add(b.getBox(x + 1, y + 1).get());
            }
        } else {
            
        }
        
        
        final List<Box> movesB = new LinkedList<>();
        final List<Box> eatedMovesL = new LinkedList<>();
        final List<Box> eatedMovesR = new LinkedList<>();
        final List<Box> alleatedMoves = new LinkedList<>();
        final List<Box> eatedMovesBL = new LinkedList<>();
        final List<Box> eatedMovesBR = new LinkedList<>();
        final List<Box> alleatedMovesB = new LinkedList<>();

        if (colour == Colour.White) {
            System.out.println(b.getBox(current.getX(), current.getY()));

            // white checkerspawn moves N-E
            eated2.clear();
            eated1.clear();
            if (this.cp.checkRange(x + 1, y + 1) && b.getBox(x + 1, y + 1).get().isEmpty()) {
                moves.add(b.getBox(x + 1, y + 1).get());
            }

            // controllo se deve mangiare
            if (this.cp.checkRange(x + 1, y + 1) && !b.getBox(x + 1, y + 1).get().isEmpty()
                    && b.getBox(x + 1, y + 1).get().getPiece().get().getColour() != colour) {
                if (this.cp.checkRange(x + 2, y + 2) && b.getBox(x + 2, y + 2).get().isEmpty()) {
                    eated1.clear();
                    alleatedMoves.add(b.getBox(x + 2, y + 2).get());
                    eatedMovesR.add(b.getBox(x + 2, y + 2).get());
                    eated1.add(b.getBox(x + 1, y + 1).get().getPiece().get());
                }

                if (this.cp.checkRange(x + 3, y + 3) && !b.getBox(x + 3, y + 3).get().isEmpty()
                        && b.getBox(x + 2, y + 2).get().isEmpty()
                        && b.getBox(x + 3, y + 3).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x + 4, y + 4) && b.getBox(x + 4, y + 4).get().isEmpty()) {
                        eatedMovesR.remove(b.getBox(x + 2, y + 2).get());
                        eatedMovesR.add(b.getBox(x + 4, y + 4).get());
                        alleatedMoves.remove(b.getBox(x + 2, y + 2).get());
                        alleatedMoves.add(b.getBox(x + 4, y + 4).get());
                        eated1.add(b.getBox(x + 3, y + 3).get().getPiece().get());
                    }
                }
                if (this.cp.checkRange(x + 5, y + 5) && !b.getBox(x + 5, y + 5).get().isEmpty()
                        && b.getBox(x + 4, y + 4).get().isEmpty()
                        && b.getBox(x + 5, y + 5).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x + 6, y + 6) && b.getBox(x + 6, y + 6).get().isEmpty()) {
                        eatedMovesR.remove(b.getBox(x + 4, y + 4).get());
                        eatedMovesR.add(b.getBox(x + 6, y + 6).get());
                        alleatedMoves.add(b.getBox(x + 4, y + 4).get());
                        alleatedMoves.add(b.getBox(x + 6, y + 6).get());
                        eated1.add(b.getBox(x + 5, y + 5).get().getPiece().get());
                    }
                }
            }

            // white checkerspawn moves N-O
            if (this.cp.checkRange(x - 1, y + 1) && b.getBox(x - 1, y + 1).get().isEmpty()) {
                moves.add(b.getBox(x - 1, y + 1).get());
            }

            if (this.cp.checkRange(x - 1, y + 1) && !b.getBox(x - 1, y + 1).get().isEmpty()
                    && b.getBox(x - 1, y + 1).get().getPiece().get().getColour() != colour) {
                if (this.cp.checkRange(x - 2, y + 2) && b.getBox(x - 2, y + 2).get().isEmpty()) {
                    eated2.clear();
                    eatedMovesL.add(b.getBox(x - 2, y + 2).get());
                    alleatedMoves.add(b.getBox(x - 2, y + 2).get());
                    eated2.add(b.getBox(x - 1, y + 1).get().getPiece().get());
                }
                if (this.cp.checkRange(x - 3, y + 3) && !b.getBox(x - 3, y + 3).get().isEmpty()
                        && b.getBox(x - 2, y + 2).get().isEmpty()
                        && b.getBox(x - 3, y + 3).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x - 4, y + 4) && b.getBox(x - 4, y + 4).get().isEmpty()) {
                        eatedMovesL.remove(b.getBox(x - 2, y + 2).get());
                        eatedMovesL.add(b.getBox(x - 4, y + 4).get());
                        alleatedMoves.remove(b.getBox(x - 2, y + 2).get());
                        alleatedMoves.add(b.getBox(x - 4, y + 4).get());
                        eated2.add(b.getBox(x - 3, y + 3).get().getPiece().get());
                    }
                }
                if (this.cp.checkRange(x - 5, y + 5) && !b.getBox(x - 5, y + 5).get().isEmpty()
                        && b.getBox(x - 4, y + 4).get().isEmpty()
                        && b.getBox(x - 5, y + 5).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x - 6, y + 6) && b.getBox(x - 6, y + 6).get().isEmpty()) {
                        eatedMovesL.remove(b.getBox(x - 5, y + 5).get());
                        eatedMovesL.add(b.getBox(x - 6, y + 6).get());
                        eated2.add(b.getBox(x - 5, y + 5).get().getPiece().get());

                    }
                }
            }
            System.out.println(eated1);
            System.out.println(eated2);
        }
        if (colour == Colour.Black) {
            System.out.println(b.getBox(current.getX(), current.getY()));
            eated1.clear();
            eated2.clear();
            // black checerkspawn moves S-O
            if (this.cp.checkRange(x - 1, y - 1) && b.getBox(x - 1, y - 1).get().isEmpty()) {
                movesB.add(b.getBox(x - 1, y - 1).get());
            }
            if (this.cp.checkRange(x - 1, y - 1) && !b.getBox(x - 1, y - 1).get().isEmpty()
                    && b.getBox(x - 1, y - 1).get().getPiece().get().getColour() != colour) {
                if (this.cp.checkRange(x - 2, y - 2) && b.getBox(x - 2, y - 2).get().isEmpty()) {
                    eated2.clear();
                    alleatedMovesB.add(b.getBox(x - 2, y - 2).get());
                    eatedMovesBR.add(b.getBox(x - 2, y - 2).get());
                    eated2.add(b.getBox(x - 1, y - 1).get().getPiece().get());
                }
                if (this.cp.checkRange(x - 3, y - 3) && !b.getBox(x - 3, y - 3).get().isEmpty()
                        && b.getBox(x - 2, y - 2).get().isEmpty()
                        && b.getBox(x - 3, y - 3).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x - 4, y - 4) && b.getBox(x - 4, y - 4).get().isEmpty()) {
                        alleatedMovesB.remove(b.getBox(x - 2, y - 2).get());
                        alleatedMovesB.add(b.getBox(x - 4, y - 4).get());
                        eatedMovesBR.remove(b.getBox(x - 2, y - 2).get());
                        eatedMovesBR.add(b.getBox(x - 4, y - 4).get());
                        eated2.add(b.getBox(x - 3, y - 3).get().getPiece().get());
                    }
                }
                if (this.cp.checkRange(x - 5, y - 5) && !b.getBox(x - 5, y - 5).get().isEmpty()
                        && b.getBox(x - 4, y - 4).get().isEmpty()
                        && b.getBox(x - 5, y - 5).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x - 6, y - 6) && b.getBox(x - 6, y - 6).get().isEmpty()) {
                        alleatedMovesB.remove(b.getBox(x - 4, y - 4).get());
                        alleatedMovesB.add(b.getBox(x - 6, y - 6).get());
                        eatedMovesBR.remove(b.getBox(x - 5, y - 5).get());
                        eatedMovesBR.add(b.getBox(x - 6, y - 6).get());
                        eated2.add(b.getBox(x - 5, y - 5).get().getPiece().get());
                    }

                }
            }

            // black checerkspawn moves S-E
            if (this.cp.checkRange(x + 1, y - 1) && b.getBox(x + 1, y - 1).get().isEmpty()) {
                movesB.add(b.getBox(x + 1, y - 1).get());
            }
            if (this.cp.checkRange(x + 1, y - 1) && !b.getBox(x + 1, y - 1).get().isEmpty()
                    && b.getBox(x + 1, y - 1).get().getPiece().get().getColour() != colour) {
                if (this.cp.checkRange(x + 2, y - 2) && b.getBox(x + 2, y - 2).get().isEmpty()) {

                    eated1.clear();
                    alleatedMovesB.add(b.getBox(x + 2, y - 2).get());
                    eatedMovesBL.add(b.getBox(x + 2, y - 2).get());
                    eated1.add(b.getBox(x + 1, y - 1).get().getPiece().get());
                }
                if (this.cp.checkRange(x + 3, y - 3) && !b.getBox(x + 3, y - 3).get().isEmpty()
                        && b.getBox(x + 2, y - 2).get().isEmpty()
                        && b.getBox(x + 3, y - 3).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x + 4, y - 4) && b.getBox(x + 4, y - 4).get().isEmpty()) {
                        alleatedMovesB.remove(b.getBox(x + 2, y - 2).get());
                        alleatedMovesB.add(b.getBox(x + 4, y - 4).get());
                        eatedMovesBL.remove(b.getBox(x + 2, y - 2).get());
                        eatedMovesBL.add(b.getBox(x + 4, y - 4).get());
                        eated1.add(b.getBox(x + 3, y - 3).get().getPiece().get());
                    }
                }
            }
            if (this.cp.checkRange(x + 5, y - 5) && !b.getBox(x + 5, y - 5).get().isEmpty()
                    && b.getBox(x + 4, y - 4).get().isEmpty()
                    && b.getBox(x + 5, y - 5).get().getPiece().get().getColour() != colour) {
                if (this.cp.checkRange(x + 6, y - 6) && b.getBox(x + 6, y - 6).get().isEmpty()) {
                    alleatedMovesB.remove(b.getBox(x + 4, y - 4).get());
                    alleatedMovesB.add(b.getBox(x + 6, y - 6).get());
                    eatedMovesBL.remove(b.getBox(x + 5, y - 5).get());
                    eatedMovesBL.add(b.getBox(x + 6, y - 6).get());
                    eated1.add(b.getBox(x + 5, y - 5).get().getPiece().get());
                }

            }
            System.out.println(eated1);
            System.out.println(eated2);

        }

        this.cp.checkRangeMoves(moves);
        this.cp.checkBoxMoves(colour, moves, b);
        this.cp.checkRangeMoves(movesB);
        this.cp.checkBoxMoves(colour, movesB, b);

        if (colour == Colour.White) {
            if (!eated1.isEmpty() && !eated2.isEmpty()) {
                return alleatedMoves;
            } else if (eated1.isEmpty() && !eated2.isEmpty()) {
                return eatedMovesL;
            } else if (!eated1.isEmpty() && eated2.isEmpty()) {
                return eatedMovesR;
            } else {
                return moves;
            }
        } else {
            if (!eated1.isEmpty() && !eated2.isEmpty()) {
                return alleatedMovesB;
            } else if (!eated1.isEmpty() && eated2.isEmpty()) {
                return eatedMovesBL;
            } else if (eated1.isEmpty() && !eated2.isEmpty()) {
                return eatedMovesBR;
            } else {
                return movesB;
            }
        }
    }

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
    public final String getName() {
        return CheckersPawn.NAME;
    }
}
