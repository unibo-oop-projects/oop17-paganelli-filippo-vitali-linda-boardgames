package boardgames.view;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JButton;

import boardgames.controller.GameControllerImpl;
import boardgames.controller.MyIcon;
import boardgames.model.board.Board;
import boardgames.model.board.Box;
import boardgames.model.piece.Piece;
import boardgames.model.piece.Queen;
import boardgames.utility.Pair;

public class ChessBoardView extends BoardView {

    private static final URL BlackBishop = ChessBoardView.class.getResource("/images/BlackBishop(Chess).png");
    private static final URL BlackKing = ChessBoardView.class.getResource("/images/BlackKing(Chess).png");
    private static final URL BlackKnight = ChessBoardView.class.getResource("/images/BlackKnight(Chess).png");
    private static final URL BlackPawn = ChessBoardView.class.getResource("/images/BlackPawn(Chess).png");
    private static final URL BlackQueen = ChessBoardView.class.getResource("/images/BlackQueen(Chess).png");
    private static final URL BlackRook = ChessBoardView.class.getResource("/images/BlackRook(Chess).png");
    private static final URL WhiteBishop = ChessBoardView.class.getResource("/images/WhiteBishop(Chess).png");
    private static final URL WhiteKing = ChessBoardView.class.getResource("/images/WhiteKing(Chess).png");
    private static final URL WhiteKnight = ChessBoardView.class.getResource("/images/WhiteKnight(Chess).png");
    private static final URL WhitePawn = ChessBoardView.class.getResource("/images/WhitePawn(Chess).png");
    private static final URL WhiteQueen = ChessBoardView.class.getResource("/images/WhiteQueen(Chess).png");
    private static final URL WhiteRook = ChessBoardView.class.getResource("/images/WhiteRook(Chess).png");

    private ImageIcon whiterook = new ImageIcon(WhiteRook);
    private ImageIcon whiteknight = new ImageIcon(WhiteKnight);
    private ImageIcon whitebishop = new ImageIcon(WhiteBishop);
    private ImageIcon whitequeen = new ImageIcon(WhiteQueen);
    private ImageIcon whiteking = new ImageIcon(WhiteKing);
    private ImageIcon whitepawn = new ImageIcon(WhitePawn);

    private ImageIcon blackrook = new ImageIcon(BlackRook);
    private ImageIcon blackknight = new ImageIcon(BlackKnight);
    private ImageIcon blackbishop = new ImageIcon(BlackBishop);
    private ImageIcon blackqueen = new ImageIcon(BlackQueen);
    private ImageIcon blackking = new ImageIcon(BlackKing);
    private ImageIcon blackpawn = new ImageIcon(BlackPawn);

    public ChessBoardView(Map<JButton, Box> bts, GameControllerImpl ctr) {
        super(bts, ctr);
    }

    @Override
    public void arrangeInitPiecesIcon() {

        for (final JButton bj : this.buttons.keySet()) {
            for (final Piece p : controller.getGameBoard().getBlackStartPieces()) {
                this.buttons.get(bj).setPiece(Optional.of(p));
                if (this.buttons.get(bj).getPair().equals(p.getBox().getPair())) {
                    bj.setIcon(new ImageIcon(
                            ChessBoardView.class.getResource("/images/" + "Black" + p.getName() + "(Chess).png")));
                    break;
                }
            }
        }

        for (final JButton bj : this.buttons.keySet()) {
            for (final Piece p : controller.getGameBoard().getWhiteStartPieces()) {
                this.buttons.get(bj).setPiece(Optional.of(p));
                if (this.buttons.get(bj).getPair().equals(p.getBox().getPair())) {
                    bj.setIcon(new ImageIcon(
                            ChessBoardView.class.getResource("/images/" + "White" + p.getName() + "(Chess).png")));
                    break;
                }
            }
        }

    }


    @Override
    void setFirstBoxColor(JButton jb) {
        jb.setBackground(new Color(174, 125, 39));

    }

    void setSecondBoxColor(JButton jb) {
        jb.setBackground(new Color(205, 189, 157));

    }

}
