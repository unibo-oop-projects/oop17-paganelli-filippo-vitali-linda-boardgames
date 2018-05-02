<<<<<<< HEAD
package boardgames.applauncher;

import boardgames.controller.GameControllerImpl;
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
        GameControllerImpl controller = GameControllerImpl.getGameControllerImpl();
        final MenuView v = new MenuViewImpl(controller);
        v.showMenu();
    }

}
=======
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
>>>>>>> c3fd39d5068228bf9ba7179e4a031bd631d72931
