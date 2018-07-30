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

    public CheckersPawn(final Box position) {
        this.start = position;
        this.eated = new LinkedList<>();
    }

    public List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour colour) {
        final int x = current.getX();
        final int y = current.getY();
        final List<Box> moves = new LinkedList<>();

        if (colour == Colour.White) {
            eated.clear();
            // white checkerspawn moves N-E
            if (this.cp.checkRange(x + 1, y + 1)) {
                if (b.getBox(x + 1, y + 1).isEmpty())
                    moves.add(b.getBox(x + 1, y + 1));
            }
            // controllo se deve mangiare
            if (this.cp.checkRange(x + 1, y + 1)) {
                if (!b.getBox(x + 1, y + 1).isEmpty()
                        && b.getBox(x + 1, y + 1).getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x + 2, y + 2)) {
                        if (b.getBox(x + 2, y + 2).isEmpty()) {
                            moves.add(b.getBox(x + 2, y + 2));
                            eated.add(b.getBox(x+1, y+1).getPiece().get());
                        }
                    }
                    if (this.cp.checkRange(x + 3, y + 3)) {
                        if (!b.getBox(x + 3, y + 3).isEmpty()
                                && b.getBox(x + 3, y + 3).getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x + 4, y + 4)) {
                                if (b.getBox(x + 4, y + 4).isEmpty()) {
                                    moves.remove(b.getBox(x + 2, y + 2));
                                    moves.add(b.getBox(x + 4, y + 4));
                                    eated.add(b.getBox(x+3, y+3).getPiece().get());
                                }
                            }
                        }
                    }
                }
            }

            // white checkerspawn moves N-O
            if (this.cp.checkRange(x - 1, y + 1)) {
                if (b.getBox(x - 1, y + 1).isEmpty())
                    moves.add(b.getBox(x - 1, y + 1));
            }

            if (this.cp.checkRange(x - 1, y + 1)) {
                if (!b.getBox(x - 1, y + 1).isEmpty()
                        && b.getBox(x - 1, y + 1).getPiece().get().getColour() != colour) {
                    if (this.cp.checkRange(x - 2, y + 2)) {
                        if (b.getBox(x - 2, y + 2).isEmpty())
                            moves.add(b.getBox(x - 2, y + 2));
                        eated.add(b.getBox(x-1, y+1).getPiece().get());
                    }
                    if (this.cp.checkRange(x - 3, y + 3)) {
                        if (!b.getBox(x - 3, y + 3).isEmpty()
                                && b.getBox(x - 3, y + 3).getPiece().get().getColour() != colour) {
                            if (this.cp.checkRange(x - 4, y + 4)) {
                                if (b.getBox(x - 4, y + 4).isEmpty()) {
                                    moves.remove(b.getBox(x - 2, y + 2));
                                    moves.add(b.getBox(x - 4, y + 4));
                                    eated.add(b.getBox(x-3, y+3).getPiece().get());
                                }
                            }
                        }
                    }
                }
            }
        }

        if (colour == Colour.Black) {
            eated.clear();
            // black checerkspawn moves S-O 
            if (this.cp.checkRange(x - 1, y - 1)) {
                if (b.getBox(x - 1, y - 1).isEmpty())
                    moves.add(b.getBox(x - 1, y - 1));
            }

            if (this.cp.checkRange(x - 1, y - 1)) {
                if (!b.getBox(x - 1, y - 1).isEmpty()) {
                    if (b.getBox(x - 1, y - 1).getPiece().get().getColour() != colour) {
                        if (this.cp.checkRange(x - 2, y - 2)) {
                            if (b.getBox(x - 2, y - 2).isEmpty())
                                moves.add(b.getBox(x - 2, y - 2));
                            eated.add(b.getBox(x-1, y-1).getPiece().get());
                        }
                        if (this.cp.checkRange(x - 3, y - 3)) {
                            if (!b.getBox(x - 3, y - 3).isEmpty()
                                    && b.getBox(x - 3, y - 3).getPiece().get().getColour() != colour) {
                                if (this.cp.checkRange(x - 4, y - 4)) {
                                    if (b.getBox(x - 4, y - 4).isEmpty()) {
                                        moves.remove(b.getBox(x - 2, y - 2));
                                        moves.add(b.getBox(x - 4, y - 4));
                                        eated.add(b.getBox(x-3, y-3).getPiece().get());
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // black checerkspawn moves S-E
            if (this.cp.checkRange(x + 1, y - 1)) {
                if (b.getBox(x + 1, y - 1).isEmpty())
                    moves.add(b.getBox(x + 1, y - 1));
            }

            if (this.cp.checkRange(x + 1, y - 1)) {
                if (!b.getBox(x + 1, y - 1).isEmpty()) {
                    if (b.getBox(x + 1, y - 1).getPiece().get().getColour() != colour) {
                        if (this.cp.checkRange(x + 2, y - 2)) {
                            if (b.getBox(x + 2, y - 2).isEmpty())
                                moves.add(b.getBox(x + 2, y - 2));
                            eated.add(b.getBox(x+1, y-1).getPiece().get());
                        }
                        if (this.cp.checkRange(x + 3, y - 3)) {
                            if (!b.getBox(x + 3, y - 3).isEmpty()
                                    && b.getBox(x + 3, y - 3).getPiece().get().getColour() != colour) {
                                if (this.cp.checkRange(x + 4, y - 4)) {
                                    if (b.getBox(x + 4, y - 4).isEmpty()) {
                                        moves.remove(b.getBox(x + 2, y - 2));
                                        moves.add(b.getBox(x + 4, y - 4));
                                        eated.add(b.getBox(x+3, y-3).getPiece().get());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        
        this.cp.checkRangeMoves(moves);
        this.cp.checkBoxMoves(colour, moves, b);
        return moves;
    }

    public List<PieceImpl> getPossibleEated(){
        return eated;
    }
    
    public String getName() {
        return this.name;
    }
}
