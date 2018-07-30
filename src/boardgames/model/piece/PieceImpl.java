package boardgames.model.piece;

import java.util.List;
import java.util.Optional;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class PieceImpl implements Piece {

    private Optional<Box> piecePosition = Optional.empty();
    private Optional<Colour> pieceColour = Optional.empty();
    private Optional<PieceType> type = Optional.empty();
    
    public PieceImpl(final Box piecePosition, final Colour pieceColour) {
        this.piecePosition = Optional.of(piecePosition);
        this.pieceColour = Optional.of(pieceColour);
    }
    
    public void setPieceType(final PieceType type) {
        this.type = Optional.of(type);
    }
    
    public Optional<PieceType> getPieceType() {
        return this.type;
    }
    
    @Override
    public String toString() {
        return piecePosition.get().toString() + ", Colour = " + pieceColour.get();
    }

    public Box getBox() {
            return this.piecePosition.get();
    }

    public void setBox(final Optional<Box> piecePosition) {
        this.piecePosition = piecePosition;
    }

    public Colour getColour() {
        return this.pieceColour.get();
    }

    public String getName() {
        return this.type.get().getName();
    }

    public List<Box> possibleMoves(BoardImpl b) {
        return this.type.get().possibleMoves(b, this.getBox(), this.getColour());
    }
}