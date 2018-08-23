package boardgames.controller;

import java.util.List;

import boardgames.utility.BoardGame;

public interface Statistics {
    /*
     * 
     */
    void addMatchPlayed(BoardGame game, boolean timeGame);

    /*
     * 
     */
    int getMatchesPlayed(BoardGame game, boolean timeGame);

    /*
     * ritorna le vittoroe del giocatore 1 nel gioco indicato
     */
    List<Integer> getWonP1(BoardGame game, boolean timeGame);

    /*
     * ritorna le vittorie del giocatore 2 nel gioco indicato
     */
    int getWonP2(BoardGame game, boolean timeGame);

    /*
     * aggiunge una vittoria al giocatore 1 nel gioco indicato
     */
    void addWonP1(BoardGame game, boolean timeGame);

    /*
     * aggiunge una vittoria al giocatore 2 nel gioco indicato
     */
    void addWonP2(BoardGame game, boolean timeGame);

    /*
     * 
     */
    int getLostP1(BoardGame game, boolean timeGame);

    /*
     * 
     */
    int getLostP2(BoardGame game, boolean timeGame);

    /*
     * 
     */
    void addLostP1(String game, boolean timeGame);

    /*
     * 
     */
    void addLostP2(String game, boolean timeGame);

    /*
     * 
     */
    int getParP(String game, boolean timeGame);

    /*
     * 
     */
    void addParP(String game, boolean timeGame);
    
}
