package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.King;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

public class CheckMateImpl implements CheckMate {

    private final ChessBoard board;
    private final ChessGame cg;
    private final King king;
    private final Player player;
    private final Player opponents;
    private boolean simpleCheck = false;
    private Box liberty;
    
    public CheckMateImpl(final Game cg, final Piece king, final Player player) {
        this.cg = (ChessGame) cg;
        this.board = (ChessBoard) cg.getBoard();
        this.king = (King) king;
        this.player = player;
        this.opponents = this.getOpponents(player);
    }

    public boolean isCheck() {      
        return this.simpleCheck;
    }

    public Box movement() {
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
        for(int i = 0; i < kingPossibilities.size(); i++) {           
            for(int j = 0; j < allMovesPossible.size(); j++) {
                if(!allMovesPossible.get(j).equals(kingPossibilities.get(i))) {
                    this.simpleCheck = true;
                    this.liberty = kingPossibilities.get(i);
                    return false;
                }
            }
        }
        this.simpleCheck = false;
        return true;
    }

    private Player getOpponents(final Player player) {
        if(player.getColour() == Colour.White) {
            return cg.getPlayer(Colour.Black);
        } else {
            return cg.getPlayer(Colour.White);
        }
    }
    
}
