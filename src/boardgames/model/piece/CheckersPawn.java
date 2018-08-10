package boardgames.model.piece;

import java.util.*;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.utility.Colour;
import boardgames.utility.PieceUtilsImpl;

public class CheckersPawn implements PieceType {

    private final PieceUtilsImpl cp = new PieceUtilsImpl();
    private final String name = "Pawn";
    public final List<PieceImpl> eated;
    public final List<PieceImpl> eated1;
    public final List<PieceImpl> eated2;
    private final Box start;

    public CheckersPawn(final Box position) {
        this.start = position;
        this.eated = new LinkedList<>();
        this.eated1 = new LinkedList<>();
        this.eated2 = new LinkedList<>();

    }

    public List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour colour) {

        final int x = current.getX();
        final int y = current.getY();
        final List<Box> moves = new LinkedList<>();
        final List<Box> eatedMovesL = new LinkedList<>();
        final List<Box> eatedMovesR = new LinkedList<>();
        final List<Box> ALLeatedMoves = new LinkedList<>();

        if (colour == Colour.White) {
            eated.clear();
            eated1.clear();

            // white checkerspawn moves N-E
            if (this.cp.checkRange(x + 1, y + 1) && b.getBox(x + 1, y + 1).get().isEmpty()) {
                moves.add(b.getBox(x + 1, y + 1).get());
            }
            // controllo se deve mangiare
            if (this.cp.checkRange(x + 1, y + 1) && !b.getBox(x + 1, y + 1).get().isEmpty()
                    && b.getBox(x + 1, y + 1).get().getPiece().get().getColour() != colour) {
                if (this.cp.checkRange(x + 2, y + 2) && b.getBox(x + 2, y + 2).get().isEmpty()) {
                    ALLeatedMoves.add(b.getBox(x + 2, y + 2).get());
 
                    eatedMovesR.add(b.getBox(x + 2, y + 2).get());
                    eated1.add(b.getBox(x + 1, y + 1).get().getPiece().get());
                    System.out.println(eated1);
                }

                if (this.cp.checkRange(x + 3, y + 3)) {
                    if (!b.getBox(x + 3, y + 3).get().isEmpty() && b.getBox(x + 2, y + 2).get().isEmpty()
                            && b.getBox(x + 3, y + 3).get().getPiece().get().getColour() != colour) {
                        if (this.cp.checkRange(x + 4, y + 4) && b.getBox(x + 4, y + 4).get().isEmpty()) {
                            eatedMovesR.remove(b.getBox(x + 2, y + 2).get());
                            eatedMovesR.add(b.getBox(x + 4, y + 4).get());
                            ALLeatedMoves.remove(b.getBox(x + 2, y + 2).get());
                            ALLeatedMoves.add(b.getBox(x + 4, y + 4).get());
                            eated1.add(b.getBox(x + 3, y + 3).get().getPiece().get());
                            System.out.println(eated1);
                        }
                    }
                }
                if (this.cp.checkRange(x + 5, y + 5)) {
                    if (!b.getBox(x + 5, y + 5).get().isEmpty() && b.getBox(x + 4, y + 4).get().isEmpty()
                            && b.getBox(x + 5, y + 5).get().getPiece().get().getColour() != colour) {
                        if (this.cp.checkRange(x + 6, y + 6) && b.getBox(x + 6, y + 6).get().isEmpty()) {
                            eatedMovesR.remove(b.getBox(x + 4, y + 4).get());
                            eatedMovesR.add(b.getBox(x + 6, y + 6).get());
                            ALLeatedMoves.add(b.getBox(x + 4, y + 4).get());
                            ALLeatedMoves.add(b.getBox(x + 6, y + 6).get());
                            eated1.add(b.getBox(x + 5, y + 5).get().getPiece().get());

                        }
                    }
                }
            }

            // white checkerspawn moves N-O
            if (this.cp.checkRange(x - 1, y + 1) && b.getBox(x - 1, y + 1).get().isEmpty()) {
                moves.add(b.getBox(x - 1, y + 1).get());
            }

            if (this.cp.checkRange(x - 1, y + 1)) {
                if (!b.getBox(x - 1, y + 1).get().isEmpty()
                        && b.getBox(x - 1, y + 1).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x - 2, y + 2) && b.getBox(x - 2, y + 2).get().isEmpty()) {
                        eatedMovesL.add(b.getBox(x - 2, y + 2).get());
                        ALLeatedMoves.add(b.getBox(x - 2, y + 2).get());
                        eated2.add(b.getBox(x - 1, y + 1).get().getPiece().get());

                    }

                    if (this.cp.checkRange(x - 3, y + 3)) {
                        if (!b.getBox(x - 3, y + 3).get().isEmpty() && b.getBox(x - 2, y + 2).get().isEmpty()
                                && b.getBox(x - 3, y + 3).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x - 4, y + 4) && b.getBox(x - 4, y + 4).get().isEmpty()) {
                                eatedMovesL.remove(b.getBox(x - 2, y + 2).get());
                                eatedMovesL.add(b.getBox(x - 4, y + 4).get());
                                ALLeatedMoves.remove(b.getBox(x - 2, y + 2).get());
                                ALLeatedMoves.add(b.getBox(x - 4, y + 4).get());
                                eated2.add(b.getBox(x - 3, y + 3).get().getPiece().get());

                            }
                        }
                    }
                    if (this.cp.checkRange(x - 5, y + 5)) {
                        if (!b.getBox(x - 5, y + 5).get().isEmpty() && b.getBox(x - 4, y + 4).get().isEmpty()
                                && b.getBox(x - 5, y + 5).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x - 6, y + 6) && b.getBox(x - 6, y + 6).get().isEmpty()) {
                                eatedMovesL.remove(b.getBox(x - 5, y + 5).get());
                                eatedMovesL.add(b.getBox(x - 6, y + 6).get());
                                // eated.add(b.getBox(x - 5, y + 5).get().getPiece().get());

                            }
                        }
                    }
                }
            }
        }

        if (colour == Colour.Black) {
            eated.clear();
            // black checerkspawn moves S-O
            if (this.cp.checkRange(x - 1, y - 1) && b.getBox(x - 1, y - 1).get().isEmpty()) {
                moves.add(b.getBox(x - 1, y - 1).get());
            }

            if (this.cp.checkRange(x - 1, y - 1)) {
                if (!b.getBox(x - 1, y - 1).get().isEmpty()
                        && b.getBox(x - 1, y - 1).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x - 2, y - 2) && b.getBox(x - 2, y - 2).get().isEmpty()) {
                        eatedMovesL.add(b.getBox(x - 2, y - 2).get());
                        eated.add(b.getBox(x - 1, y - 1).get().getPiece().get());

                    }
                    if (this.cp.checkRange(x - 3, y - 3)) {
                        if (!b.getBox(x - 3, y - 3).get().isEmpty() && b.getBox(x - 2, y - 2).get().isEmpty()
                                && b.getBox(x - 3, y - 3).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x - 4, y - 4) && b.getBox(x - 4, y - 4).get().isEmpty()) {
                                eatedMovesL.remove(b.getBox(x - 2, y - 2).get());
                                eatedMovesL.add(b.getBox(x - 4, y - 4).get());
                                eated.add(b.getBox(x - 3, y - 3).get().getPiece().get());
                                
                            }
                        }
                    }
                    if (this.cp.checkRange(x - 5, y - 5)) {
                        if (!b.getBox(x - 5, y - 5).get().isEmpty() && b.getBox(x - 4, y - 4).get().isEmpty()
                                && b.getBox(x - 5, y - 5).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x - 6, y - 6) && b.getBox(x - 6, y - 6).get().isEmpty()) {
                                eatedMovesL.remove(b.getBox(x - 5, y - 5).get());
                                eatedMovesL.add(b.getBox(x - 6, y - 6).get());
                                eated.add(b.getBox(x - 5, y - 5).get().getPiece().get());

                            }
                        }
                    }
                }
            }

            // black checerkspawn moves S-E
            if (this.cp.checkRange(x + 1, y - 1) && b.getBox(x + 1, y - 1).get().isEmpty()) {
                moves.add(b.getBox(x + 1, y - 1).get());
            }

            if (this.cp.checkRange(x + 1, y - 1)) {
                if (!b.getBox(x + 1, y - 1).get().isEmpty()
                        && b.getBox(x + 1, y - 1).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x + 2, y - 2) && b.getBox(x + 2, y - 2).get().isEmpty()) {
                        eatedMovesR.add(b.getBox(x + 2, y - 2).get());
                        eated.add(b.getBox(x + 1, y - 1).get().getPiece().get());

                    }
                    if (this.cp.checkRange(x + 3, y - 3)) {
                        if (!b.getBox(x + 3, y - 3).get().isEmpty() && b.getBox(x + 2, y - 2).get().isEmpty()
                                && b.getBox(x + 3, y - 3).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x + 4, y - 4) && b.getBox(x + 4, y - 4).get().isEmpty()) {
                                eatedMovesR.remove(b.getBox(x + 2, y - 2).get());
                                eatedMovesR.add(b.getBox(x + 4, y - 4).get());
                                eated.add(b.getBox(x + 3, y - 3).get().getPiece().get());

                            }
                        }
                    }
                    if (this.cp.checkRange(x + 5, y - 5)) {
                        if (!b.getBox(x + 5, y - 5).get().isEmpty() && b.getBox(x + 4, y - 4).get().isEmpty()
                                && b.getBox(x + 5, y - 5).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x + 6, y - 6) && b.getBox(x + 6, y - 6).get().isEmpty()) {
                                eatedMovesR.remove(b.getBox(x + 5, y - 5).get());
                                eatedMovesR.add(b.getBox(x + 6, y - 6).get());
                                eated.add(b.getBox(x + 5, y - 5).get().getPiece().get());

                            }
                        }
                    }
                }
            }
        }

        this.cp.checkRangeMoves(moves);
        this.cp.checkBoxMoves(colour, moves, b);
        

        System.out.println("pezzi mangiati" + eated1);
        System.out.println("pezzi 2" + eated2);

        if (!eated1.isEmpty() && !eated2.isEmpty()) {
            return ALLeatedMoves;
        } else if (eated1.isEmpty() && !eated2.isEmpty()) {
            return eatedMovesL;
        } else if (eated2.isEmpty() && !eated1.isEmpty()) {
            return eatedMovesR;
        } else {
            return moves;
        }

    }

    public List<PieceImpl> getPossibleEated() {
        return eated1;
    }

    public List<PieceImpl> getPossibleEatedLeft() {
        return eated2;
    }

    public String getName() {
        return this.name;
    }
}
