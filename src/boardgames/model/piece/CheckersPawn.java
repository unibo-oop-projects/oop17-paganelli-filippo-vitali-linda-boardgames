package boardgames.model.piece;

import java.util.*;

import boardgames.model.GameImpl;
import boardgames.model.Player;
import boardgames.model.PlayerImpl;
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
    public final List<PieceImpl> eated3;
    private final Box start;

    public CheckersPawn(final Box position) {
        this.start = position;
        this.eated = new LinkedList<>();
        this.eated1 = new LinkedList<>();
        this.eated2 = new LinkedList<>();
        this.eated3 = new LinkedList<>();

    }

    public List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour colour) {

        final int x = current.getX();
        final int y = current.getY();
        final List<Box> moves = new LinkedList<>();
        final List<Box> movesB = new LinkedList<>();
        final List<Box> eatedMovesL = new LinkedList<>();
        final List<Box> eatedMovesR = new LinkedList<>();
        final List<Box> AlleatedMoves = new LinkedList<>();
        final List<Box> eatedMovesBL = new LinkedList<>();
        final List<Box> eatedMovesBR = new LinkedList<>();
        final List<Box> AlleatedMovesB = new LinkedList<>();

        if (colour == Colour.White) {
            eated1.clear();
            // eated1.clear();
            // white checkerspawn moves N-E
            if (this.cp.checkRange(x + 1, y + 1) && b.getBox(x + 1, y + 1).get().isEmpty()) {
                moves.add(b.getBox(x + 1, y + 1).get());
            }
            // controllo se deve mangiare
            if (this.cp.checkRange(x + 1, y + 1) && !b.getBox(x + 1, y + 1).get().isEmpty()
                    && b.getBox(x + 1, y + 1).get().getPiece().get().getColour() != colour) {
                if (this.cp.checkRange(x + 2, y + 2) && b.getBox(x + 2, y + 2).get().isEmpty()) {
                    AlleatedMoves.add(b.getBox(x + 2, y + 2).get());
                    eatedMovesR.add(b.getBox(x + 2, y + 2).get());
                    eated1.add(b.getBox(x + 1, y + 1).get().getPiece().get());
                }

                if (this.cp.checkRange(x + 3, y + 3) && !b.getBox(x + 3, y + 3).get().isEmpty()
                        && b.getBox(x + 2, y + 2).get().isEmpty()
                        && b.getBox(x + 3, y + 3).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x + 4, y + 4) && b.getBox(x + 4, y + 4).get().isEmpty()) {
                        eatedMovesR.remove(b.getBox(x + 2, y + 2).get());
                        eatedMovesR.add(b.getBox(x + 4, y + 4).get());
                        AlleatedMoves.remove(b.getBox(x + 2, y + 2).get());
                        AlleatedMoves.add(b.getBox(x + 4, y + 4).get());
                        eated1.add(b.getBox(x + 3, y + 3).get().getPiece().get());
                    }
                }
                if (this.cp.checkRange(x + 5, y + 5) && !b.getBox(x + 5, y + 5).get().isEmpty()
                        && b.getBox(x + 4, y + 4).get().isEmpty()
                        && b.getBox(x + 5, y + 5).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x + 6, y + 6) && b.getBox(x + 6, y + 6).get().isEmpty()) {
                        eatedMovesR.remove(b.getBox(x + 4, y + 4).get());
                        eatedMovesR.add(b.getBox(x + 6, y + 6).get());
                        AlleatedMoves.add(b.getBox(x + 4, y + 4).get());
                        AlleatedMoves.add(b.getBox(x + 6, y + 6).get());
                        eated1.add(b.getBox(x + 5, y + 5).get().getPiece().get());
                    }
                }
            }
            eated2.clear();
            // white checkerspawn moves N-O
            if (this.cp.checkRange(x - 1, y + 1) && b.getBox(x - 1, y + 1).get().isEmpty()) {
                moves.add(b.getBox(x - 1, y + 1).get());
            }
            if (this.cp.checkRange(x - 1, y + 1) && !b.getBox(x - 1, y + 1).get().isEmpty()
                    && b.getBox(x - 1, y + 1).get().getPiece().get().getColour() != colour) {
                if (this.cp.checkRange(x - 2, y + 2) && b.getBox(x - 2, y + 2).get().isEmpty()) {
                    eatedMovesL.add(b.getBox(x - 2, y + 2).get());
                    AlleatedMoves.add(b.getBox(x - 2, y + 2).get());
                    eated2.add(b.getBox(x - 1, y + 1).get().getPiece().get());
                }
                if (this.cp.checkRange(x - 3, y + 3) && !b.getBox(x - 3, y + 3).get().isEmpty()
                        && b.getBox(x - 2, y + 2).get().isEmpty()
                        && b.getBox(x - 3, y + 3).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x - 4, y + 4) && b.getBox(x - 4, y + 4).get().isEmpty()) {
                        eatedMovesL.remove(b.getBox(x - 2, y + 2).get());
                        eatedMovesL.add(b.getBox(x - 4, y + 4).get());
                        AlleatedMoves.remove(b.getBox(x - 2, y + 2).get());
                        AlleatedMoves.add(b.getBox(x - 4, y + 4).get());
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

        }
        if (colour == Colour.Black) {
            eated3.clear();

            // black checerkspawn moves S-O
            if (this.cp.checkRange(x - 1, y - 1) && b.getBox(x - 1, y - 1).get().isEmpty()) {
                movesB.add(b.getBox(x - 1, y - 1).get());
            }
            if (this.cp.checkRange(x - 1, y - 1) && !b.getBox(x - 1, y - 1).get().isEmpty()
                    && b.getBox(x - 1, y - 1).get().getPiece().get().getColour() != colour) {
                if (this.cp.checkRange(x - 2, y - 2) && b.getBox(x - 2, y - 2).get().isEmpty()) {
                    eatedMovesBR.add(b.getBox(x - 2, y - 2).get());
                    eated3.add(b.getBox(x - 1, y - 1).get().getPiece().get());
                }
                if (this.cp.checkRange(x - 3, y - 3) && !b.getBox(x - 3, y - 3).get().isEmpty()
                        && b.getBox(x - 2, y - 2).get().isEmpty()
                        && b.getBox(x - 3, y - 3).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x - 4, y - 4) && b.getBox(x - 4, y - 4).get().isEmpty()) {
                        eatedMovesBR.remove(b.getBox(x - 2, y - 2).get());
                        eatedMovesBR.add(b.getBox(x - 4, y - 4).get());
                        eated3.add(b.getBox(x - 3, y - 3).get().getPiece().get());
                    }
                }
                if (this.cp.checkRange(x - 5, y - 5) && !b.getBox(x - 5, y - 5).get().isEmpty()
                        && b.getBox(x - 4, y - 4).get().isEmpty()
                        && b.getBox(x - 5, y - 5).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x - 6, y - 6) && b.getBox(x - 6, y - 6).get().isEmpty()) {
                        eatedMovesBR.remove(b.getBox(x - 5, y - 5).get());
                        eatedMovesBR.add(b.getBox(x - 6, y - 6).get());
                        eated3.add(b.getBox(x - 5, y - 5).get().getPiece().get());
                    }
                }
            }
        }
        
        eated.clear();
        // black checerkspawn moves S-E
        if (this.cp.checkRange(x + 1, y - 1) && b.getBox(x + 1, y - 1).get().isEmpty()) {
            movesB.add(b.getBox(x + 1, y - 1).get());
        }
        if (this.cp.checkRange(x + 1, y - 1) && !b.getBox(x + 1, y - 1).get().isEmpty()
                && b.getBox(x + 1, y - 1).get().getPiece().get().getColour() != colour) {
            if (this.cp.checkRange(x + 2, y - 2) && b.getBox(x + 2, y - 2).get().isEmpty()) {
                eatedMovesBL.add(b.getBox(x + 2, y - 2).get());
                eated.add(b.getBox(x + 1, y - 1).get().getPiece().get());
            }
            if (this.cp.checkRange(x + 3, y - 3) && !b.getBox(x + 3, y - 3).get().isEmpty()
                    && b.getBox(x + 2, y - 2).get().isEmpty()
                    && b.getBox(x + 3, y - 3).get().getPiece().get().getColour() != colour) {
                if (this.cp.checkRange(x + 4, y - 4) && b.getBox(x + 4, y - 4).get().isEmpty()) {
                    eatedMovesBL.remove(b.getBox(x + 2, y - 2).get());
                    eatedMovesBL.add(b.getBox(x + 4, y - 4).get());
                    eated.add(b.getBox(x + 3, y - 3).get().getPiece().get());
                }
            }
        }

        if (this.cp.checkRange(x + 5, y - 5) && !b.getBox(x + 5, y - 5).get().isEmpty()
                && b.getBox(x + 4, y - 4).get().isEmpty()
                && b.getBox(x + 5, y - 5).get().getPiece().get().getColour() != colour) {
            if (this.cp.checkRange(x + 6, y - 6) && b.getBox(x + 6, y - 6).get().isEmpty()) {
                eatedMovesBL.remove(b.getBox(x + 5, y - 5).get());
                eatedMovesBL.add(b.getBox(x + 6, y - 6).get());
                eated.add(b.getBox(x + 5, y - 5).get().getPiece().get());
            }
        }

        this.cp.checkRangeMoves(moves);
        this.cp.checkBoxMoves(colour, moves, b);

        if (colour == Colour.White) {
            if (!eated1.isEmpty() && !eated2.isEmpty()) {
                return AlleatedMoves;
            } else if (eated1.isEmpty() && !eated2.isEmpty()) {
                return eatedMovesL;
            } else if (!eated1.isEmpty() && eated2.isEmpty()) {
                return eatedMovesR;
            } else {
                return moves;
            }
        } else {
            if (!eated.isEmpty() && !eated3.isEmpty()) {
                return AlleatedMovesB;
            } else if (!eated.isEmpty() && eated3.isEmpty()) {
                return eatedMovesBL;
            } else if (eated.isEmpty() && !eated3.isEmpty()) {
                return eatedMovesBR;
            } else {
                return movesB;
            }
        }
    }
//crearne uno unico per player W e B
    public List<PieceImpl> getPossibleEated() {
        
        if (!eated1.isEmpty()) {
            return eated1;
        } else {
            return eated2;
        }
        
    }

    public List<PieceImpl> getPossibleEatedLeft() {

        if (!eated.isEmpty()) {
            return eated;
        } else {
            return eated3;
        }
    }

    public String getName() {
        return this.name;
    }
}
