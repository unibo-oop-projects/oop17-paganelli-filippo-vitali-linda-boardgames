package boardgames.view;

import java.awt.Color;
import java.net.URL;
import java.util.Map;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JButton;

import boardgames.controller.GameControllerImpl;
import boardgames.controller.MyIcon;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.utility.Pair;

public class CheckersBoardView extends BoardView{
    
    private static final URL BLACKKINGCHECKERS = MyIcon.class.getResource("/images/BlackKing(Checkers).png");
    private static final URL BLACKMENCHECKERS = MyIcon.class.getResource("/images/BlackMen(Checkers).png");
    private static final URL WHITEKINGCHECKERS = MyIcon.class.getResource("/images/WhiteKing(Checkers).png");
    private static final URL WHITEMENCHECKERS = MyIcon.class.getResource("/images/WhiteMen(Checkers).png");

    private ImageIcon blackKing = new ImageIcon(BLACKKINGCHECKERS);
    private ImageIcon blackMan = new ImageIcon(BLACKMENCHECKERS);
    private ImageIcon whiteKing = new ImageIcon(WHITEKINGCHECKERS);
    private ImageIcon whiteMan = new ImageIcon(WHITEMENCHECKERS);

    
    public CheckersBoardView(Map<JButton,Box> bts, GameControllerImpl ctr) {
        super(bts,ctr);
    }

    @Override
    public void arrangeInitPiecesIcon() {

//        buttons.get(new Pair<>(1, 0)).setIcon(whiteMan);
//        buttons.get(new Pair<>(3, 0)).setIcon(whiteMan);
//        buttons.get(new Pair<>(5, 0)).setIcon(whiteMan);
//        buttons.get(new Pair<>(7, 0)).setIcon(whiteMan);
//        
//        buttons.get(new Pair<>(0, 1)).setIcon(whiteMan);
//        buttons.get(new Pair<>(2, 1)).setIcon(whiteMan);
//        buttons.get(new Pair<>(4, 1)).setIcon(whiteMan);
//        buttons.get(new Pair<>(6, 1)).setIcon(whiteMan);
//        
//        buttons.get(new Pair<>(1, 2)).setIcon(whiteMan);
//        buttons.get(new Pair<>(3, 2)).setIcon(whiteMan);
//        buttons.get(new Pair<>(5, 2)).setIcon(whiteMan);
//        buttons.get(new Pair<>(7, 2)).setIcon(whiteMan);
//        
//        
//        buttons.get(new Pair<>(0, 7)).setIcon(blackMan);
//        buttons.get(new Pair<>(2, 7)).setIcon(blackMan);
//        buttons.get(new Pair<>(4, 7)).setIcon(blackMan);
//        buttons.get(new Pair<>(6, 7)).setIcon(blackMan);
//        
//        buttons.get(new Pair<>(1, 6)).setIcon(blackMan);
//        buttons.get(new Pair<>(3, 6)).setIcon(blackMan);
//        buttons.get(new Pair<>(5, 6)).setIcon(blackMan);
//        buttons.get(new Pair<>(7, 6)).setIcon(blackMan);
//        
//        buttons.get(new Pair<>(0, 5)).setIcon(blackMan);
//        buttons.get(new Pair<>(2, 5)).setIcon(blackMan);
//        buttons.get(new Pair<>(4, 5)).setIcon(blackMan);
//        buttons.get(new Pair<>(6, 5)).setIcon(blackMan);

    }

    @Override
    void setFirstBoxColor(JButton jb) {
        jb.setBackground(new Color(205, 189, 157));

    }

    void setSecondBoxColor(JButton jb) {
        jb.setBackground(new Color(174, 125, 39));

    }

}
