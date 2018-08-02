package boardgames.view.board;

import java.awt.event.ActionListener;
import java.util.Map;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import boardgames.model.board.Box;

public interface BoardView {
    
    Map<JButton, Optional<Box>> getButtons();
    JPanel getGridPanel();
    void initBoardGrid(final ActionListener al);
    void repaintBoard();
    void arrangeInitPiecesIcon();
    ImageIcon resizeIcon(String color,String name,double perc);

}
