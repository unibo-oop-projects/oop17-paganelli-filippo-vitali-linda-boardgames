package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.model.piece.PieceImpl;
import boardgames.utility.AllChessPieces;
import boardgames.utility.Colour;
import boardgames.view.game.GameView;

public class CheckMateImpl implements CheckMate {

    private final BoardImpl board;
    private final ChessGame cg;
    private final PieceImpl king;
    private final Player player;
    private final Player opponents;
    private final List<GameView> observers;
    private final List<Box> liberty;
    private static final Logger LOGGER = LogManager.getLogger(CheckMateImpl.class.getName());
    
    public CheckMateImpl(final GameImpl cg, final PieceImpl king, final Player player) {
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

    public PieceImpl getKing() {
        return this.king;
    }

    public boolean isCheckMate(final PieceImpl lastPieceMoved) {
        this.liberty.clear();
        final List<Box> allPossibleMoves = new LinkedList<>();
        final List<Box> kingPM = this.king.possibleMoves(board);
        PieceImpl temp;
        Box current;
        // inserisco in allMovesPossible tutte le mosse possibili dei pezzi dell'avversario
        this.opponents.getPlayerPieces().forEach(a -> allPossibleMoves.addAll(a.possibleMoves(board)));       
        //controllo se il pezzo appena mosso può mangiare il re
        if (lastPieceMoved.possibleMoves(board).contains(this.king.getBox().get())) {
            // se tutte le mosse del re dove non mangia (isEmpty) e dove mangia sono contenute in allPossibleMoves 
            // significa che il re è in scacco matto           
            for (Box c : kingPM) {
                // se il box contiene un pezzo che il re può mangiare
                if (!c.isEmpty()) {
                    // simulazione del re che mangia uno dei possibili pezzi mangiabili
                    temp = c.getPiece().get();         
                    current = this.king.getBox().get();
                    temp.setBox(Optional.empty());
                    current.setPiece(Optional.empty());
                    this.king.setBox(Optional.of(c));
                    c.setPiece(Optional.of(this.king));
                    this.opponents.getPlayerPieces().remove(temp);
                    // ricalcolo le possibili mosse
                    this.opponents.getPlayerPieces().forEach(a -> {
                        allPossibleMoves.addAll(a.possibleMoves(board));
                    });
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
                    current = this.king.getBox().get();
                    current.setPiece(Optional.empty());
                    this.king.setBox(Optional.of(c));
                    c.setPiece(Optional.of(this.king));
                    // ricalcolo le possibili mosse
                    this.opponents.getPlayerPieces().forEach(a -> {
                        allPossibleMoves.addAll(a.possibleMoves(board));
                    });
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
                // se un pezzo dello stesso colore del re può muoversi per togliere il re dallo scacco matto,
                // allora viene segnalato solo lo scacco
                if (this.helpCall()) {
                    LOGGER.debug(this.king.getColour() + this.king.getName() + " check");
                    this.notifyCheck();
                    return false;
                } else {
                    LOGGER.debug(this.king.getColour() + this.king.getName() + " check mate");
                    this.notifyCheckMate();
                    return true;
                }
            } else {
                // liberty contiene qualche mossa quindi è scacco
                LOGGER.debug(this.king.getColour() + this.king.getName() + " check");
                this.notifyCheck();
                return false;
            }
        }
        this.liberty.clear();
        return false;
    }

    public boolean helpCall() {
        final List<Box> allPossibleMoves = new LinkedList<>();
        final List<PieceImpl> myPieces = new LinkedList<>(this.player.getPlayerPieces());
        final Box kingPos = this.king.getBox().get();
        List<Box> pieceMoves = new LinkedList<>();
        for (PieceImpl a : myPieces) {
            pieceMoves.clear();
            if (!a.getName().equals(AllChessPieces.King.toString())) {
                pieceMoves.addAll(a.possibleMoves(board));
            }
            Box current = a.getBox().get();
            PieceImpl temp;
            for (Box b : pieceMoves) {
                if (!b.isEmpty()) {
                    // simulo mangiata
                    temp = b.getPiece().get();
                    a.setBox(Optional.of(b));
                    b.setPiece(Optional.of(a));
                    current.setPiece(Optional.empty());
                    this.opponents.getPlayerPieces().remove(temp);
                    // calcolo mosse possibili dell avversario
                    this.opponents.getPlayerPieces().forEach(d -> {
                        allPossibleMoves.addAll(d.possibleMoves(board));
                    });
                    // se la combinazione di mosse contiene il re significa che non può essere aiutato dalla
                    // mossa effettuata dal pezzo amico
                    if (!allPossibleMoves.contains(kingPos)) {
                        this.opponents.getPlayerPieces().add(temp);
                        allPossibleMoves.clear();
                        current.setPiece(Optional.of(a));
                        a.setBox(Optional.of(current));
                        temp.setBox(Optional.of(b));
                        b.setPiece(Optional.of(temp));
                        // necessario per reimpostare il pedone nella situazione di prima mossa in caso non sia stato ancora mosso
                        if (a.getName().equals(AllChessPieces.Pawn.toString())) {
                            a.possibleMoves(board);
                        }                        
                        this.liberty.add(b);
                        LOGGER.debug("Piece that can help king: " + a.getName() + " in Box: " + b.toString());
                        return true;
                    }
                    this.opponents.getPlayerPieces().add(temp);
                    allPossibleMoves.clear();
                    current.setPiece(Optional.of(a));
                    a.setBox(Optional.of(current));
                    temp.setBox(Optional.of(b));
                    b.setPiece(Optional.of(temp));
                    // necessario per reimpostare il pedone nella situazione di prima mossa in caso non sia stato ancora mosso
                    if (a.getName().equals(AllChessPieces.Pawn.toString())) {
                        a.possibleMoves(board);
                    }
                } else {
                    // simulo mossa
                    b.setPiece(Optional.of(a));
                    a.setBox(Optional.of(b));
                    current.setPiece(Optional.empty());
                    this.opponents.getPlayerPieces().forEach(d -> {
                            allPossibleMoves.addAll(d.possibleMoves(board));
                    });
                    if (!allPossibleMoves.contains(kingPos)) {
                        allPossibleMoves.clear();
                        b.setPiece(Optional.empty());
                        a.setBox(Optional.of(current));
                        current.setPiece(Optional.of(a));
                        // necessario per reimpostare il pedone nella situazione di prima mossa in caso non sia stato ancora mosso
                        if (a.getName().equals(AllChessPieces.Pawn.toString())) {
                            a.possibleMoves(board);
                        }                        
                        this.liberty.add(b);
                        LOGGER.debug("Piece that can help king: " + a.getName() + " in Box: " + b.toString());
                        return true;
                    }
                    allPossibleMoves.clear();
                    b.setPiece(Optional.empty());
                    a.setBox(Optional.of(current));
                    current.setPiece(Optional.of(a));
                    // necessario per reimpostare il pedone nella situazione di prima mossa in caso non sia stato ancora mosso
                    if (a.getName().equals(AllChessPieces.Pawn.toString())) {
                        a.possibleMoves(board);
                    }                   
                }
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
       this.observers.forEach(a -> a.updateWinStatus());
    }

    public void notifyCheck() {
        this.observers.forEach(a -> a.updatePieceStatus());
    }
}
