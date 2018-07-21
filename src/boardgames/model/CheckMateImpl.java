package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;
import boardgames.view.game.GameView;
import boardgames.view.game.GameViewImpl;

public class CheckMateImpl implements CheckMate {

    private final Board board;
    private final ChessGame cg;
    private final Piece king;
    private final Player player;
    private final Player opponents;
    private List<GameView> observers;
    private List<Box> liberty;
    
    public CheckMateImpl(final Game cg, final Piece king, final Player player) {
        this.cg = (ChessGame) cg;
        this.board = cg.getBoard();
        this.king = king;
        this.player = player;
        this.opponents = this.getOpponents(player);
        this.observers = new LinkedList<>();
        this.liberty = new LinkedList<>();
    }

    public List<Box> getMustMovements() {
        return this.liberty;
    }

    public Piece getKing() {
        return this.king;
    }

    public boolean isCheckMate(final Piece lastPieceMoved) {
        final List<Box> allPossibleMoves = new LinkedList<>();    
        final List<Box> kingPM = this.king.possibleMoves(board);    
        // inserisco in allMovesPossible tutte le mosse possibili dei pezzi dell'avversario
        this.opponents.getPlayerPieces().forEach(a -> allPossibleMoves.addAll(a.possibleMoves(board)));       
        //controllo se il pezzo appena mosso mette il re sotto scacco
        if (lastPieceMoved.possibleMoves(board).contains(this.king.getBox())) {
         // se tutte le mosse del re sono contenute in allPossibleMoves significa che
         // il re è in scacco matto
            if (allPossibleMoves.containsAll(kingPM)) {
                this.notifyCheckMate();
                return true;
            } else {
                Box initial = this.king.getBox();
                for (Box e : kingPM) {
                    
                }
                // altrimenti le mosse non contenute significano che il re è in scacco semplice ed è
                // obbligato a fare quelle mosse per liberarsi
                for (Box b : kingPM) {
                    if (!allPossibleMoves.contains(b)) {
                        this.liberty.add(b);
                    }
                }
            }
            if (this.liberty.isEmpty()) {
                this.notifyCheckMate();
                System.out.println("ciaone");
                return true;
            } else {
                this.notifyCheck();
                System.out.println("ciao");
                this.liberty.forEach(a -> System.out.println(a.toString()));
                return false;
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
}
