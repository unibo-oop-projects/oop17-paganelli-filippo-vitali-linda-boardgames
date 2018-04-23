package boardgames.controller;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import boardgames.utility.BoardGame;

public class Icon {

    final URL blackBishopChess = Icon.class.getResource("/images/BlackBishop(Chess).png");
    final URL blackKingCheckers = Icon.class.getResource("/images/BlackKing(Checkers).png");
    final URL blackKingChess = Icon.class.getResource("/images/BlackKing(Chess).png");
    final URL blackKnightChess = Icon.class.getResource("/images/BlackKnight(Chess).png");
    final URL blackMenCheckers = Icon.class.getResource("/images/BlackMen(Checkers).png");
    final URL blackPawnChess = Icon.class.getResource("/images/BlackPawn(Chess).png");
    final URL blackQueenChess = Icon.class.getResource("/images/BlackQueen(Chess).png");
    final URL blackRookChess = Icon.class.getResource("/images/BlackRook(Chess).png");
    final URL whiteBishopChess = Icon.class.getResource("/images/WhiteBishop(Chess).png");
    final URL whiteKingCheckers = Icon.class.getResource("/images/WhiteKing(Checkers).png");
    final URL whiteKingChess = Icon.class.getResource("/images/WhiteKing(Chess).png");
    final URL whiteKnightChess = Icon.class.getResource("/images/WhiteKnight(Chess).png");
    final URL whiteMenCheckers = Icon.class.getResource("/images/WhiteMen(Checkers).png");
    final URL whitePawnChess = Icon.class.getResource("/images/WhitePawn(Chess).png");
    final URL whiteQueenChess = Icon.class.getResource("/images/WhiteQueen(Chess).png");
    final URL whiteRookChess = Icon.class.getResource("/images/WhiteRook(Chess).png");

    public List<URL> getPiecesIcon(BoardGame game){
        final List<URL> list = new ArrayList<>();
        
        if(game.equals(BoardGame.CHECKERS)) {
            list.add(whiteMenCheckers);
            list.add(blackMenCheckers);
            return list;
        }else {
            list.add(blackBishopChess);
            list.add(blackKingChess);
            list.add(blackKnightChess);
            list.add(blackPawnChess);
            list.add(blackQueenChess);
            list.add(blackRookChess);
            list.add(whiteBishopChess);
            list.add(whiteKingChess);
            list.add(whiteKnightChess);
            list.add(whitePawnChess);
            list.add(whiteQueenChess);
            list.add(whiteRookChess);
            
            return list;
        }
    }

}
