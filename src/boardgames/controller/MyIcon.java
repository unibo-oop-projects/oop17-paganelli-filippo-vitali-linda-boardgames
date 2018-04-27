package boardgames.controller;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import boardgames.utility.BoardGame;

public class MyIcon {

    private final URL blackBishopChess = MyIcon.class.getResource("/images/BlackBishop(Chess).png");
    private final URL blackKingChess = MyIcon.class.getResource("/images/BlackKing(Chess).png");
    private final URL blackKnightChess = MyIcon.class.getResource("/images/BlackKnight(Chess).png");
    private final URL blackPawnChess = MyIcon.class.getResource("/images/BlackPawn(Chess).png");
    private final URL blackQueenChess = MyIcon.class.getResource("/images/BlackQueen(Chess).png");
    private final URL blackRookChess = MyIcon.class.getResource("/images/BlackRook(Chess).png");
    private final URL whiteBishopChess = MyIcon.class.getResource("/images/WhiteBishop(Chess).png");
    private final URL whiteKingChess = MyIcon.class.getResource("/images/WhiteKing(Chess).png");
    private final URL whiteKnightChess = MyIcon.class.getResource("/images/WhiteKnight(Chess).png");
    private final URL whitePawnChess = MyIcon.class.getResource("/images/WhitePawn(Chess).png");
    private final URL whiteQueenChess = MyIcon.class.getResource("/images/WhiteQueen(Chess).png");
    private final URL whiteRookChess = MyIcon.class.getResource("/images/WhiteRook(Chess).png");

    private final URL blackKingCheckers = MyIcon.class.getResource("/images/BlackKing(Checkers).png");
    private final URL blackMenCheckers = MyIcon.class.getResource("/images/BlackMen(Checkers).png");
    private final URL whiteKingCheckers = MyIcon.class.getResource("/images/WhiteKing(Checkers).png");
    private final URL whiteMenCheckers = MyIcon.class.getResource("/images/WhiteMen(Checkers).png");

    public List<URL> piecesListIcon(BoardGame game) {
        final List<URL> list = new ArrayList<>();

        if (game.equals(BoardGame.CHECKERS)) {
            list.add(whiteMenCheckers);
            list.add(blackMenCheckers);
            return list;
        } else {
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
