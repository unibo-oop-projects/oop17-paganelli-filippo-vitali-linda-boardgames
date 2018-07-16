package boardgames.view;

import java.util.Map;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JButton;

import boardgames.controller.GameControllerImpl;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;

public abstract class BoardView {


    private static final Integer RGB1 = 11435303;
    private static final Integer RGB2 = 13483421;

    private final Map<JButton, Box> buttons;

    private final GameControllerImpl controller;


    /* GUARDARE ABRSTRACT METHOD E TEMPLATE METHOD */

    public BoardView(Map<JButton, Box> buttons, GameControllerImpl controller) {
        this.buttons = buttons;
        this.controller = controller;
    }

    abstract String nameIconExtension();

    /**
     * Place the images corresponding to the pieces on the board.
     */
    public void arrangeInitPiecesIcon() {

//        for (final JButton bj : this.buttons.keySet()) {
//            for (final Piece p : controller.getGamePieces()) {
//                if (this.buttons.get(bj).getPair().equals(p.getBox().getPair())) {
//                    this.buttons.get(bj).setPiece(Optional.of(p));
//                    bj.setIcon(new ImageIcon(CheckersBoardView.class
//                            .getResource("/images/" + p.getColour().toString() + p.getName() + this.nameIconExtension())));
//                }
//            }
//        }

       controller.getGamePieces().forEach(gamePiece -> this.buttons.keySet().stream()
               .filter(bj -> this.buttons.get(bj).getPair().equals(gamePiece.getBox().getPair()))
               .forEach(bj -> {
                   this.buttons.get(bj).setPiece(Optional.of(gamePiece));
                   bj.setIcon(new ImageIcon(CheckersBoardView.class.getResource(
                           "/images/" + gamePiece.getColour().toString() + gamePiece.getName() + this.nameIconExtension())));
               }));
    
    
    
    }

    abstract void setFirstBoxColor(JButton jb);

    abstract void setSecondBoxColor(JButton jb);


    /**
     * @return darker color of the board's box
     */
    public static Integer getRgb1() {
        return RGB1;
    }

    /**
     * @return lighter color of the board's box
     */
    public static Integer getRgb2() {
        return RGB2;
    }

}
