package boardgames.model.board;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import boardgames.model.piece.Bishop;
import boardgames.model.piece.King;
import boardgames.model.piece.Knight;
import boardgames.model.piece.Pawn;
import boardgames.model.piece.Piece;
import boardgames.model.piece.Queen;
import boardgames.model.piece.Rook;
import boardgames.utility.Colour;

public class ChessBoard implements BoardType {
 
    private final static int PLAYER_PAWNS = 8;
    
    private final static int PLAYER_WHITE_PAWNS_ROW = 1;
    private final static int PLAYER_BLACK_PAWNS_ROW = 6;
    
    private final static int WHITE_KING_X = 4;
    private final static int WHITE_KING_Y = 0;
    
    private final static int BLACK_KING_X = 4;
    private final static int BLACK_KING_Y = 7;
    
    private final static int WHITE_QUEEN_X = 3;
    private final static int WHITE_QUEEN_Y = 0;
    
    private final static int BLACK_QUEEN_X = 3;
    private final static int BLACK_QUEEN_Y = 7;
    
    private final static int WHITE_1ROOK_X = 0;
    private final static int WHITE_1ROOK_Y = 0;
    
    private final static int WHITE_2ROOK_X = 7;
    private final static int WHITE_2ROOK_Y = 0;
    
    private final static int BLACK_1ROOK_X = 0;
    private final static int BLACK_1ROOK_Y = 7;
    
    private final static int BLACK_2ROOK_X = 7;
    private final static int BLACK_2ROOK_Y = 7;
    
    private final static int WHITE_1BISHOP_X = 2;
    private final static int WHITE_1BISHOP_Y = 0;
    
    private final static int WHITE_2BISHOP_X = 5;
    private final static int WHITE_2BISHOP_Y = 0;
    
    private final static int BLACK_1BISHOP_X = 2;
    private final static int BLACK_1BISHOP_Y = 7;
    
    private final static int BLACK_2BISHOP_X = 5;
    private final static int BLACK_2BISHOP_Y = 7;
    
    private final static int WHITE_1KNIGHT_X = 1;
    private final static int WHITE_1KNIGHT_Y = 0;
    
    private final static int WHITE_2KNIGHT_X = 6;
    private final static int WHITE_2KNIGHT_Y = 0;
    
    private final static int BLACK_1KNIGHT_X = 1;
    private final static int BLACK_1KNIGHT_Y = 7;
    
    private final static int BLACK_2KNIGHT_X = 6;
    private final static int BLACK_2KNIGHT_Y = 7;

    private final List<Piece> whitePieces;
    private final List<Piece> blackPieces;
    
    public ChessBoard() {
        this.whitePieces = new LinkedList<>();
        this.blackPieces = new LinkedList<>();
    }
    
    public void reset(final List<List<Box>> allPiecesOnBoard) {
       for (int i = 0; i < PLAYER_PAWNS; i++) {
           /*   Initialization of white player's pawns
            */
           final Pawn pW = new Pawn(allPiecesOnBoard.get(i).get(PLAYER_WHITE_PAWNS_ROW), Colour.White);
           this.addWhitePiece(pW);
           allPiecesOnBoard.get(i).get(PLAYER_WHITE_PAWNS_ROW).setPiece(Optional.of(pW));
           
           /*   Initialization of black player's pawns
            */
           final Pawn pB = new Pawn(allPiecesOnBoard.get(i).get(PLAYER_BLACK_PAWNS_ROW), Colour.Black);
           this.addBlackPiece(pB);
           allPiecesOnBoard.get(i).get(PLAYER_BLACK_PAWNS_ROW).setPiece(Optional.of(pB));
       }
       
       final King kW = new King(allPiecesOnBoard.get(WHITE_KING_X).get(WHITE_KING_Y), Colour.White);
       this.addWhitePiece(kW);
       allPiecesOnBoard.get(WHITE_KING_X).get(WHITE_KING_Y).setPiece(Optional.of(kW));
       
       final King kB = new King(allPiecesOnBoard.get(BLACK_KING_X).get(BLACK_KING_Y), Colour.Black);
       this.addBlackPiece(kB);
       allPiecesOnBoard.get(BLACK_KING_X).get(BLACK_KING_Y).setPiece(Optional.of(kB));
       
       final Queen qW = new Queen(allPiecesOnBoard.get(WHITE_QUEEN_X).get(WHITE_QUEEN_Y), Colour.White);
       this.addWhitePiece(qW);
       allPiecesOnBoard.get(WHITE_QUEEN_X).get(WHITE_QUEEN_Y).setPiece(Optional.of(qW));
       
       final Queen qB = new Queen(allPiecesOnBoard.get(BLACK_QUEEN_X).get(BLACK_QUEEN_Y), Colour.Black);
       this.addBlackPiece(qB);
       allPiecesOnBoard.get(BLACK_QUEEN_X).get(BLACK_QUEEN_Y).setPiece(Optional.of(qB));
       
       final Rook r1W = new Rook(allPiecesOnBoard.get(WHITE_1ROOK_X).get(WHITE_1ROOK_Y), Colour.White);
       this.addWhitePiece(r1W);
       allPiecesOnBoard.get(WHITE_1ROOK_X).get(WHITE_1ROOK_Y).setPiece(Optional.of(r1W));

       final Rook r2W = new Rook(allPiecesOnBoard.get(WHITE_2ROOK_X).get(WHITE_2ROOK_Y), Colour.White);
       this.addWhitePiece(r2W);
       allPiecesOnBoard.get(WHITE_2ROOK_X).get(WHITE_2ROOK_Y).setPiece(Optional.of(r2W));
       
       final Rook r1B = new Rook(allPiecesOnBoard.get(BLACK_1ROOK_X).get(BLACK_1ROOK_Y), Colour.Black);
       this.addBlackPiece(r1B);
       allPiecesOnBoard.get(BLACK_1ROOK_X).get(BLACK_1ROOK_Y).setPiece(Optional.of(r1B));
       
       final Rook r2B = new Rook(allPiecesOnBoard.get(BLACK_2ROOK_X).get(BLACK_2ROOK_Y), Colour.Black);
       this.addBlackPiece(r2B);
       allPiecesOnBoard.get(BLACK_2ROOK_X).get(BLACK_2ROOK_Y).setPiece(Optional.of(r2B));
       
       final Bishop b1W = new Bishop(allPiecesOnBoard.get(WHITE_1BISHOP_X).get(WHITE_1BISHOP_Y), Colour.White);
       this.addWhitePiece(b1W);
       allPiecesOnBoard.get(WHITE_1BISHOP_X).get(WHITE_1BISHOP_Y).setPiece(Optional.of(b1W));

       final Bishop b2W = new Bishop(allPiecesOnBoard.get(WHITE_2BISHOP_X).get(WHITE_2BISHOP_Y), Colour.White);
       this.addWhitePiece(b2W);
       allPiecesOnBoard.get(WHITE_2BISHOP_X).get(WHITE_2BISHOP_Y).setPiece(Optional.of(b2W));
       
       final Bishop b1B = new Bishop(allPiecesOnBoard.get(BLACK_1BISHOP_X).get(BLACK_1BISHOP_Y), Colour.Black);
       this.addBlackPiece(b1B);
       allPiecesOnBoard.get(BLACK_1BISHOP_X).get(BLACK_1BISHOP_Y).setPiece(Optional.of(b1B));
       
       final Bishop b2B = new Bishop(allPiecesOnBoard.get(BLACK_2BISHOP_X).get(BLACK_2BISHOP_Y), Colour.Black);
       this.addBlackPiece(b2B);
       allPiecesOnBoard.get(BLACK_2BISHOP_X).get(BLACK_2BISHOP_Y).setPiece(Optional.of(b2B));
       
       final Knight k1W = new Knight(allPiecesOnBoard.get(WHITE_1KNIGHT_X).get(WHITE_1KNIGHT_Y), Colour.White);
       this.addWhitePiece(k1W);
       allPiecesOnBoard.get(WHITE_1KNIGHT_X).get(WHITE_1KNIGHT_Y).setPiece(Optional.of(k1W));

       final Knight k2W = new Knight(allPiecesOnBoard.get(WHITE_2KNIGHT_X).get(WHITE_2KNIGHT_Y), Colour.White);
       this.addWhitePiece(k2W);
       allPiecesOnBoard.get(WHITE_2KNIGHT_X).get(WHITE_2KNIGHT_Y).setPiece(Optional.of(k2W));
       
       final Knight k1B = new Knight(allPiecesOnBoard.get(BLACK_1KNIGHT_X).get(BLACK_1KNIGHT_Y), Colour.Black);
       this.addBlackPiece(k1B);
       allPiecesOnBoard.get(BLACK_1KNIGHT_X).get(BLACK_1KNIGHT_Y).setPiece(Optional.of(k1B));
       
       final Knight k2B = new Knight(allPiecesOnBoard.get(BLACK_2KNIGHT_X).get(BLACK_2KNIGHT_Y), Colour.Black);
       this.addBlackPiece(k2B);
       allPiecesOnBoard.get(BLACK_2KNIGHT_X).get(BLACK_2KNIGHT_Y).setPiece(Optional.of(k2B));    
    }

    private void addWhitePiece(final Piece pw) {
        this.whitePieces.add(pw);
    }

    private void addBlackPiece(final Piece pb) {
        this.blackPieces.add(pb);
    }

    public List<Piece> getWhiteStartPieces() {
        return this.whitePieces;
    }

    public List<Piece> getBlackStartPieces() {
        return this.blackPieces;
    }
}
