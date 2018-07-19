package boardgames.model;

import java.util.LinkedList;
import java.util.List;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.piece.King;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;
import boardgames.view.GameView;
import boardgames.view.GameViewImpl;

public class CheckMateImpl implements CheckMate {

    private final Board board;
    private final ChessGame cg;
    private final King king;
    private final Player player;
    private final Player opponents;

    private boolean simpleCheck = false;
    private List<GameView> observers;
    private List<Box> liberty;
    
    public CheckMateImpl(final Game cg, final Piece king, final Player player) {
        this.cg = (ChessGame) cg;
        this.board = cg.getBoard();
        this.king = (King) king;
        this.player = player;
        this.opponents = this.getOpponents(player);
        this.observers = new LinkedList<>();
        this.liberty = new LinkedList<>();
    }

    public List<Box> getMustMovements() {
        return this.liberty;
    }

    public King getKing() {
        return this.king;
    }  

    public boolean isCheckMate() {
        final List<Box> allMovesPossible = new LinkedList<>();      
        final List<Box> kingPossibilities = this.king.possibleMoves(board);     
        // inserisco nella lista tutte le mosse possibili dei pezzi dell'avversario
        this.opponents.getPlayerPieces().stream().forEach(a -> allMovesPossible.addAll(a.possibleMoves(board)));      
        // per ogni mossa possibile del re controllo se è contenuta in allMovesPossible:
        //     - se sono contenute tutte vuol dire che è scacco matto
        //     - basta una mossa non contenuta per indicare che il re non è sotto scacco (tale mossa verrà inserita 
        //       nella lista delle mosse possibili per liberarsi dallo scacco semplice)
        for (Box a : kingPossibilities) {
            if (!allMovesPossible.contains(a)) {
                this.liberty.add(a);
            }
        }
        if (this.checkEat(allMovesPossible)) {
            if (!liberty.isEmpty()) {
                this.notifyCheck();
                return false;
            } else {
                this.notifyCheckMate();
                return true;
            }
        } 
        return false;
    }

    private Player getOpponents(final Player player) {
        if (player.getColour() == Colour.White) {
            return cg.getPlayer(Colour.Black);
        } else {
            return cg.getPlayer(Colour.White);
        }
    }

    @Override
    public void attach(final GameViewImpl gv) {
        this.observers.add(gv);
    }

    @Override
    public void notifyCheckMate() {
       this.observers.forEach(a -> a.updateCheckMateStatus());
    }

    @Override
    public void notifyCheck() {
        this.observers.forEach(a -> a.updateCheckStatus());
    }
    
    // ritorna true se fra le mosse possibili di tutti i pezzi dell
    // avversario ci sono mosse che possono mangiare il re
    private boolean checkEat(final List<Box> moves) {
        for (Box a : moves) {
            if ((!a.isEmpty() && a.getPiece().get().equals(this.king)) || this.king.possibleMoves(board).contains(a)) {
                return true;
            }
        }
        return false;
    }
}
