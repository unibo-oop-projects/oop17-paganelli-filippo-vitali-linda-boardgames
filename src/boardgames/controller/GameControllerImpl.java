package boardgames.controller;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import boardgames.model.CheckTimedWinner;
import boardgames.model.CheckTimedWinnerImpl;
import boardgames.model.CheckersGame;
import boardgames.model.ChessGame;

import boardgames.model.GameImpl;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.BoardGame;
import boardgames.utility.Colour;
import boardgames.view.board.BoardView;
import boardgames.view.board.CheckersBoardView;
import boardgames.view.board.ChessBoardView;
import boardgames.view.game.CheckersView;
import boardgames.view.game.ChessView;
import boardgames.view.game.GameView;
import boardgames.view.game.TimedGameView;
import boardgames.view.game.TimedGameViewImpl;

/**
 * This class implement the controller responsible of the game that will be
 * launched.
 *
 */
public final class GameControllerImpl implements GameController {

    private static final GameControllerImpl SINGLETON = new GameControllerImpl();

    private static final Logger LOGGER = LogManager.getLogger(GameControllerImpl.class.getName());


    private boolean timed;

    private boolean isFirstMove;
    private GameImpl model;
    private GameView gView;
    private Optional<PieceImpl> selectedPiece;
    private Box pieceMoved;
    private BoardImpl modelBoard;
    private BoardView boardView;
    private Colour turn;
    private CheckTimedWinner ctw;
    private BoardGame gameType;
    private TimedGameView tgv;
    private static final Integer MAX_MINUTES = 1;

    private GameControllerImpl() {
        this.turn = Colour.White;
        this.selectedPiece = Optional.empty();
        this.pieceMoved = null;
        this.isFirstMove = true;
        this.gameType = null;
    }

    /** Get the unique ControllerImpl instance of the application.
     * @return the unique instance of the controller
     * 
     */
    public static GameControllerImpl getGameControllerImpl() {
        return SINGLETON;
    }

    @Override
    public void setGameConfiguration(final BoardGame game, final boolean isTimed) {
        gameType = game;
        this.timed = isTimed;

        if (gameType.equals(BoardGame.CHESS)) {
            this.model = new ChessGame();
            this.boardView = new ChessBoardView(this);
            this.gView = new ChessView(this, this.boardView);
        } else {
            this.model = new CheckersGame();
            this.boardView = new CheckersBoardView(this);
            this.gView = new CheckersView(this, this.boardView);
        }

        this.modelBoard = model.getBoard();

        this.gView.drawGraphics();
        this.model.attach(this.gView);
        
        GameStopwatch.configTimer(MAX_MINUTES);

        if (isTimed) {
            LOGGER.trace("Timed match");
            this.gView.setTimerPanelVisible();
            this.tgv = new TimedGameViewImpl(this);
            GameStopwatch.setTgv(tgv);
            GameStopwatch.wStart();
            this.ctw = new CheckTimedWinnerImpl(this.model);
        } else {
            GameStopwatch.playTimeStart();
        }

    }

    @Override
    public BoardImpl getGameBoard() {
        return this.modelBoard;
    }

    @Override
    public List<PieceImpl> getGamePieces() {
        final List<PieceImpl> allPieces = new ArrayList<>();
        allPieces.addAll(this.modelBoard.getBlackPieces());
        allPieces.addAll(this.modelBoard.getWhitePieces());
        return allPieces;

    }

    @Override
    public List<Box> getPossibleMoves(final Optional<PieceImpl> p) {
        if (this.isRightTurn()) {
            if(model.getMustMoves(turn).getY().isEmpty()) {
                return p.get().possibleMoves(model.getBoard());
            }
            selectedPiece = model.getMustMoves(turn).getX();
            return model.getMustMoves(turn).getY();
        } else {
            return Collections.emptyList();
        }
    }

    @Override
    public void setPieceToMove(final Optional<PieceImpl> p) {
        this.selectedPiece = p;

    }

    @Override
    public List<PieceImpl> getEatedPiece() {
        return model.getLastPieceEated();
    }

    @Override
    public Optional<PieceImpl> getPieceToMove() {
        return this.selectedPiece;
    }

    @Override
    public boolean isRightTurn() {
        return selectedPiece.get().getColour() == turn;
    }

    @Override
    public void movePieceTo(final Box b) {
        if (this.isRightTurn()) {
            LOGGER.debug("selectedPiece impostato in precedenza è nel box:" + selectedPiece.get().getBox());
            LOGGER.debug("Posizione passata da view in cui spostare il pezzo: " + b);

            if (model.move(turn, selectedPiece.get(), b)) {
                this.changeTurn();
                this.gView.drawMove(selectedPiece.get().getBox(), b);
                this.model.updateMove(selectedPiece.get(), b);
                this.pieceMoved = b;
                setPieceToMove(Optional.empty());

            }
        }
    }

    @Override
    public Colour getTurn() {
        return this.turn;
    }

    @Override
    public void changeTurn() {
       LOGGER.debug("CAMBIO TURNO " + model.getLastPieceEated());
        this.arrangeTimers();
        this.turn = turn.equals(Colour.Black) ? Colour.White : Colour.Black;
        LOGGER.trace("Is now " + turn + " turn");
    }

    @Override
    public void arrangeTimers() {
        if (timed) {
            if (isFirstMove) {
                GameStopwatch.bStart();
                LOGGER.debug("Black timer has started");
                GameStopwatch.getWstopwatch().suspend();
                isFirstMove = false;
            } else {
                if (turn.equals(Colour.White)) {
                    LOGGER.debug("White stopwatch has suspended");
                    GameStopwatch.getWstopwatch().suspend();
                    LOGGER.debug("Black stopwatch has resumed");
                    GameStopwatch.getBstopwatch().resume();
                } else if (turn.equals(Colour.Black)) {
                    LOGGER.debug("White stopwatch has resumed");
                    GameStopwatch.getWstopwatch().resume();
                    LOGGER.debug("Black stopwatch has suspended");
                    GameStopwatch.getBstopwatch().suspend();
                }
            }
        }
    }

    @Override
    public void doPiecePromotion(final String upgraded) {
        model.promotion(pieceMoved.getPiece().get().getColour(), upgraded);
    }

    @Override
    public Box pieceMovedTo() {
        return this.pieceMoved;
    }

    @Override
    public Colour getOppositePlayerColour() {
        return turn.equals(Colour.Black) ? Colour.White : Colour.Black;
    }

    @Override
    public Optional<Colour> getTimedWinner() {
        return this.ctw.checkPieceNumber();
    }

    @Override
    public boolean isTimed() {
        return timed;
    }
    
    
    public BoardGame getGameType() {
        return this.gameType;
    }
    

}
