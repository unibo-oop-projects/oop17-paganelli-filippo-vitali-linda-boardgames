package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.Bishop;
import boardgames.model.piece.Knight;
import boardgames.model.piece.PieceImpl;
import boardgames.model.piece.Queen;
import boardgames.model.piece.Rook;
import boardgames.utility.AllChessPieces;
import boardgames.utility.Colour;
import boardgames.view.game.GameView;

public class ChessGame extends GameImpl {

    private static final int WHITE_KING_X = 4;
    private static final int WHITE_KING_Y = 0; 
    private static final int BLACK_KING_X = 4;
    private static final int BLACK_KING_Y = 7;
    private final CheckMateImpl kingW;
    private final CheckMateImpl kingB;
    private static final Logger LOGGER = LogManager.getLogger(ChessGame.class.getName());

    public ChessGame() {
        super();
        this.getBoard().setBoardType(new ChessBoard());
        this.getBoard().reset();
        this.setPlayer(Colour.White, new PlayerImpl(Colour.White, this.getBoard()));
        this.setPlayer(Colour.Black, new PlayerImpl(Colour.Black, this.getBoard()));
        this.kingW = new CheckMateImpl(this, this.getBoard().getBox(WHITE_KING_X, WHITE_KING_Y).get().getPiece().get(), this.getPlayer(Colour.White));
        this.kingB = new CheckMateImpl(this, this.getBoard().getBox(BLACK_KING_X, BLACK_KING_Y).get().getPiece().get(), this.getPlayer(Colour.Black));
    }

    public void checkPromotion(final PieceImpl pieceToMove, final Box newPosition) {
        // controllo se il pezzo passato è un pedone
        if (pieceToMove.getName().equals(AllChessPieces.Pawn.toString())) {
            // se il pedone è bianco per essere promosso deve arrivare in un qualsiasi box dell'
            // ultima riga, quindi verifico solo la Y
            if (pieceToMove.getColour() == Colour.White && newPosition.getY() == UPPER_BOUND) {
                this.notifyPromotion();
            } else if (pieceToMove.getColour() == Colour.Black && newPosition.getY() == LOWER_BOUND) {
                this.notifyPromotion();
            }
        }
    }
    
    public boolean checkEat(Box newPosition, PieceImpl pieceToMove) {
    if ((!newPosition.isEmpty()) && (newPosition.getPiece().get().getColour() != pieceToMove.getColour())) {
        this.eat(pieceToMove, newPosition.getPiece().get());
        return true;
        } else {
            return false;
        }
    }
    
    public void eat(final PieceImpl hungry, final PieceImpl pieceEaten) { 
        this.lastPieceEated.add(pieceEaten);
        this.getPlayer(pieceEaten.getColour()).getPlayerPieces().remove(pieceEaten);
        if (pieceEaten.getColour().equals(Colour.Black)) {
            this.getBoard().removeBlackPiece(pieceEaten);
        } else {
            this.getBoard().removeWhitePiece(pieceEaten);
        }
    }
    
    public void promotion(final Colour player, final String pieceUpgraded) {
        final Box boxU = this.getLastPieceMoved().getBox().get();
        final PieceImpl upgraded = new PieceImpl(boxU, player);
        boxU.setPiece(Optional.of(upgraded));
        upgraded.setBox(Optional.of(boxU));
        switch (pieceUpgraded) {
            case "Queen" : upgraded.setPieceType(new Queen());
                           break;
            case "Rook"  : upgraded.setPieceType(new Rook());
                           break;
            case "Knight": upgraded.setPieceType(new Knight());
                           break;
            case "Bishop": upgraded.setPieceType(new Bishop());      
                           break;
        }       
        this.getPlayer(player).getPlayerPieces().remove(this.getLastPieceMoved());
        this.getPlayer(player).getPlayerPieces().add(upgraded);
        if (player.equals(Colour.Black)) {
            this.getBoard().removeBlackPiece(this.getLastPieceMoved());
            this.getBoard().addBlackPiece(upgraded);
            this.setLastPieceMoved(Optional.of(upgraded));
        } else {
            this.getBoard().removeWhitePiece(this.getLastPieceMoved());
            this.getBoard().addWhitePiece(upgraded);
            this.setLastPieceMoved(Optional.of(upgraded));
        }
        this.checkWinner(player);        
    }

    @Override
    public boolean checkWinner(final Colour player) {
        if (player == Colour.White) {
            if (this.kingB.isCheckMate(this.getLastPieceMoved())) {
                return true;
            }
        } else {
            if (this.kingW.isCheckMate(this.getLastPieceMoved())) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public void attach(final GameView gv) {
        super.attach(gv);
        this.kingB.attach(gv);
        this.kingW.attach(gv);
    }
    
    public CheckMateImpl getWhiteKingCheckMateController() {
        return this.kingW;
    }
    
    public CheckMateImpl getBlackKingCheckMateController() {
        return this.kingB;
    }

    @Override
    public boolean checkMove(Box newPosition, PieceImpl pieceToMove) {
        List<Box> opponentsMoves = new LinkedList<>();
        boolean canMove = false;
        if (pieceToMove.possibleMoves(this.getBoard()).contains(newPosition)) {
            if (!pieceToMove.getName().equals(AllChessPieces.King.toString())) {
                Box from = pieceToMove.getBox().get();
                if (newPosition.isEmpty()) {
                    // simulo mossa               
                    newPosition.setPiece(Optional.of(pieceToMove));
                    from.setPiece(Optional.empty());
                    if (pieceToMove.getColour().equals(Colour.Black)) {
                        this.getPlayer(Colour.White).getPlayerPieces().forEach(piece -> opponentsMoves.addAll(piece.possibleMoves(this.getBoard())));
                        if (!opponentsMoves.contains(this.kingB.getKing().getBox().get())) {
                            canMove = true;
                        }
                    } else {
                        this.getPlayer(Colour.Black).getPlayerPieces().forEach(piece -> opponentsMoves.addAll(piece.possibleMoves(this.getBoard())));
                        if (!opponentsMoves.contains(this.kingW.getKing().getBox().get())) {
                            canMove = true;
                        }
                    }
                    from.setPiece(Optional.of(pieceToMove));
                    pieceToMove.setBox(Optional.of(from));
                    newPosition.setPiece(Optional.empty());
                } else {
                    // simulo mangiata
                    PieceImpl temp = newPosition.getPiece().get();
                    temp.setBox(Optional.empty());
                    newPosition.setPiece(Optional.of(pieceToMove));
                    from.setPiece(Optional.empty());
                    if (pieceToMove.getColour().equals(Colour.Black)) {
                        this.getPlayer(Colour.White).getPlayerPieces().remove(temp);
                        this.getPlayer(Colour.White).getPlayerPieces().forEach(piece -> opponentsMoves.addAll(piece.possibleMoves(this.getBoard())));
                        if (!opponentsMoves.contains(this.kingB.getKing().getBox().get())) {
                            canMove = true;
                        }
                        this.getPlayer(Colour.White).getPlayerPieces().add(temp);
                    } else {
                        this.getPlayer(Colour.Black).getPlayerPieces().remove(temp);
                        this.getPlayer(Colour.Black).getPlayerPieces().forEach(piece -> opponentsMoves.addAll(piece.possibleMoves(this.getBoard())));
                        if (!opponentsMoves.contains(this.kingW.getKing().getBox().get())) {
                            canMove = true;
                        }
                        this.getPlayer(Colour.Black).getPlayerPieces().add(temp);
                    }
                    temp.setBox(Optional.of(newPosition));
                    from.setPiece(Optional.of(pieceToMove));
                    pieceToMove.setBox(Optional.of(from));
                    newPosition.setPiece(Optional.of(temp));              
                }
            } else {
                canMove = true;
            }
        }
        if (!canMove) {
            LOGGER.debug("you can't move the " + pieceToMove.getName() + "in the Box " + newPosition.toString() + " because the king becomes in check");
        }
        return canMove;
    }
}
