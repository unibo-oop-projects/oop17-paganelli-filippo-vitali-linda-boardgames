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
    private static final Integer ROW_TABLE = 50;
    private static final Integer SIZE = 850;
    private static final Integer INI = 0;

    public StatisticsView() {

        final JFrame frame = new JFrame();
        frame.setSize(SIZE, SIZE);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle(NAME_TITLE);

        final JPanel panel = new JPanel(new GridLayout(ROW, COLUMN));

        final Object[][] datas = {
                { "White", Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI)} };
        final Object[][] datas1 = {
                { "Black", Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI) } };

        final Object[][] datad = {
                { "White", Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI) } };
        final Object[][] datad1 = {
                { "Black", Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI), Integer.valueOf(INI) } };

        final String[] columnNames = { "Colour", "Win", "Lose", "Number of moves", "Match Time",
                "Number of pieces eated" };

        final JTable tables = new JTable(datas, columnNames);
        final JTable tables1 = new JTable(datas1, columnNames);

        final JTable tabled = new JTable(datad, columnNames);
        final JTable tabled1 = new JTable(datad1, columnNames);

        final JScrollPane scrollPanes = new JScrollPane(tables);
        scrollPanes.setBorder(new TitledBorder(GAME_PLAYER_S));
        final JScrollPane scrollPanes1 = new JScrollPane(tables1);

        final JScrollPane scrollPaned = new JScrollPane(tabled);
        scrollPaned.setBorder(new TitledBorder(GAME_PLAYER_D));
        final JScrollPane scrollPaned1 = new JScrollPane(tabled1);

        tables.setRowHeight(ROW_TABLE);
        tables1.setRowHeight(ROW_TABLE);
        tabled.setRowHeight(ROW_TABLE);
        tabled1.setRowHeight(ROW_TABLE);

        // tabled.setPreferredScrollableViewportSize(new Dimension(800,16));

        panel.add(scrollPanes);
        panel.add(scrollPanes1);

        panel.add(scrollPaned);
        panel.add(scrollPaned1);

        frame.getContentPane().add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
}
