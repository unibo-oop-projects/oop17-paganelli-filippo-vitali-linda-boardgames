package boardgames.view;

import java.util.Map;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JButton;

import boardgames.controller.GameControllerImpl;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;

public abstract class BoardView {

    private static final int NUM_BUTTONS = 8;

    private Map<JButton, Box> buttons;

    private GameControllerImpl controller;

    /* GUARDARE ABRSTRACT METHOD E TEMPLATE METHOD */

    public static int getNumButtons() {
        return NUM_BUTTONS;
    }

    public BoardView(Map<JButton, Box> buttons, GameControllerImpl controller) {
        this.buttons = buttons;
        this.controller = controller;
    }

    abstract String nameIconExtension();

    public void arrangeInitPiecesIcon() {

        for (final JButton bj : this.buttons.keySet()) {
            for (final Piece p : controller.getGameBoard().getBlackStartPieces()) {
                if (this.buttons.get(bj).getPair().equals(p.getBox().getPair())) {
                    this.buttons.get(bj).setPiece(Optional.of(p));
                    bj.setIcon(new ImageIcon(CheckersBoardView.class
                            .getResource("/images/" + "Black" + p.getName() + this.nameIconExtension())));

                }
            }
        }

        for (final JButton bj : this.buttons.keySet()) {
            for (final Piece p : controller.getGameBoard().getWhiteStartPieces()) {
                if (this.buttons.get(bj).getPair().equals(p.getBox().getPair())) {
                    this.buttons.get(bj).setPiece(Optional.of(p));
                    bj.setIcon(new ImageIcon(CheckersBoardView.class
                            .getResource("/images/" + "White" + p.getName() + this.nameIconExtension())));

                }
            }
        }


    }

    abstract void setFirstBoxColor(JButton jb);

    abstract void setSecondBoxColor(JButton jb);
}
