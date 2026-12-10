package oostap2.jam.project;

import com.badlogic.gdx.Game;
import oostap2.jam.project.stuff.Mega;

public class Main extends Game {
    public Mega mega;

    @Override
    public void create() {
        mega = new Mega(this);
        setScreen(mega.screens.firstScreen);
    }
}
