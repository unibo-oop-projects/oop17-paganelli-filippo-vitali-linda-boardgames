package boardgames.utility;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import boardgames.model.board.BoardImpl;
import boardgames.model.board.Box;
import boardgames.model.piece.PieceImpl;

/**
 *
 */
public class CheckersUtilsImpl implements CheckersUtils {

    private final PieceUtilsImpl cp;
    private final Map<Box, List<PieceImpl>> possiblePath;

    /**
     * 
     */
    public CheckersUtilsImpl() {
        this.cp = new PieceUtilsImpl();
        this.possiblePath = new HashMap<Box, List<PieceImpl>>();
    }

    public final void whiteMoves(final BoardImpl b, final Box current, final Colour colour, final List<Box> moves) {
        final int x = current.getX();
        final int y = current.getY();

        //nord-est
        if (this.cp.checkRange(x + 1, y + 1) && b.getBox(x + 1, y + 1).get().isEmpty()) {
            moves.add(b.getBox(x + 1, y + 1).get());
        }
        //nord-ovest
        if (this.cp.checkRange(x - 1, y + 1) && b.getBox(x - 1, y + 1).get().isEmpty()) {
            moves.add(b.getBox(x - 1, y + 1).get());
        }
    }

    public final void blackMoves(final BoardImpl b, final Box current, final Colour colour, final List<Box> moves) {
        final int x = current.getX();
        final int y = current.getY();

        //sud-est
        if (this.cp.checkRange(x + 1, y - 1) && b.getBox(x + 1, y - 1).get().isEmpty()) {
            moves.add(b.getBox(x + 1, y - 1).get());
        }
        //sud-ovest
        if (this.cp.checkRange(x - 1, y - 1) && b.getBox(x - 1, y - 1).get().isEmpty()) {
            moves.add(b.getBox(x - 1, y - 1).get());
        }
    }

    public final void calcEatMoves(final BoardImpl b, final Box current, final Colour colour) {
        final int x = current.getX();
        final int y = current.getY();

        if (colour == Colour.White) {
            //nord-est
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x + 1, y + 1)) {
                if ((!b.getBox(x + 1, y + 1).get().isEmpty())
                        && (b.getBox(x + 1, y + 1).get().getPiece().get().getColour() != colour)) {
                        if (this.cp.checkRange(x + 2, y + 2) && (b.getBox(x + 2, y + 2).get().isEmpty())) {
                            final List<PieceImpl> eating = new LinkedList<>();
                            if (this.possiblePath.containsKey(current)) {
                                // se la chiave è contenuta ed è possibile mangiare ancora significa che esiste un cammino più lungo
                                // quindi aggiungo anche i pezzi mangiati nel cammino precedente
                                eating.addAll(this.possiblePath.get(current));
                            }
                            eating.add(b.getBox(x + 1, y + 1).get().getPiece().get());
                            this.possiblePath.put(b.getBox(x + 2, y + 2).get(), eating);
                            this.calcEatMoves(b, b.getBox(x + 2, y + 2).get(), colour);
                        }
                }
            }
            //nord-ovest
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x - 1, y + 1)) {
                if ((!b.getBox(x - 1, y + 1).get().isEmpty())
                        && (b.getBox(x - 1, y + 1).get().getPiece().get().getColour() != colour)) {
                        if (this.cp.checkRange(x - 2, y + 2) && (b.getBox(x - 2, y + 2).get().isEmpty())) {
                            final List<PieceImpl> eating = new LinkedList<>();
                            if (this.possiblePath.containsKey(current)) {
                                // se la chiave è contenuta ed è possibile mangiare ancora significa che esiste un cammino più lungo
                                // quindi aggiungo anche i pezzi mangiati nel cammino precedente
                                eating.addAll(this.possiblePath.get(current));
                            }
                            eating.add(b.getBox(x - 1, y + 1).get().getPiece().get());
                            this.possiblePath.put(b.getBox(x - 2, y + 2).get(), eating);
                            this.calcEatMoves(b, b.getBox(x - 2, y + 2).get(), colour);
                        }
                }
            }
        } else {
            //sud-est
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x + 1, y - 1)) {
                if ((!b.getBox(x + 1, y - 1).get().isEmpty()) 
                        && (b.getBox(x + 1, y - 1).get().getPiece().get().getColour() != colour)) {
                    if (this.cp.checkRange(x + 2, y - 2) && (b.getBox(x + 2, y - 2).get().isEmpty())) {
                        final List<PieceImpl> eating = new LinkedList<>();
                        if (this.possiblePath.containsKey(current)) {
                            // se la chiave è contenuta ed è possibile mangiare ancora significa che esiste un cammino più lungo
                            // quindi aggiungo anche i pezzi mangiati nel cammino precedente
                            eating.addAll(this.possiblePath.get(current));
                        }
                        eating.add(b.getBox(x + 1, y - 1).get().getPiece().get());
                        this.possiblePath.put(b.getBox(x + 2, y - 2).get(), eating);
                        this.calcEatMoves(b, b.getBox(x + 2, y - 2).get(), colour);
                    }
                }
            }
            //sud-ovest
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x - 1, y - 1)) {
                if ((!b.getBox(x - 1, y - 1).get().isEmpty())
                        && (b.getBox(x - 1, y - 1).get().getPiece().get().getColour() != colour)) {
                        if (this.cp.checkRange(x - 2, y - 2) && (b.getBox(x - 2, y - 2).get().isEmpty())) {
                            final List<PieceImpl> eating = new LinkedList<>();
                            if (this.possiblePath.containsKey(current)) {
                                // se la chiave è contenuta ed è possibile mangiare ancora significa che esiste un cammino più lungo
                                // quindi aggiungo anche i pezzi mangiati nel cammino precedente
                                eating.addAll(this.possiblePath.get(current));
                            }
                            eating.add(b.getBox(x - 1, y - 1).get().getPiece().get());
                            this.possiblePath.put(b.getBox(x - 2, y - 2).get(), eating);
                            this.calcEatMoves(b, b.getBox(x - 2, y - 2).get(), colour);
                        }
                }
            }
        }
    }

    public final void calcDamaEatMoves(final BoardImpl b, final Box current, final Colour colour) {
        final int x = current.getX();
        final int y = current.getY();

            //nord-est
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x + 1, y + 1)) {
                if ((!b.getBox(x + 1, y + 1).get().isEmpty())
                        && (b.getBox(x + 1, y + 1).get().getPiece().get().getColour() != colour)) {
                        if (this.cp.checkRange(x + 2, y + 2) && (b.getBox(x + 2, y + 2).get().isEmpty())) {
                            final List<PieceImpl> eating = new LinkedList<>();
                            if (this.possiblePath.containsKey(current)) {
                                // se la chiave è contenuta ed è possibile mangiare ancora significa che esiste un cammino più lungo
                                // quindi aggiungo anche i pezzi mangiati nel cammino precedente
                                eating.addAll(this.possiblePath.get(current));
                            }
                            eating.add(b.getBox(x + 1, y + 1).get().getPiece().get());
                            this.possiblePath.put(b.getBox(x + 2, y + 2).get(), eating);
                            this.calcEatMoves(b, b.getBox(x + 2, y + 2).get(), colour);
                        }
                }
            }
            //nord-ovest
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x - 1, y + 1)) {
                if ((!b.getBox(x - 1, y + 1).get().isEmpty())
                        && (b.getBox(x - 1, y + 1).get().getPiece().get().getColour() != colour)) {
                        if (this.cp.checkRange(x - 2, y + 2) && (b.getBox(x - 2, y + 2).get().isEmpty())) {
                            final List<PieceImpl> eating = new LinkedList<>();
                            if (this.possiblePath.containsKey(current)) {
                                // se la chiave è contenuta ed è possibile mangiare ancora significa che esiste un cammino più lungo
                                // quindi aggiungo anche i pezzi mangiati nel cammino precedente
                                eating.addAll(this.possiblePath.get(current));
                            }
                            eating.add(b.getBox(x - 1, y + 1).get().getPiece().get());
                            this.possiblePath.put(b.getBox(x - 2, y + 2).get(), eating);
                            this.calcEatMoves(b, b.getBox(x - 2, y + 2).get(), colour);
                        }
                }
            }
            //sud-est
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x + 1, y - 1)) {
                if ((!b.getBox(x + 1, y - 1).get().isEmpty()) 
                        && (b.getBox(x + 1, y - 1).get().getPiece().get().getColour() != colour)) {
                    if (this.cp.checkRange(x + 2, y - 2) && (b.getBox(x + 2, y - 2).get().isEmpty())) {
                        final List<PieceImpl> eating = new LinkedList<>();
                        if (this.possiblePath.containsKey(current)) {
                            // se la chiave è contenuta ed è possibile mangiare ancora significa che esiste un cammino più lungo
                            // quindi aggiungo anche i pezzi mangiati nel cammino precedente
                            eating.addAll(this.possiblePath.get(current));
                        }
                        eating.add(b.getBox(x + 1, y - 1).get().getPiece().get());
                        this.possiblePath.put(b.getBox(x + 2, y - 2).get(), eating);
                        this.calcEatMoves(b, b.getBox(x + 2, y - 2).get(), colour);
                    }
                }
            }
            //sud-ovest
            //se è presente un pezzo avversario e il box dopo è vuoto, aggiungo pezzo mangiato
            if (this.cp.checkRange(x - 1, y - 1)) {
                if ((!b.getBox(x - 1, y - 1).get().isEmpty())
                        && (b.getBox(x - 1, y - 1).get().getPiece().get().getColour() != colour)) {
                        if (this.cp.checkRange(x - 2, y - 2) && (b.getBox(x - 2, y - 2).get().isEmpty())) {
                            final List<PieceImpl> eating = new LinkedList<>();
                            if (this.possiblePath.containsKey(current)) {
                                // se la chiave è contenuta ed è possibile mangiare ancora significa che esiste un cammino più lungo
                                // quindi aggiungo anche i pezzi mangiati nel cammino precedente
                                eating.addAll(this.possiblePath.get(current));
                            }
                            eating.add(b.getBox(x - 1, y - 1).get().getPiece().get());
                            this.possiblePath.put(b.getBox(x - 2, y - 2).get(), eating);
                            this.calcEatMoves(b, b.getBox(x - 2, y - 2).get(), colour);
                        }
                }
            }
    }

    public final Map<Box, List<PieceImpl>> getPaths() {
        return this.possiblePath;
    }

    public final List<PieceImpl> getPossibleEated(final Box newPosition) {
        if (this.possiblePath.containsKey(newPosition)) {
            return this.possiblePath.get(newPosition);
        } else {
            return Collections.emptyList();
        }
    }
}
