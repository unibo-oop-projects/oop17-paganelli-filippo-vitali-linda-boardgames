package boardgames.applauncher;

import boardgames.view.View;
import boardgames.view.ViewImpl;

public class ApplicationLauncher {

    public static void main(String[] args) {
       View v =  new ViewImpl();
       v.showMenu();
    }

}
