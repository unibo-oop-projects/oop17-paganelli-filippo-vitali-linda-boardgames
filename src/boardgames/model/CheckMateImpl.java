package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.King;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;
import boardgames.view.GameViewImpl;

public class CheckMateImpl implements CheckMate {

    private final ChessBoard board;
    private final ChessGame cg;
    private final King king;
    private final Player player;
    private final Player opponents;
    private boolean simpleCheck = false;
    private List<GameViewImpl> observers;
    private List<Box> liberty;
    
    public CheckMateImpl(final Game cg, final Piece king, final Player player) {
        this.cg = (ChessGame) cg;
        this.board = (ChessBoard) cg.getBoard();
        this.king = (King) king;
        this.player = player;
        this.opponents = this.getOpponents(player);
        this.observers = new LinkedList<>();
        this.liberty = new LinkedList<>();
    }

    public boolean isCheck() {      
        return this.simpleCheck;
    }

    public List<Box> movement() {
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
        for (Box a : allMovesPossible) {
            if (!kingPossibilities.contains(a)) {
                this.simpleCheck = true;
                this.liberty.add(a);
            }
        }
        if (!liberty.isEmpty()) {
            this.notifyCheck();
            return false;
        } else {
            this.simpleCheck = false;
            this.notifyCheckMate();
            return true;
        }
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
}
