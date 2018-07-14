package boardgames.model;

import java.util.List;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.King;
import boardgames.model.piece.Piece;

public class CheckMateImpl implements CheckMate {

    private final ChessBoard board;
    private final King king;
    private final Player player;
    private boolean check = false;
    private boolean checkMate = false;
    
    public CheckMateImpl(final Board cb, final Piece king, final Player player) {
        this.board = (ChessBoard) cb;
        this.king = (King) king;
        this.player = player;   
    }

    public boolean isCheck() {
        
        return this.check;
    }

    public boolean isCheckMate() {

        return this.checkMate;
    }

    public List<Box> movement() {
        // TODO Auto-generated method stub
        return null;
    }

    public King getKing() {
        return this.king;
    }
    

//    public boolean isCheckMate(final Colour playerWhoEatKing) {
//        final List<Box> allMovesPossible = new LinkedList<>();      
//        
//        this.getPlayer(playerWhoEatKing).getPlayerPieces().stream().forEach(a -> allMovesPossible.addAll(a.possibleMoves(board)));
//        
//        if(playerWhoEatKing == Colour.Black) {
//            //per ogni mossa possibile del re bianco, controllo se è contenuta tra le mosse possibili dei pezzi neri
//            for(int i = 0; i < this.whiteKing.possibleMoves(board).size(); i++) {
//                //basta una mossa del re non contenuta per indicare che non è scacco matto
//                //poiche il re può muoversi in quella posizione senza essere mangiato
//                for(int j = 0; j < allMovesPossible.size(); j++) {
//                    if(!allMovesPossible.get(j).equals(this.whiteKing.possibleMoves(board).get(i))) {
//                        return false;
//                    }
//                }
//            }
//            return true;
//            
//        } else {      
//          //per ogni mossa possibile del re nero, controllo se è contenuta tra le mosse possibili dei pezzi bianchi
//            for(int i = 0; i < this.blackKing.possibleMoves(board).size(); i++) {
//                //basta una mossa del re non contenuta per indicare che non è scacco matto
//                //poiche il re può muoversi in quella posizione senza essere mangiato
//                for(int j = 0; j < allMovesPossible.size(); j++) {
//                    if(!allMovesPossible.get(j).equals(this.blackKing.possibleMoves(board).get(i))) {
//                        return false;
//                    }
//                }
//            }
//            return true;
//            
//        }
//    }


    
}
