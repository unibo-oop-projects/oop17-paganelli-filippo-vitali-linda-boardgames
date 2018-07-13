package boardgames.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.board.ChessBoard;
import boardgames.model.piece.Piece;
import boardgames.utility.Colour;

public class ChessGame implements Game {

    private final Board cb;
    private final static int WHITE_KING_X = 3;
    private final static int WHITE_KING_Y = 0; 
    private final static int BLACK_KING_X = 3;
    private final static int BLACK_KING_Y = 7;
    private String winner;
    private final Player whitePlayer;
    private final Player blackPlayer;
    private final List<String> whiteGraveyard;
    private final List<String> blackGraveyard;
    private final Piece whiteKing;
    private final Piece blackKing;
    private final boolean isTimed;
    private Colour gameTurn;
    
    public ChessGame(final boolean isTimed) {
        this.cb = new ChessBoard();
        this.isTimed = isTimed;
        this.cb.reset();
        this.whiteKing = cb.getBox(WHITE_KING_X, WHITE_KING_Y).getPiece().get();
        this.blackKing = cb.getBox(BLACK_KING_X, BLACK_KING_Y).getPiece().get();
        this.whiteGraveyard = new LinkedList<>();
        this.blackGraveyard = new LinkedList<>();
        this.whitePlayer = new PlayerImpl(Colour.White, cb);
        this.blackPlayer = new PlayerImpl(Colour.Black, cb);
        this.gameTurn = Colour.White;
    }
    
    @Override
    public Board getBoard() {
        return this.cb;
    }

    @Override
    public Colour getGameTurn() {
        return this.gameTurn;
    }

    public void setGameTurn(final Colour turn) {
        if(this.gameTurn != turn) {
            this.gameTurn = turn;
        }
    }
    
    public void promotion(final Colour player, final Piece toUpgrade, final Piece upgraded) {
        this.getPlayer(player).promotion(toUpgrade, upgraded);
    }
    
  
    public void move(final Colour player, final Piece pieceToMove, final Box newPosition) {
        //controllo se è il turno del giocatore passato
        if(player == this.gameTurn) {
            final Box currentPosition = pieceToMove.getBox();
            //controllo se il giocatore possiede il pezzo passato
            if (this.getPlayer(player).getPlayerPieces().contains(pieceToMove)) {
                //controllo se il pezzo può spostarsi nella nuova posizione indicata
                if(pieceToMove.possibleMoves(cb).contains(newPosition)) {
                    //se è presente un pezzo avversario lo mangia e si sposta
                    if((!newPosition.isEmpty()) && (newPosition.getPiece().get().getColour() != pieceToMove.getColour())) {
                        this.eat(pieceToMove,newPosition.getPiece().get());
                    } else {
                        //se no si sposta
                        pieceToMove.setBox(newPosition);
                        cb.getBox(newPosition.getX(), newPosition.getY()).setPiece(Optional.of(pieceToMove));
                    }
                    
                    if(this.isCheckMate(player)) {
                        // PLAYER HA VINTO LA PARTITA
                        this.winner = player.toString();
                    };
                    //aggiorno il box precedente del pezzo spostato
                    currentPosition.setPiece(Optional.empty());
                }
            }
        }
    }
    
    public void eat(final Piece hungry,Piece pieceEaten) { 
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
        
    }

    public Player getPlayer(final Colour colourOfPlayer) {
        if(colourOfPlayer == Colour.Black) {
            return this.blackPlayer;
        } else {
            return this.whitePlayer;
        }
    }
    
    
    public boolean isCheckMate(final Colour playerWhoEatKing) {
        final List<Box> allMovesPossible = new LinkedList<>();      
        
        this.getPlayer(playerWhoEatKing).getPlayerPieces().stream().forEach(a -> allMovesPossible.addAll(a.possibleMoves(cb)));
        System.out.println(allMovesPossible.size());
        
        if(playerWhoEatKing == Colour.Black) {
            //per ogni mossa possibile del re bianco, controllo se è contenuta tra le mosse possibili dei pezzi neri
            for(int i = 0; i < this.whiteKing.possibleMoves(cb).size(); i++) {
                //basta una mossa del re non contenuta per indicare che non è scacco matto
                //poiche il re può muoversi in quella posizione senza essere mangiato
                for(int j = 0; j < allMovesPossible.size(); j++) {
                    if(!allMovesPossible.get(j).equals(this.whiteKing.possibleMoves(cb).get(i))) {
                        return false;
                    }
                }
            }
            return true;
            
        } else {      
          //per ogni mossa possibile del re nero, controllo se è contenuta tra le mosse possibili dei pezzi bianchi
            for(int i = 0; i < this.blackKing.possibleMoves(cb).size(); i++) {
                //basta una mossa del re non contenuta per indicare che non è scacco matto
                //poiche il re può muoversi in quella posizione senza essere mangiato
                for(int j = 0; j < allMovesPossible.size(); j++) {
                    if(!allMovesPossible.get(j).equals(this.blackKing.possibleMoves(cb).get(i))) {
                        return false;
                    }
                }
            }
            return true;
            
        }
    }
    
    
    public String getWinner() {
        return this.winner;
    }
}

