package boardgames.view;

import java.awt.Color;
import java.net.URL;
import java.util.Map;

import javax.swing.JButton;

import boardgames.controller.GameControllerImpl;

import boardgames.model.board.Box;


public class CheckersBoardView extends BoardView{
    
    private static final URL BLACKKINGCHECKERS = CheckersBoardView.class.getResource("/images/BlackKing(Checkers).png");
    private static final URL WHITEKINGCHECKERS = CheckersBoardView.class.getResource("/images/WhiteKing(Checkers).png");
   
    public CheckersBoardView(final Map<JButton, Box> bts, final GameControllerImpl ctr) {
        super(bts, ctr); 
    }

    @Override
    void setFirstBoxColor(final JButton jb) {
        jb.setBackground(new Color(BoardView.getRgb2()));

    }
    @Override
    void setSecondBoxColor(final JButton jb) {
        jb.setBackground(new Color(BoardView.getRgb1()));

    }

    @Override
    String nameIconExtension() {
        return "(Checkers).png";
    }
    
}
