package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.utility.AllChessPieces;
import boardgames.utility.Colour;
import boardgames.utility.PieceUtils;

public class King implements PieceType {
    private final PieceUtils pu = new PieceUtils();
    private final static String NAME = "King";

    public List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour colour) {
        List<Box> moves = this.calcMoves(b, current, colour);
        List<Box> allPossibleMoves = new LinkedList<>();
        List<PieceImpl> opponents;
        List<Box> effective = new LinkedList<>();       
        King k;
        
        if (colour.equals(Colour.Black)) {
            opponents = b.getWhitePieces();
        } else {
            opponents = b.getBlackPieces();
        }
        for (PieceImpl a : opponents) {
            if (a.getName().equals(AllChessPieces.King.toString())) {
                k = (King) a.getPieceType().get();
                allPossibleMoves.addAll(k.calcMoves(b, a.getBox().get(), a.getColour()));
            } else {
                allPossibleMoves.addAll(a.possibleMoves(b));
            }
        }
        for (Box c : moves) {
            if (!c.isEmpty()) {
                // simulo mangiata
                PieceImpl temp = c.getPiece().get();
                current.getPiece().get().setBox(Optional.of(c));
                c.setPiece(Optional.of(current.getPiece().get()));
                current.setPiece(Optional.empty());
                temp.setBox(Optional.empty());
                if (temp.getColour().equals(Colour.Black)) {
                    b.getBlackPieces().remove(temp);
                    opponents = b.getBlackPieces();
                } else {
                    b.getWhitePieces().remove(temp);
                    opponents = b.getWhitePieces();
                }
                allPossibleMoves.clear();
                for (PieceImpl a : opponents) {
                    if (a.getName().equals(AllChessPieces.King.toString())) {
                        k = (King) a.getPieceType().get();
                        allPossibleMoves.addAll(k.calcMoves(b, a.getBox().get(), a.getColour()));
                    } else {
                        allPossibleMoves.addAll(a.possibleMoves(b));
                    }
                }
                if (!allPossibleMoves.contains(c)) {
                    effective.add(c);
                }
                c.getPiece().get().setBox(Optional.of(current));
                current.setPiece(Optional.of(c.getPiece().get()));
                c.setPiece(Optional.of(temp));
                temp.setBox(Optional.of(c));
                if (temp.getColour().equals(Colour.Black)) {
                    b.getBlackPieces().add(temp);
                } else {
                    b.getWhitePieces().add(temp);
                }
            } else {
             // simulo mossa
                current.getPiece().get().setBox(Optional.of(c));
                c.setPiece(Optional.of(current.getPiece().get()));
                current.setPiece(Optional.empty());
                if (colour.equals(Colour.Black)) {
                    opponents = b.getWhitePieces();
                } else {
                    opponents = b.getBlackPieces();
                }
                allPossibleMoves.clear();
                for (PieceImpl a : opponents) {
                    if (a.getName().equals(AllChessPieces.King.toString())) {
                        k = (King) a.getPieceType().get();
                        allPossibleMoves.addAll(k.calcMoves(b, a.getBox().get(), a.getColour()));
                    } else {
                        allPossibleMoves.addAll(a.possibleMoves(b));
                    }
                }
                if (!allPossibleMoves.contains(c)) {
                    effective.add(c);
                }
                c.getPiece().get().setBox(Optional.of(current));
                current.setPiece(Optional.of(c.getPiece().get()));
                c.setPiece(Optional.empty());
            }
        }
        return effective;
    }

    /**
     * 
     * @param b the Board where the King moves
     * @param current a Box indicating the current position of the King
     * @param colour the Colour of the King
     * @return a List of Box containing the possible moves of King without check if it can be eated
     */
    public List<Box> calcMoves(final BoardImpl b, final Box current, final Colour colour) {
        final int x = current.getX();
        final int y = current.getY();
        final List<Box> moves = new LinkedList<>();

        if (this.pu.checkRange(x + 1, y) && this.pu.checkOpponent(x + 1, y, colour, b)) {
            moves.add(b.getBox(x + 1, y).get());
        }
        if (this.pu.checkRange(x, y + 1) && this.pu.checkOpponent(x, y + 1, colour, b)) {
            moves.add(b.getBox(x, y + 1).get());
        }
        if (this.pu.checkRange(x - 1, y) && this.pu.checkOpponent(x - 1, y, colour, b)) {
            moves.add(b.getBox(x - 1, y).get());
        }
        if (this.pu.checkRange(x, y - 1) && this.pu.checkOpponent(x, y - 1, colour, b)) {
            moves.add(b.getBox(x, y - 1).get());
        }
        if (this.pu.checkRange(x + 1, y + 1) && this.pu.checkOpponent(x + 1, y + 1, colour, b)) {
            moves.add(b.getBox(x + 1, y + 1).get());
        }
        if (this.pu.checkRange(x - 1, y - 1) && this.pu.checkOpponent(x - 1, y - 1, colour, b)) {
            moves.add(b.getBox(x - 1, y - 1).get());
        }
        if (this.pu.checkRange(x + 1, y - 1) && this.pu.checkOpponent(x + 1, y - 1, colour, b)) {
            moves.add(b.getBox(x + 1, y - 1).get());
        }
        if (this.pu.checkRange(x - 1, y + 1) && this.pu.checkOpponent(x - 1, y + 1, colour, b)) {
            moves.add(b.getBox(x - 1, y + 1).get());
        }
        return moves;
    }

    public String getName() {
        return NAME;
    }
}
