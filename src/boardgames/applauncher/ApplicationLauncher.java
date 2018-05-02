package boardgames.applauncher;

import boardgames.view.MenuView;
import boardgames.view.MenuViewImpl;

/**
 * Class that starts the game.
 *
 */
public final class ApplicationLauncher {

    private ApplicationLauncher() {

    }

    /**
     * Main class.
     * 
     * @param args
     *            unused
     */
    public static void main(final String[] args) {
        final MenuView v = new MenuViewImpl();
        v.showMenu();
    }

}
