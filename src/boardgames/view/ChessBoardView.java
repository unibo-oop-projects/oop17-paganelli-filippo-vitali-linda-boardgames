package boardgames.view;

import java.awt.Color;

import java.net.URL;

import java.util.Map;
import javax.swing.JButton;

import boardgames.controller.GameControllerImpl;

import boardgames.model.board.Box;

public class ChessBoardView extends BoardView {

    public ChessBoardView(Map<JButton, Box> bts, GameControllerImpl ctr) {
        super(bts, ctr);
    }


    @Override
    void setFirstBoxColor(JButton jb) {
        jb.setBackground(new Color(174, 125, 39));

    }

    void setSecondBoxColor(JButton jb) {
        jb.setBackground(new Color(205, 189, 157));

    }

    @Override
    String nameIconExtension() {
        return "(Chess).png";
    }

}
