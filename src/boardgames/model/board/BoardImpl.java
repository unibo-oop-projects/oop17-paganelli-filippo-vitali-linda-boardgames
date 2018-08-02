package boardgames.model.board;

import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.PieceUtils;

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
        if (this.checkBox(x, y)) {
            return Optional.of(this.allPiecesOnBoard.get(x).get(y));
        } else {
            LOGGER.debug("Coordinates out of range when getting a box");
            return Optional.empty();
        }
    }

    public List<List<Box>> getAllBoxes() {
        return this.allPiecesOnBoard;
    }

    public List<PieceImpl> getWhitePieces() {
        return this.whitePieces;
   }
    
    public void addWhitePiece(final PieceImpl pw) {
        this.whitePieces.add(pw);
    }
    
    public void removeWhitePiece(final PieceImpl pb) {
        this.whitePieces.remove(pb);
    }

    public List<PieceImpl> getBlackPieces() {
        return this.blackPieces;
    }
    
    public void addBlackPiece(final PieceImpl pb) {
        this.blackPieces.add(pb);
    }
    
    public void removeBlackPiece(final PieceImpl pb) {
        this.blackPieces.remove(pb);
    }   

    private boolean checkBox(final int x, final int y) {
        return ((x >= 0) && (x <= PieceUtils.BOARD_SIZE)) && ((y >= 0) && (y <= PieceUtils.BOARD_SIZE));      
    }
}
