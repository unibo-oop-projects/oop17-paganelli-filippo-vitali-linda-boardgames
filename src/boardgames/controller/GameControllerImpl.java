package boardgames.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import boardgames.model.CheckersGame;
import boardgames.model.ChessGame;
import boardgames.model.Game;
import boardgames.model.Player;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.utility.BoardGame;
import boardgames.utility.Colour;
import boardgames.view.GameView;

/**
 * This class implement the controller responsible of the game that will be
 * launched.
 *
 */
public final class GameControllerImpl implements GameController {

    private static final GameControllerImpl SINGLETON = new GameControllerImpl();
    private BoardGame gameType;
    private boolean isTimed;
    private Game model;
    private GameView view;
    private Optional<Piece> selectedPiece;
    private Optional<Piece> pieceToEat;
    private Board board;
    private Colour turn;

    private GameControllerImpl() {
        this.turn = Colour.White;
        this.model = null;
        this.board = null;
        this.view = null;
        this.selectedPiece = Optional.empty();
        this.pieceToEat = Optional.empty();
        this.gameType = null;
    }

    public static GameControllerImpl getGameControllerImpl() {
        return SINGLETON;
    }

    @Override
    public final void startGame() {
        this.model = this.gameType.equals(BoardGame.CHESS) ? new ChessGame(false) : new CheckersGame();
        this.board = model.getBoard();
    }

    @Override
    public Board getGameBoard() {
        return this.board;
    }

    @Override
    public List<Piece> getGamePieces() {
        List<Piece> allPieces = new ArrayList<>();
        allPieces.addAll(this.board.getBlackStartPieces());
        allPieces.addAll(this.board.getWhiteStartPieces());
        return allPieces;

    }

    @Override
    public final void selectGame(final BoardGame game, final boolean isTimed) {
        this.gameType = game;
        this.isTimed = isTimed;
    }

    @Override
    public List<Box> getPossibleMoves(final Optional<Piece> p) {
        if (this.isRightTurn()) {
            return p.get().possibleMoves(model.getBoard());
        } else {
            return Collections.emptyList();
        }
    }

    @Override
    public void setPieceToMove(final Optional<Piece> p) {
        this.selectedPiece = p;

    }
    

    @Override
    public void setPieceToEat(final Optional<Piece> p) {
        this.pieceToEat = p;
        
    }
    
    @Override
    public Optional<Piece> getPieceToEat() {
        return this.pieceToEat;
    }

    @Override
    public Optional<Piece> getPieceToMove() {
        return this.selectedPiece;
    }

    @Override
    public boolean isRightTurn() {
        return selectedPiece.get().getColour() == turn;
    }

    @Override
    public void movePieceTo(final Box b, final GameView gv) {
        if (this.isRightTurn()) {
        view = gv;

//        System.out.println("selectedPiece impostato in precedenza è nel box: " + selectedPiece.get().getBox());
//        System.out.println("Posizione passata da view in cui spostare il pezzo: " + b);

            if (model.move(turn, selectedPiece.get(), b)) {
                view.drawMoves(selectedPiece.get().getBox(), b, model.isEated());
               
                model.updateMove(selectedPiece.get(), b);
                this.changeTurn();
                setPieceToMove(Optional.empty());
                setPieceToEat(Optional.empty());
            }
        }
    }

    @Override
    public Colour getTurn() {
        return this.turn;
    }

    @Override
    public void changeTurn() {
        this.turn = turn.equals(Colour.Black) ? Colour.White : Colour.Black;

    }

    @Override
    public Player getPlayer(final Colour p) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void setPlayer(final Player p) {
        // TODO Auto-generated method stub

    }


}
