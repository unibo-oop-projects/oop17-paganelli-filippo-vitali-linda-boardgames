package boardgames.controller;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import boardgames.utility.BoardGame;

public class MyIcon {
    private static final URL BLACKBISHOPCHESS = MyIcon.class.getResource("/images/BlackBishop(Chess).png");
    private static final URL BLACKKINGCHESS = MyIcon.class.getResource("/images/BlackKing(Chess).png");
    private static final URL BLACKKNIGHTCHESS = MyIcon.class.getResource("/images/BlackKnight(Chess).png");
    private static final URL BLACKPAWNCHESS = MyIcon.class.getResource("/images/BlackPawn(Chess).png");
    private static final URL BACKQUEENCHESS = MyIcon.class.getResource("/images/BlackQueen(Chess).png");
    private static final URL BLACKROOKCHESS = MyIcon.class.getResource("/images/BlackRook(Chess).png");
    private static final URL WHITEBISHOPCHESS = MyIcon.class.getResource("/images/WhiteBishop(Chess).png");
    private static final URL WHITEKINGCHESS = MyIcon.class.getResource("/images/WhiteKing(Chess).png");
    private static final URL WHITEKNIGHTCHESS = MyIcon.class.getResource("/images/WhiteKnight(Chess).png");
    private static final URL WHITEPAWNCHESS = MyIcon.class.getResource("/images/WhitePawn(Chess).png");
    private static final URL WHITEQUEENCHESS = MyIcon.class.getResource("/images/WhiteQueen(Chess).png");
    private static final URL WHITEROOKCHESS = MyIcon.class.getResource("/images/WhiteRook(Chess).png");

    private static final URL BLACKKINGCHECKERS = MyIcon.class.getResource("/images/BlackKing(Checkers).png");
    private static final URL BLACKMENCHECKERS = MyIcon.class.getResource("/images/BlackMen(Checkers).png");
    private static final URL WHITEKINGCHECKERS = MyIcon.class.getResource("/images/WhiteKing(Checkers).png");
    private static final URL WHITEMENCHECKERS = MyIcon.class.getResource("/images/WhiteMen(Checkers).png");

    public List<URL> whitePiecesCheckers() {
        final List<URL> list = new ArrayList<>();
        list.add(WHITEMENCHECKERS);
        return list;
    }

    public List<URL> blackPiecesCheckers() {
        final List<URL> list = new ArrayList<>();
        list.add(BLACKMENCHECKERS);
        return list;
    }

    public List<URL> whitePiecesChess() {
        final List<URL> list = new ArrayList<>();
        list.add(WHITEBISHOPCHESS);
        list.add(WHITEKINGCHESS);
        list.add(WHITEKNIGHTCHESS);
        list.add(WHITEPAWNCHESS);
        list.add(WHITEQUEENCHESS);
        list.add(WHITEROOKCHESS);
        return list;
    }

    public List<URL> blackPiecesChess() {
        final List<URL> list = new ArrayList<>();
        list.add(BLACKBISHOPCHESS);
        list.add(BLACKKINGCHESS);
        list.add(BLACKKNIGHTCHESS);
        list.add(BLACKPAWNCHESS);
        list.add(BACKQUEENCHESS);
        list.add(BLACKROOKCHESS);
        return list;
    }
    
   

}
