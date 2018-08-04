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
    private static final String NAME = "King";

    public List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour myColour) {
        List<Box> moves = this.calcMoves(b, current, myColour);
        List<Box> allPossibleMoves = new LinkedList<>();
        List<PieceImpl> opponents;
        List<Box> effective = new LinkedList<>();       
        King k;
        
        if (myColour.equals(Colour.Black)) {
            opponents = b.getWhitePieces();
        } else {
            opponents = b.getBlackPieces();
        }
        
        opponents.forEach(a -> System.out.println(a.toString()));
        
        for (PieceImpl piece : opponents) {
            if (piece.getName().equals(AllChessPieces.King.toString())) {
                k = (King) piece.getPieceType().get();
                allPossibleMoves.addAll(k.calcMoves(b, piece.getBox().get(), piece.getColour()));
            } else {
                allPossibleMoves.addAll(piece.possibleMoves(b));
            }
        }
        for (Box kingMoves : moves) {
            if (!kingMoves.isEmpty()) {
                // simulo mangiata
                PieceImpl pieceEated = kingMoves.getPiece().get();
                System.out.println(pieceEated.getName());
                current.getPiece().get().setBox(Optional.of(kingMoves));
                kingMoves.setPiece(Optional.of(current.getPiece().get()));
                current.setPiece(Optional.empty());
                pieceEated.setBox(Optional.empty());
                if (pieceEated.getColour().equals(Colour.Black)) {
                    b.getBlackPieces().remove(pieceEated);
                    opponents = b.getBlackPieces();                   
                } else {
                    b.getWhitePieces().remove(pieceEated);
                    opponents = b.getWhitePieces();
                }
            
                allPossibleMoves.clear();
                opponents.forEach(a -> System.out.println(a.toString()));
                
                for (PieceImpl piece : opponents) {
                    if (piece.getName().equals(AllChessPieces.King.toString())) {
                        k = (King) piece.getPieceType().get();
                        allPossibleMoves.addAll(k.calcMoves(b, piece.getBox().get(), piece.getColour()));
                    } else {
                        System.out.println(piece.getName());
                        System.out.println(piece.getBox().toString());
                        allPossibleMoves.addAll(piece.possibleMoves(b));
                    }
                }
                if (!allPossibleMoves.contains(kingMoves)) {
                    effective.add(kingMoves);
                }
                kingMoves.getPiece().get().setBox(Optional.of(current));
                current.setPiece(Optional.of(kingMoves.getPiece().get()));
                kingMoves.setPiece(Optional.of(pieceEated));
                pieceEated.setBox(Optional.of(kingMoves));
                if (pieceEated.getColour().equals(Colour.Black)) {
                    b.getBlackPieces().add(pieceEated);
                } else {
                    b.getWhitePieces().add(pieceEated);
                }
            } else {
             // simulo mossa
                current.getPiece().get().setBox(Optional.of(kingMoves));
                kingMoves.setPiece(Optional.of(current.getPiece().get()));
                current.setPiece(Optional.empty());
                if (myColour.equals(Colour.Black)) {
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
                if (!allPossibleMoves.contains(kingMoves)) {
                    effective.add(kingMoves);
                }
                kingMoves.getPiece().get().setBox(Optional.of(current));
                current.setPiece(Optional.of(kingMoves.getPiece().get()));
                kingMoves.setPiece(Optional.empty());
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
