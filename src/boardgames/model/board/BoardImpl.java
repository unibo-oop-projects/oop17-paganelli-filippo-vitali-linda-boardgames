package boardgames.model.board;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.Colour;
import boardgames.utility.PieceUtilsImpl;

/**
 * This class implements the functions useful for modeling the common Board.
 */
public class BoardImpl implements Board {

    private List<List<Box>> allPiecesOnBoard;
    private List<PieceImpl> whitePieces;
    private List<PieceImpl> blackPieces;
    private Optional<BoardType> type = Optional.empty();
    private static final Logger LOGGER = LogManager.getLogger(BoardImpl.class.getName());

    public void setBoardType(final BoardType type) {
        this.type = Optional.of(type);
    }

    public Optional<BoardType> getBoardType() {
        return this.type;
    }

    public void reset() {
        try {
            this.allPiecesOnBoard = this.type.get().reset();
            this.whitePieces = this.type.get().getWhiteStartPieces();
            this.blackPieces = this.type.get().getBlackStartPieces();
        } catch (NoSuchElementException e) { 
            LOGGER.debug("BoardType not initialized");
        }
    }

    public Optional<Box> getBox(final int x, final int y) {
        if (!this.checkBox(x, y)) {
            LOGGER.debug("Coordinates out of range when getting a box");
            throw new IllegalArgumentException();
        } else {
            return Optional.of(this.allPiecesOnBoard.get(x).get(y));
        }
    }

    public List<List<Box>> getAllBoxes() {
        return this.allPiecesOnBoard;
    }

    public List<PieceImpl> getWhitePieces() {
        return this.whitePieces;
   }

    public void addWhitePiece(final PieceImpl pw) {
        if (!pw.getColour().equals(Colour.White)) {
            LOGGER.debug("White player can't has a " + pw.getColour().toString() + " piece");
            throw new IllegalArgumentException();
        } else {
            this.whitePieces.add(pw);
        }
    }

    public void removeWhitePiece(final PieceImpl pb) {
        this.whitePieces.remove(pb);
    }

    public List<PieceImpl> getBlackPieces() {
        return this.blackPieces;
    }

    public void addBlackPiece(final PieceImpl pb) {
        if (!pb.getColour().equals(Colour.Black)) {
            LOGGER.debug("Black player can't has a " + pb.getColour().toString() + " piece");
            throw new IllegalArgumentException();
        } else {
            this.blackPieces.add(pb);
        }
    }

    public void removeBlackPiece(final PieceImpl pb) {
        this.blackPieces.remove(pb);
    }

    private boolean checkBox(final int x, final int y) {
        return ((x >= 0) && (x <= PieceUtilsImpl.BOARD_SIZE)) && ((y >= 0) && (y <= PieceUtilsImpl.BOARD_SIZE));
    }
}
