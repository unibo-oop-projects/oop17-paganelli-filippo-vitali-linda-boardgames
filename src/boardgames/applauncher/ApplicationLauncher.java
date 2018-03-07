package boardgames.applauncher;

import boardgames.view.MenuView;
import boardgames.view.MenuViewImpl;

public class ApplicationLauncher {

    public static void main(final String[] args) {
       final MenuView v =  new MenuViewImpl();
       v.showMenu();
    }

}
