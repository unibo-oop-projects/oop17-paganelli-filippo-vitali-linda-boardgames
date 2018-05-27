package boardgames.view;

import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.ImageIcon;
import javax.swing.JButton;

import boardgames.controller.GameControllerImpl;
import boardgames.controller.MyIcon;
import boardgames.utility.Pair;

public class ChessBoardView implements BoardView{
    
    private static final URL BLACKBISHOPCHESS = MyIcon.class.getResource("/images/BlackBishop(Chess).png");
    private static final URL BLACKKINGCHESS = MyIcon.class.getResource("/images/BlackKing(Chess).png");
    private static final URL BLACKKNIGHTCHESS = MyIcon.class.getResource("/images/BlackKnight(Chess).png");
    private static final URL BLACKPAWNCHESS = MyIcon.class.getResource("/images/BlackPawn(Chess).png");
    private static final URL BLACKQUEENCHESS = MyIcon.class.getResource("/images/BlackQueen(Chess).png");
    private static final URL BLACKROOKCHESS = MyIcon.class.getResource("/images/BlackRook(Chess).png");
    private static final URL WHITEBISHOPCHESS = MyIcon.class.getResource("/images/WhiteBishop(Chess).png");
    private static final URL WHITEKINGCHESS = MyIcon.class.getResource("/images/WhiteKing(Chess).png");
    private static final URL WHITEKNIGHTCHESS = MyIcon.class.getResource("/images/WhiteKnight(Chess).png");
    private static final URL WHITEPAWNCHESS = MyIcon.class.getResource("/images/WhitePawn(Chess).png");
    private static final URL WHITEQUEENCHESS = MyIcon.class.getResource("/images/WhiteQueen(Chess).png");
    private static final URL WHITEROOKCHESS = MyIcon.class.getResource("/images/WhiteRook(Chess).png");
    
    private ImageIcon whiterook = new ImageIcon(WHITEROOKCHESS);
    private ImageIcon whiteknight = new ImageIcon(WHITEKNIGHTCHESS);
    private ImageIcon whitebishop = new ImageIcon(WHITEBISHOPCHESS);
    private ImageIcon whitequeen = new ImageIcon(WHITEQUEENCHESS);
    private ImageIcon whiteking = new ImageIcon(WHITEKINGCHESS);
    private ImageIcon whitepawn = new ImageIcon(WHITEPAWNCHESS);

    private ImageIcon blackrook = new ImageIcon(BLACKROOKCHESS);
    private ImageIcon blackknight = new ImageIcon(BLACKKNIGHTCHESS);
    private ImageIcon blackbishop = new ImageIcon(BLACKBISHOPCHESS);
    private ImageIcon blackqueen = new ImageIcon(BLACKQUEENCHESS);
    private ImageIcon blackking = new ImageIcon(BLACKKINGCHESS);
    private ImageIcon blackpawn = new ImageIcon(BLACKPAWNCHESS);
    
    private static final int NUM_BUTTONS = 8;

    
    Map<Pair<Integer, Integer>, JButton> buttons;
    GameControllerImpl controller;
    private Map<Pair<Integer, Integer>, JButton> whitePieces = new HashMap<>();
    private Map<Pair<Integer, Integer>, JButton> blackPieces = new HashMap<>();
    
 public ChessBoardView(Map<Pair<Integer, Integer>, JButton> buttons, GameControllerImpl controller) {
     this.buttons = buttons;
     this.controller = controller;
}
 
 
 @Override
 public void arrangeInitPiecesIcon() {

     for (int i = 0; i < NUM_BUTTONS; i++) {
         final Pair<Integer, Integer> p = controller.getGameBoard().getBlackStartPieces().get(i).getBox().getPair();
         this.buttons.get(p).setIcon(blackpawn);
         this.blackPieces.put(p, this.buttons.get(p));

     }
     
     final Pair<Integer, Integer> p = controller.getGameBoard().getBlackStartPieces().get(8).getBox().getPair(); 
     final Pair<Integer, Integer> p1 = controller.getGameBoard().getBlackStartPieces().get(9).getBox().getPair(); 
     final Pair<Integer, Integer> p2 = controller.getGameBoard().getBlackStartPieces().get(10).getBox().getPair();
     final Pair<Integer, Integer> p3 = controller.getGameBoard().getBlackStartPieces().get(11).getBox().getPair(); 
     final Pair<Integer, Integer> p4 = controller.getGameBoard().getBlackStartPieces().get(12).getBox().getPair(); 
     final Pair<Integer, Integer> p5 = controller.getGameBoard().getBlackStartPieces().get(13).getBox().getPair();
     final Pair<Integer, Integer> p6 = controller.getGameBoard().getBlackStartPieces().get(14).getBox().getPair();
     final Pair<Integer, Integer> p7 = controller.getGameBoard().getBlackStartPieces().get(15).getBox().getPair();
     this.buttons.get(p).setIcon(blackking);
     this.buttons.get(p1).setIcon(blackqueen);
     this.buttons.get(p2).setIcon(blackrook);
     this.buttons.get(p3).setIcon(blackrook);
     this.buttons.get(p4).setIcon(blackbishop);
     this.buttons.get(p5).setIcon(blackbishop);
     this.buttons.get(p6).setIcon(blackknight);
     this.buttons.get(p7).setIcon(blackknight);
     
     this.blackPieces.put(p,this.buttons.get(p));
     this.blackPieces.put(p1,this.buttons.get(p1));
     this.blackPieces.put(p2,this.buttons.get(p2));
     this.blackPieces.put(p3,this.buttons.get(p3));
     this.blackPieces.put(p4,this.buttons.get(p4));
     this.blackPieces.put(p5,this.buttons.get(p5));
     this.blackPieces.put(p6,this.buttons.get(p6));
     this.blackPieces.put(p7,this.buttons.get(p7));
     
     
     for (int i = 0; i < NUM_BUTTONS; i++) {
         final Pair<Integer, Integer> pl = controller.getGameBoard().getWhiteStartPieces().get(i).getBox().getPair();
         this.buttons.get(pl).setIcon(whitepawn);
         this.whitePieces.put(pl, this.buttons.get(pl));
     }

     final Pair<Integer, Integer> p0 = controller.getGameBoard().getWhiteStartPieces().get(8).getBox().getPair();
     final Pair<Integer, Integer> p11 = controller.getGameBoard().getWhiteStartPieces().get(9).getBox().getPair();
     final Pair<Integer, Integer> p22 = controller.getGameBoard().getWhiteStartPieces().get(10).getBox().getPair();
     final Pair<Integer, Integer> p33 = controller.getGameBoard().getWhiteStartPieces().get(11).getBox().getPair();
     final Pair<Integer, Integer> p44 = controller.getGameBoard().getWhiteStartPieces().get(12).getBox().getPair();
     final Pair<Integer, Integer> p55 = controller.getGameBoard().getWhiteStartPieces().get(13).getBox().getPair();
     final Pair<Integer, Integer> p66 = controller.getGameBoard().getWhiteStartPieces().get(14).getBox().getPair();
     final Pair<Integer, Integer> p77 = controller.getGameBoard().getWhiteStartPieces().get(15).getBox().getPair();
     this.buttons.get(p0).setIcon(whiteking);
     this.buttons.get(p11).setIcon(whitequeen);
     this.buttons.get(p22).setIcon(whiterook);
     this.buttons.get(p33).setIcon(whiterook);
     this.buttons.get(p44).setIcon(whitebishop);
     this.buttons.get(p55).setIcon(whitebishop);
     this.buttons.get(p66).setIcon(whiteknight);
     this.buttons.get(p77).setIcon(whiteknight);
     
     this.whitePieces.put(p0,this.buttons.get(p0));
     this.whitePieces.put(p11,this.buttons.get(p11));
     this.whitePieces.put(p22,this.buttons.get(p22));
     this.whitePieces.put(p33,this.buttons.get(p33));
     this.whitePieces.put(p44,this.buttons.get(p44));
     this.whitePieces.put(p55,this.buttons.get(p55));
     this.whitePieces.put(p66,this.buttons.get(p66));
     this.whitePieces.put(p77,this.buttons.get(p77));

 }

}
