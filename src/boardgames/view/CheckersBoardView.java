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
    
    public CheckersBoardView(Map<JButton,Box> bts, GameControllerImpl ctr) {
        super(bts,ctr);
    }

    @Override
    void setFirstBoxColor(JButton jb) {
        jb.setBackground(new Color(205, 189, 157));

    }

    void setSecondBoxColor(JButton jb) {
        jb.setBackground(new Color(174, 125, 39));

    }

    @Override
    String nameIconExtension() {
        return "(Checkers).png";
    }

   

}
