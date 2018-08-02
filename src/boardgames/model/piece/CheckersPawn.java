package boardgames.model.piece;

import java.util.*;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.utility.Colour;
import boardgames.utility.PieceUtils;

public class CheckersPawn implements PieceType {

    private final PieceUtils cp = new PieceUtils();
    private final String name = "Pawn";
    private Box start;
    public final List<PieceImpl> eated;
    int white = 0;
    int black = 0;

    public CheckersPawn(final Box position) {
        this.start = position;
        this.eated = new LinkedList<>();
    }

    public List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour colour) {

        final int x = current.getX();
        final int y = current.getY();
        final List<Box> moves = new LinkedList<>();
        final List<Box> eatedMoves = new LinkedList<>();
        
        
        if (colour == Colour.White) {
            eated.clear();
            // white checkerspawn moves N-E
            if (this.cp.checkRange(x + 1, y + 1) && b.getBox(x + 1, y + 1).get().isEmpty()) {
                moves.add(b.getBox(x + 1, y + 1).get());
            }
            // controllo se deve mangiare
            if (this.cp.checkRange(x + 1, y + 1)) {
                if (!b.getBox(x + 1, y + 1).get().isEmpty()
                        && b.getBox(x + 1, y + 1).get().getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x + 2, y + 2) && b.getBox(x + 2, y + 2).get().isEmpty()) {
                        eatedMoves.add(b.getBox(x + 2, y + 2).get());
                        eated.add(b.getBox(x + 1, y + 1).get().getPiece().get());
                        this.white++;
                    }
                    if (this.cp.checkRange(x + 3, y + 3)) {
                        if (!b.getBox(x + 3, y + 3).get().isEmpty() && b.getBox(x + 2, y + 2).get().isEmpty()
                                && b.getBox(x + 3, y + 3).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x + 4, y + 4) && b.getBox(x + 4, y + 4).get().isEmpty()) {
                                eatedMoves.remove(b.getBox(x + 2, y + 2).get());
                                eatedMoves.add(b.getBox(x + 4, y + 4).get());
                                eated.add(b.getBox(x + 3, y + 3).get().getPiece().get());
                                white++;
                            }
                        }
                    }
                    if (this.cp.checkRange(x + 5, y + 5)) {
                        if (!b.getBox(x + 5, y + 5).get().isEmpty() && b.getBox(x + 4, y + 4).get().isEmpty()
                                && b.getBox(x + 5, y + 5).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x + 6, y + 6) && b.getBox(x + 6, y + 6).get().isEmpty()) {
                                eatedMoves.remove(b.getBox(x + 5, y + 5).get());
                                eatedMoves.add(b.getBox(x + 6, y + 6).get());
                                eated.add(b.getBox(x + 5, y + 5).get().getPiece().get());
                                white++;
                            }
                        }
                    }

                    // SI MANGIA SOLO A DESTRA O SINISTRA NON SI FANNO I SALTI
                    // if (this.cp.checkRange(x + 1, y + 3)) {
                    // if (!b.getBox(x + 1, y + 3).isEmpty() && b.getBox(x + 2, y + 2).isEmpty()
                    // && b.getBox(x + 1, y + 3).getPiece().get().getColour() != colour) {
                    // if (this.cp.checkRange(x, y + 4) && b.getBox(x, y + 4).isEmpty()) {
                    // eatedMoves.remove(b.getBox(x + 2, y + 2));
                    // eatedMoves.add(b.getBox(x, y + 4));
                    // eated.add(b.getBox(x + 1, y + 3).getPiece().get());
                    // }
                    // }
                    // }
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
                        moves.add(b.getBox(x - 2, y + 2).get());
                        eated.add(b.getBox(x - 1, y + 1).get().getPiece().get());
                        white++;
                    }

                    if (this.cp.checkRange(x - 3, y + 3)) {
                        if (!b.getBox(x - 3, y + 3).get().isEmpty() && b.getBox(x - 2, y + 2).get().isEmpty()
                                && b.getBox(x - 3, y + 3).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x - 4, y + 4) && b.getBox(x - 4, y + 4).get().isEmpty()) {
                                moves.remove(b.getBox(x - 2, y + 2).get());
                                moves.add(b.getBox(x - 4, y + 4).get());
                                eated.add(b.getBox(x - 3, y + 3).get().getPiece().get());
                            }
                        }
                    }
                    if (this.cp.checkRange(x - 5, y + 5)) {
                        if (!b.getBox(x - 5, y + 5).get().isEmpty() && b.getBox(x - 4, y + 4).get().isEmpty()
                                && b.getBox(x - 5, y + 5).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x - 6, y + 6) && b.getBox(x - 6, y + 6).get().isEmpty()) {
                                eatedMoves.remove(b.getBox(x - 5, y + 5).get());
                                eatedMoves.add(b.getBox(x - 6, y + 6).get());
                                eated.add(b.getBox(x - 5, y + 5).get().getPiece().get());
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
                        moves.add(b.getBox(x - 2, y - 2).get());
                        eated.add(b.getBox(x - 1, y - 1).get().getPiece().get());
                        black++;
                    }
                    if (this.cp.checkRange(x - 3, y - 3)) {
                        if (!b.getBox(x - 3, y - 3).get().isEmpty() && b.getBox(x - 2, y - 2).get().isEmpty()
                                && b.getBox(x - 3, y - 3).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x - 4, y - 4) && b.getBox(x - 4, y - 4).get().isEmpty()) {
                                moves.remove(b.getBox(x - 2, y - 2).get());
                                moves.add(b.getBox(x - 4, y - 4).get());
                                eated.add(b.getBox(x - 3, y - 3).get().getPiece().get());
                                black++;
                            }
                        }
                    }
                    if (this.cp.checkRange(x - 5, y - 5)) {
                        if (!b.getBox(x - 5, y - 5).get().isEmpty() && b.getBox(x - 4, y - 4).get().isEmpty()
                                && b.getBox(x - 5, y - 5).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x - 6, y - 6) && b.getBox(x - 6, y - 6).get().isEmpty()) {
                                eatedMoves.remove(b.getBox(x - 5, y - 5).get());
                                eatedMoves.add(b.getBox(x - 6, y - 6).get());
                                eated.add(b.getBox(x - 5, y - 5).get().getPiece().get());
                                black++;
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
                            moves.add(b.getBox(x + 2, y - 2).get());
                            eated.add(b.getBox(x + 1, y - 1).get().getPiece().get());
                            black++;
                    }
                    if (this.cp.checkRange(x + 3, y - 3)) {
                        if (!b.getBox(x + 3, y - 3).get().isEmpty() && b.getBox(x + 2, y - 2).get().isEmpty()
                                && b.getBox(x + 3, y - 3).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x + 4, y - 4) && b.getBox(x + 4, y - 4).get().isEmpty()) {
                                moves.remove(b.getBox(x + 2, y - 2).get());
                                moves.add(b.getBox(x + 4, y - 4).get());
                                eated.add(b.getBox(x + 3, y - 3).get().getPiece().get());
                                black++;
                            }
                        }
                    }
                    if (this.cp.checkRange(x + 5, y - 5)) {
                        if (!b.getBox(x + 5, y - 5).get().isEmpty() && b.getBox(x + 4, y - 4).get().isEmpty()
                                && b.getBox(x + 5, y - 5).get().getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x + 6, y - 6) && b.getBox(x + 6, y - 6).get().isEmpty()) {
                                eatedMoves.remove(b.getBox(x + 5, y - 5).get());
                                eatedMoves.add(b.getBox(x + 6, y - 6).get());
                                eated.add(b.getBox(x + 5, y - 5).get().getPiece().get());
                                black++;
                            }
                        }
                    }
                }
            }
        }

        this.cp.checkRangeMoves(moves);
        this.cp.checkBoxMoves(colour, moves, b);

        if (eated.isEmpty()) {
            return moves;
        } else {
            return eatedMoves;
        }
    }

    public List<PieceImpl> getPossibleEated() {
        return eated;
    }
    
    public int checkWin(final Colour colour) {
       if(colour == Colour.White) {
           return white;
       } else {
           return black;
       }
    }

    public String getName() {
        return this.name;
    }
}
