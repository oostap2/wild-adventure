package oostap2.jam.project.stuff;

import com.badlogic.gdx.Screen;
import oostap2.jam.project.FirstScreen;

public class Screens {
    public Screen firstScreen;

    Screens(Mega mega) {
        firstScreen = new FirstScreen(mega);
    }
}
