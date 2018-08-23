package boardgames.model.piece;

import java.util.LinkedList;
import java.util.List;
import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.utility.Colour;
import boardgames.utility.PieceUtilsImpl;

/**
 *
 */
public class CheckersPawn implements PieceType {

    private final PieceUtilsImpl cp = new PieceUtilsImpl();
    private static final  String NAME = "Pawn";
    private final List<Box> moves;
    private final List<PieceImpl> pieceEated;

    /**
     * @param position
     */
    public CheckersPawn(final Box position) {
        this.pieceEated = new LinkedList<>();
        this.moves = new LinkedList<>();
    }

    @Override
    public List<Box> possibleMoves(final BoardImpl b, final Box current, final Colour colour) {
        final int x = current.getX();
        final int y = current.getY();

        this.moves.clear();
        this.pieceEated.clear();
        this.calcEatMoves(b, current, colour);
        if (this.pieceEated.isEmpty()) {
            if (colour == Colour.White) {
                //nord-est
                if (this.cp.checkRange(x + 1, y + 1) && b.getBox(x + 1, y + 1).get().isEmpty()) {
                    this.moves.add(b.getBox(x + 1, y + 1).get());
                }
                //nord-ovest
                if (this.cp.checkRange(x - 1, y + 1) && b.getBox(x - 1, y + 1).get().isEmpty()) {
                    this.moves.add(b.getBox(x - 1, y + 1).get());
                }
            } else {
                //sud-est
                if (this.cp.checkRange(x + 1, y - 1) && b.getBox(x + 1, y - 1).get().isEmpty()) {
                    this.moves.add(b.getBox(x + 1, y - 1).get());
                }
                //sud-ovest
                if (this.cp.checkRange(x - 1, y - 1) && b.getBox(x - 1, y - 1).get().isEmpty()) {
                    this.moves.add(b.getBox(x - 1, y - 1).get());
                }
            }
        }

        this.cp.checkBoxMoves(colour, this.moves, b);
        System.out.println("possible moves: ");
        this.moves.forEach(a -> System.out.println(a.toString()));
        System.out.println("possible piece eating: ");
        this.pieceEated.forEach(a -> System.out.println(a.toString()));
        return this.moves;
    }

    private boolean calcEatMoves(final BoardImpl b, final Box current, final Colour colour) {
        final int x = current.getX();
        final int y = current.getY();

        if (colour == Colour.White) {
            //nord-est
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x + 1, y + 1)) {
                if ((!b.getBox(x + 1, y + 1).get().isEmpty())
                        && (b.getBox(x + 1, y + 1).get().getPiece().get().getColour() != colour)) {
                        if (this.cp.checkRange(x + 2, y + 2) && (b.getBox(x + 2, y + 2).get().isEmpty())) {
                            this.pieceEated.add(b.getBox(x + 1, y + 1).get().getPiece().get());
                            //ricalcolo con nuova posizione, se ritorna false vuol dire che è l'ultimo pezzo della lista che posso mangiare
                            if (!this.calcEatMoves(b, b.getBox(x + 2, y + 2).get(), colour)) {
                                this.moves.add(b.getBox(x + 2, y + 2).get());
                            }
                            return true;
                        }
                }
            }
            //nord-ovest
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x - 1, y + 1)) {
                if ((!b.getBox(x - 1, y + 1).get().isEmpty())
                        && (b.getBox(x - 1, y + 1).get().getPiece().get().getColour() != colour)) {
                        if (this.cp.checkRange(x - 2, y + 2) && (b.getBox(x - 2, y + 2).get().isEmpty())) {
                            this.pieceEated.add(b.getBox(x - 1, y + 1).get().getPiece().get());
                            //ricalcolo con nuova posizione, se ritorna false vuol dire che è l'ultimo pezzo della lista che posso mangiare
                            if (!this.calcEatMoves(b, b.getBox(x - 2, y + 2).get(), colour)) {
                                this.moves.add(b.getBox(x - 2, y + 2).get());
                            }
                            return true;
                        }
                }
            }
            return false;
        } else {
            //sud-est
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x + 1, y - 1)) {
                if ((!b.getBox(x + 1, y - 1).get().isEmpty()) 
                        && (b.getBox(x + 1, y - 1).get().getPiece().get().getColour() != colour)) {
                    if (this.cp.checkRange(x + 2, y - 2) && (b.getBox(x + 2, y - 2).get().isEmpty())) {
                        this.pieceEated.add(b.getBox(x + 1, y - 1).get().getPiece().get());
                        //ricalcolo con nuova posizione, se ritorna false vuol dire che è l'ultimo pezzo della lista che posso mangiare
                        if (!this.calcEatMoves(b, b.getBox(x + 2, y - 2).get(), colour)) {
                            this.moves.add(b.getBox(x + 2, y - 2).get());
                        }
                        return true;
                    }
                }
            }
            //sud-ovest
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x - 1, y - 1)) {
                if ((!b.getBox(x - 1, y - 1).get().isEmpty())
                        && (b.getBox(x - 1, y - 1).get().getPiece().get().getColour() != colour)) {
                        if (this.cp.checkRange(x - 2, y - 2) && (b.getBox(x - 2, y - 2).get().isEmpty())) {
                            this.pieceEated.add(b.getBox(x - 1, y - 1).get().getPiece().get());
                            //ricalcolo con nuova posizione, se ritorna false vuol dire che è l'ultimo pezzo della lista che posso mangiare
                            if (!this.calcEatMoves(b, b.getBox(x - 2, y - 2).get(), colour)) {
                                this.moves.add(b.getBox(x - 2, y - 2).get());
                            }
                            return true;
                        }
                }
            }
            return false;
        }
    }

    /**
     * @return
     */
    public final List<PieceImpl> getPossibleEated(final Box newPosition, final Box current) {
        //se la nuova X è minore significa che si è spostato a sinistra
        if (newPosition.getX() < current.getX()) {
            
        } else if (newPosition.getX() > current.getX()) {
            
        }
        return this.pieceEated;
    }

    @Override
    public final String getName() {
        return CheckersPawn.NAME;
    }
}
