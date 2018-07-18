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
    Color getFirstBoxColor() {
        return new Color(BoardView.getRgb1());

    }
    @Override
    Color getSecondBoxColor() {
        return new Color(BoardView.getRgb2());

    }

    @Override
    final String nameIconExtension() {
        return "(Chess).png";
    }

}
