package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class Pawn extends Piece {

    private boolean isFirstMove = true;  
    public Pawn(final Box piecePosition, final Colour pieceColour) {
        super(piecePosition, pieceColour);
        this.setName("Pawn");
    }

    @Override
    public List<Box> possibleMoves(final Board b) {
        final int x = this.getBox().getX();
        final int y = this.getBox().getY();
        final List<Box> moves = new LinkedList<>();
        
        if (this.getColour() == Colour.White) {
            if (isFirstMove) {
                if ((b.getBox(x, y + 2).isEmpty()) && (b.getBox(x, y + 1).isEmpty())) {
                    moves.add(b.getBox(x, y + 2));
                    moves.add(b.getBox(x, y + 1));
                    this.isFirstMove = false;
                }
                this.checkBoxMoves(this, moves, b);
                return moves;
            } else {
            if (this.checkRange(x, y + 1)) {
                if (b.getBox(x, y + 1).isEmpty()) {
                    moves.add(b.getBox(x, y + 1));
                }
            }       
            /*  check if there is a piece of the opponent in the 
             *  box north-east of the piece
             */
            if (this.checkRange(x + 1, y + 1)) {
                if (!b.getBox(x + 1, y + 1).isEmpty()) {
                    if (b.getBox(x + 1, y + 1).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x + 1, y + 1));
                    }
                }
            }               
            /*  check if there is a piece of the opponent in the 
             *  box north-west of the piece
             */ 
            if (this.checkRange(x - 1, y + 1)) {
                if (!b.getBox(x - 1, y + 1).isEmpty()) {
                    if (b.getBox(x - 1, y + 1).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x - 1, y + 1));
                    }
                }
            }     
            this.checkBoxMoves(this, moves, b);
            return moves;
            }
        } else {
            if (isFirstMove) {
                if ((b.getBox(x, y - 2).isEmpty()) && (b.getBox(x, y - 1).isEmpty())) {
                    moves.add(b.getBox(x, y - 2));
                    moves.add(b.getBox(x, y - 1));
                    this.isFirstMove = false;
                }
                this.checkBoxMoves(this,moves, b);
                return moves;
            } else {
                if (this.checkRange(x, y - 1)) {
                    if (b.getBox(x, y - 1).isEmpty()) {
                        moves.add(b.getBox(x, y - 1));
                    }
                }
                /*  check if there is a piece of the opponent in the 
                 *  box south-east of the piece
                 */
                if (this.checkRange(x + 1, y - 1)) {
                    if (!b.getBox(x + 1, y - 1).isEmpty()) {
                        if (b.getBox(x + 1, y - 1).getPiece().get().getColour() != this.getColour()) {
                            moves.add(b.getBox(x + 1, y - 1));
                        }
                    }
                }
            /*  check if there is a piece of the opponent in the 
             *  box south-west of the piece
             */ 
                if (this.checkRange(x - 1, y - 1)) {
                    if (!b.getBox(x - 1, y - 1).isEmpty()) {
                        if (b.getBox(x - 1, y - 1).getPiece().get().getColour() != this.getColour()) {
                            moves.add(b.getBox(x - 1, y - 1));
                        }
                    }
                }       
                this.checkBoxMoves(this, moves, b);
                return moves;
            }
        }
    }
}
