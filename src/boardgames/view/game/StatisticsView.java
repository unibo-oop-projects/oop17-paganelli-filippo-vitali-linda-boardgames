package boardgames.view.game;

import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;

public class StatisticsView {

    private static final String GAME_PLAYER_D = "Player Dama";
    private static final String GAME_PLAYER_S = "Player Chess";
    private static final String NAME_TITLE = "Statistics";
    private static final Integer COLUMN = 1;
    private static final Integer ROW = 4;
    
    public StatisticsView() {

        final JFrame frame = new JFrame();
        frame.setSize(850, 850);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle(NAME_TITLE);

        JPanel panel = new JPanel(new GridLayout(ROW, COLUMN));

        Object[][] datas = {
                { "White", new Integer(10), new Integer(10), new Integer(100), new Integer(5), new Integer(20) } };
        Object[][] datas1 = {
                { "Black", new Integer(10), new Integer(10), new Integer(100), new Integer(5), new Integer(20) } };

        Object[][] datad = {
                { "White", new Integer(10), new Integer(10), new Integer(100), new Integer(5), new Integer(20) } };
        Object[][] datad1 = {
                { "Black", new Integer(10), new Integer(10), new Integer(100), new Integer(5), new Integer(20) } };

        final String[] columnNames = { "Colour", "Win", "Lose", "Number of move", "Match Time",
                "Number of piece eated" };

        final JTable tables = new JTable(datas, columnNames);
        final JTable tables1 = new JTable(datas1, columnNames);

        final JTable tabled = new JTable(datad, columnNames);
        final JTable tabled1 = new JTable(datad1, columnNames);

        JScrollPane scrollPanes = new JScrollPane(tables);
        scrollPanes.setBorder(new TitledBorder(GAME_PLAYER_S));
        JScrollPane scrollPanes1 = new JScrollPane(tables1);

        JScrollPane scrollPaned = new JScrollPane(tabled);
        scrollPaned.setBorder(new TitledBorder(GAME_PLAYER_D));
        JScrollPane scrollPaned1 = new JScrollPane(tabled1);

        tables.setRowHeight(50);
        tables1.setRowHeight(50);
        tabled.setRowHeight(50);
        tabled1.setRowHeight(50);

        // tabled.setPreferredScrollableViewportSize(new Dimension(800,16));

        panel.add(scrollPanes);
        panel.add(scrollPanes1);

        panel.add(scrollPaned);
        panel.add(scrollPaned1);

        frame.getContentPane().add(panel);

        frame.setVisible(true);

    }

    @Override
    public void showMenu() {

    }
}
