package boardgames.view;

import java.awt.Color;
import java.net.URL;
import java.util.Map;

import javax.swing.JButton;

import boardgames.controller.GameControllerImpl;
import boardgames.controller.MyIcon;
import boardgames.model.board.Box;


public class CheckersBoardView extends BoardView{
    
    private static final URL BLACKKINGCHECKERS = MyIcon.class.getResource("/images/BlackKing(Checkers).png");
    private static final URL WHITEKINGCHECKERS = MyIcon.class.getResource("/images/WhiteKing(Checkers).png");
   
    private static final Integer R1 = 205;
    private static final Integer G1 = 189;
    private static final Integer B1 = 157;
    private static final Integer R2 = 174;
    private static final Integer G2 = 125;
    private static final Integer B2 = 39;

    public CheckersBoardView(final Map<JButton, Box> bts, final GameControllerImpl ctr) {
        super(bts, ctr); 
    }

    @Override
    void setFirstBoxColor(final JButton jb) {
        jb.setBackground(new Color(R1, G1, B1));

    }
    @Override
    void setSecondBoxColor(final JButton jb) {
        jb.setBackground(new Color(R2, G2, B2));

    }

    @Override
    String nameIconExtension() {
        return "(Checkers).png";
    }
    
}
