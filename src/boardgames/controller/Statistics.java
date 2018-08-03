package boardgames.controller;

public interface Statistics {

	/*
	 * 
	 */
	void addMatchPlayed(String game, boolean timeGame);
	
	/*
	 * 
	 */
	int getMatchesPlayed(String game, boolean timeGame);
	
	/*	ritorna le vittoroe del giocatore 1 nel
	 * 	gioco indicato
	 */
	int getWonP1(String game, boolean timeGame);
	
	/*	ritorna le vittorie del giocatore 2 nel
	 * 	gioco indicato
	 */
	int getWonP2(String game, boolean timeGame);
	
	/*	aggiunge una vittoria al giocatore 1 nel
	 * 	gioco indicato
	 */
	void addWonP1(String game, boolean timeGame);
	
	/*	aggiunge una vittoria al giocatore 2 nel
	 * 	gioco indicato
	 */
	void addWonP2(String game, boolean timeGame);
	
	/*
	 * 
	 */
	int getLostP1(String game, boolean timeGame);
	
	/*
	 * 
	 */
	int getLostP2(String game, boolean timeGame);
	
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
