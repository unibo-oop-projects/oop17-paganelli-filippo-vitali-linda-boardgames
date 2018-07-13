package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

public class ChessGame extends Game {

    private final static int WHITE_KING_X = 3;
    private final static int WHITE_KING_Y = 0; 
    private final static int BLACK_KING_X = 3;
    private final static int BLACK_KING_Y = 7;  
    private final Piece whiteKing;
    private final Piece blackKing;

    public ChessGame(final boolean isTimed) {
        this.board = new ChessBoard();
        this.timed = isTimed;
        this.board.reset();
        this.whiteKing = board.getBox(WHITE_KING_X, WHITE_KING_Y).getPiece().get();
        this.blackKing = board.getBox(BLACK_KING_X, BLACK_KING_Y).getPiece().get();
        this.whiteGraveyard = new LinkedList<>();
        this.blackGraveyard = new LinkedList<>();
        this.whitePlayer = new PlayerImpl(Colour.White, board);
        this.blackPlayer = new PlayerImpl(Colour.Black, board);
    }


    public boolean move(final Colour player, final Piece pieceToMove, final Box newPosition) {

        final Box currentPosition = pieceToMove.getBox();
        //controllo se il giocatore possiede il pezzo passato
        if (this.getPlayer(player).getPlayerPieces().contains(pieceToMove)) {
            //controllo se il pezzo può spostarsi nella nuova posizione indicata
            if(pieceToMove.possibleMoves(board).contains(newPosition)) {
                //se è presente un pezzo avversario lo mangia e si sposta
                if((!newPosition.isEmpty()) && (newPosition.getPiece().get().getColour() != pieceToMove.getColour())) {
                    this.eat(pieceToMove,newPosition.getPiece().get());
                    
                } else {
                    //se no si sposta
                    pieceToMove.setBox(newPosition);
                    board.getBox(newPosition.getX(), newPosition.getY()).setPiece(Optional.of(pieceToMove));
                    return true;
                }            
                
                //aggiorno il box precedente del pezzo spostato
                currentPosition.setPiece(Optional.empty());
                return true;
            } else {
                return false;
            }
        }
        
        return false;
    }


    public void eat(final Piece hungry,final Piece pieceEaten) { 
        if(pieceEaten.getColour() == Colour.Black) {
            //se il pezzo da mangiare è nero va aggiunto nel cimitero bianco
            this.whiteGraveyard.add(pieceEaten.getName());
        } else {
            this.blackGraveyard.add(pieceEaten.getName());
        }
        
        // il pezzo affamato si sposta sul pezzo avversario mangiandolo
        hungry.setBox(pieceEaten.getBox());
        // aggiorno il box
        pieceEaten.getBox().setPiece(Optional.of(hungry));
        // elimino il pezzo mangiato
        this.getPlayer(pieceEaten.getColour()).getPlayerPieces().remove(pieceEaten);
        this.eated = true;
    }

    public boolean isCheckMate(final Colour playerWhoEatKing) {
        final List<Box> allMovesPossible = new LinkedList<>();      
        
        this.getPlayer(playerWhoEatKing).getPlayerPieces().stream().forEach(a -> allMovesPossible.addAll(a.possibleMoves(board)));
        
        if(playerWhoEatKing == Colour.Black) {
            //per ogni mossa possibile del re bianco, controllo se è contenuta tra le mosse possibili dei pezzi neri
            for(int i = 0; i < this.whiteKing.possibleMoves(board).size(); i++) {
                //basta una mossa del re non contenuta per indicare che non è scacco matto
                //poiche il re può muoversi in quella posizione senza essere mangiato
                for(int j = 0; j < allMovesPossible.size(); j++) {
                    if(!allMovesPossible.get(j).equals(this.whiteKing.possibleMoves(board).get(i))) {
                        return false;
                    }
                }
            }
            return true;
            
        } else {      
          //per ogni mossa possibile del re nero, controllo se è contenuta tra le mosse possibili dei pezzi bianchi
            for(int i = 0; i < this.blackKing.possibleMoves(board).size(); i++) {
                //basta una mossa del re non contenuta per indicare che non è scacco matto
                //poiche il re può muoversi in quella posizione senza essere mangiato
                for(int j = 0; j < allMovesPossible.size(); j++) {
                    if(!allMovesPossible.get(j).equals(this.blackKing.possibleMoves(board).get(i))) {
                        return false;
                    }
                }
            }
            return true;
            
        }
    }


    @Override
    public boolean isWinner(Colour player) {
        if(this.isCheckMate(player)) {
            return true;
        } else {
            return false;
        }
    }
    
    


}

