package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.utility.Colour;

public class Queen extends Piece {
    
    public Queen(final Box piecePosition, final Colour pieceColour) {
        super(piecePosition, pieceColour);
        this.setName("Queen");
    }
  
    @Override
    public List<Box> possibleMoves(final Board b) {
        final int x = this.getBox().getX();
        final int y = this.getBox().getY();
        final List<Box> moves = new LinkedList<>();
      
        /*movimento nord*/
        for (int i = y + 1; i <= BOARD_SIZE; i++) {
            if (this.checkRange(x, i)) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(x, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(x, i).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x, i));
                        //non posso scavalcare i pezzi quindi esco dal ciclo for
                        i = BOARD_SIZE;
                    } else {
                        i = BOARD_SIZE;
                    }            
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x, i));
                }
            }
        }
        /*movimento sud*/
        for (int i = y - 1; i >= 0; i--) {
            if (this.checkRange(x, i)) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(x, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(x, i).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x, i));
                        //non posso scavalcare i pezzi quindi esco dal ciclo for
                        i = 0;
                    } else {
                        i = 0;
                    }
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x, i));
                }
            }
        }       
        /*movimento est*/
        for (int i = x + 1; i <= BOARD_SIZE; i++) {
            if (this.checkRange(i, y)) {
            /*controllo se pezzo sopra è occupato*/
            if (!b.getBox(i, y).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(i, y).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(i, y));
                        //non posso scavalcare i pezzi quindi esco dal ciclo for
                        i = BOARD_SIZE;
                    } else {
                        i = BOARD_SIZE;
                    }
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(i, y));
                }
            }
        }
        /*movimento ovest*/
        for (int i = x - 1; i >= 0; i--) {
            if (this.checkRange(i, y)) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(i, y).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(i, y).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(i, y));
                        //non posso scavalcare i pezzi quindi esco dal ciclo for
                        i = 0;
                    } else {
                        i = 0;
                    }
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(i, y));
                }
            }
        } 
        /*movimento nord-ovest*/
        for (int i = y + 1, x1 = x - 1; i <= BOARD_SIZE; i++, x1--) {
            if(this.checkRange(x1, i)) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(x1, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso fare solo la mossa su di lui
                     * cioè lo mangio*/
                    if (b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x1, i));
                        i = BOARD_SIZE;
                    } else {
                        i = BOARD_SIZE;
                    }          
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x1, i));
                }
            }
        }
        /*movimento sud-ovest*/
        for (int i = y - 1, x1 = x - 1; (i >= 0) && (x1 >= 0); i--, x1--) {
            if(this.checkRange(x1, i)) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(x1, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x1, i));
                        //non posso scavalcare i pezzi quindi esco dal ciclo for
                        i = 0;
                    } else {
                        i = 0;
                    }
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x1, i));
                  }
            }
        }        
        /*movimento nord-est*/
        for (int i = y + 1, x1 = x + 1; (i <= BOARD_SIZE) && (x1 <= BOARD_SIZE); i++, x1++) {
            if(this.checkRange(x1, i)) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(x1, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x1, i));
                        //non posso scavalcare i pezzi quindi esco dal ciclo for
                        i = BOARD_SIZE;
                    } else {
                        i = BOARD_SIZE;
                    }
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x1, i));
                }
            }
        }
        /*movimento sud-est*/
        for (int i = y - 1, x1 = x + 1; (i >= 0) && (x1 <= BOARD_SIZE); i--, x1++) {
                if(this.checkRange(x1, i)) {
                /*controllo se pezzo sopra è occupato*/
                if (!b.getBox(x1, i).isEmpty()) {
                    /*se il box è occupato da un pezzo avversario posso mangiarlo*/
                    if (b.getBox(x1, i).getPiece().get().getColour() != this.getColour()) {
                        moves.add(b.getBox(x1, i));
                        //non posso scavalcare i pezzi quindi esco dal ciclo for
                        i = 0;
                    } else {
                        i = 0;
                    }
                } else {
                    /*il box è libero e quindi posso andarci sopra*/
                    moves.add(b.getBox(x1, i));
                }
            }
        }        
        checkRangeMoves(moves);
        checkBoxMoves(this, moves, b);
        return moves;
    }
}
