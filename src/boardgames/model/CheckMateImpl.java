package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;
import boardgames.view.game.GameView;

public class CheckMateImpl implements CheckMate {

    private final Board board;
    private final ChessGame cg;
    private final Piece king;
    private final Player player;
    private final Player opponents;
    private List<GameView> observers;
    private List<Box> liberty;
    private final static int HELP = 1;
    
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
        this.liberty.clear();
        final List<Box> allPossibleMoves = new LinkedList<>();    
        final List<Box> kingPM = this.king.possibleMoves(board);
        Piece temp;
        Box current;
        kingPM.forEach(a -> System.out.println(a.toString()));
        // inserisco in allMovesPossible tutte le mosse possibili dei pezzi dell'avversario
        this.opponents.getPlayerPieces().forEach(a -> allPossibleMoves.addAll(a.possibleMoves(board)));
        
        //controllo se il pezzo appena mosso può mangiare il re
        if (lastPieceMoved.possibleMoves(board).contains(this.king.getBox())) {
            int i = 0;
            for (Box e : allPossibleMoves) {
                if (e.getPiece().get().equals(this.king)) {
                    i++;
                }
            }
            if (i == HELP) {
                this.helpCall(allPossibleMoves);
                return false;
            }
            
            // se tutte le mosse del re dove non mangia (isEmpty) e dove mangia sono contenute in allPossibleMoves 
            // significa che il re è in scacco matto           
            for (Box c : kingPM) {
                // se il box contiene un pezzo che il re può mangiare
                if (!c.isEmpty()) {
                    // simulazione del re che mangia uno dei possibili pezzi mangiabili
                    temp = c.getPiece().get();         
                    current = this.king.getBox();
                    temp.setBox(null);
                    current.setPiece(Optional.empty());
                    this.king.setBox(Optional.of(c));
                    c.setPiece(Optional.of(this.king));
                    this.opponents.getPlayerPieces().remove(temp);
                    // ricalcolo le possibili mosse
                    this.opponents.getPlayerPieces().forEach(a -> allPossibleMoves.addAll(a.possibleMoves(board)));
                    // se il box in cui il re ha mangiato non è contenuto nella lista allora significa che può muoversi 
                    // li per uscire dallo scacco
                    if (!allPossibleMoves.contains(c)) {
                        this.liberty.add(c);
                    }
                    // ritorno alla situazione iniziale
                    this.opponents.getPlayerPieces().add(temp);
                    c.setPiece(Optional.of(temp));
                    temp.setBox(Optional.of(c));
                    this.king.setBox(Optional.of(current));
                    current.setPiece(Optional.of(this.king));
                } else {
                    // simulo della mossa del re in un box vuoto
                    current = this.king.getBox();
                    current.setPiece(Optional.empty());
                    this.king.setBox(Optional.of(c));
                    c.setPiece(Optional.of(this.king));
                    // ricalcolo le possibili mosse
                    this.opponents.getPlayerPieces().forEach(a -> allPossibleMoves.addAll(a.possibleMoves(board)));
                    // se il box in cui il re si è mosso non è contenuto nella lista allora significa che può muoversi 
                    // li per uscire dallo scacco
                    if (!allPossibleMoves.contains(c)) {
                        this.liberty.add(c);
                    }
                    // rimetto a posto il re
                    this.king.setBox(Optional.of(current));
                    c.setPiece(Optional.empty());
                    current.setPiece(Optional.of(this.king));
                }
            }           
            // se liberty è vuota significa che scacco matto
            if (liberty.isEmpty()) {
                this.notifyCheckMate();
                this.liberty.forEach(a -> System.out.println(a.toString()));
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

    public void attach(final GameView gv) {
        this.observers.add(gv);
    }

    public void notifyCheckMate() {
       this.observers.forEach(a -> a.updateCheckMateStatus());
    }

    public void notifyCheck() {
        this.observers.forEach(a -> a.updateCheckStatus());
    }
}
