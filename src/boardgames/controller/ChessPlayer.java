package boardgames.controller;

import java.util.List;

import boardgames.model.Box;
import boardgames.model.Piece;

public class ChessPlayer implements Player {

    private static int pawns = 8;
    private static int knights = 2;
    private static int bishops = 2;
    private static int rooks = 2;
    private static int queen = 1;
    private static int king = 1;
    private List<Piece> playerPieces;

    public ChessPlayer() {

    }

    @Override
    public List<Piece> getAllPieces() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void removePiece(Piece p) {
        // TODO Auto-generated method stub

    }

    @Override
    public void setPiece(Piece current) {
        // TODO Auto-generated method stub

    }

    @Override
    public Box move(Piece current) {
        // TODO Auto-generated method stub
        return null;
    }

}
