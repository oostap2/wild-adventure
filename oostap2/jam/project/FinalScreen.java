package oostap2.jam.project;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.Viewport;
import oostap2.jam.project.stuff.Button;
import oostap2.jam.project.stuff.Mega;
import oostap2.jam.project.stuff.Text;

public class FinalScreen implements Screen {

    public Mega mega;
    public Button buttonRestart, exitButton;
    Text text;

    public FinalScreen(Mega mega) {
        this.mega = mega;
    }

    @Override
    public void show() {
        createStartButton();
        text = new Text(300, 660);
        createExitButton();
        mega.camera.set(0, 0);
    }

    private void createStartButton() {
        if (buttonRestart != null) return;
        buttonRestart = new Button(mega, 50, 400, 280, 70);
    }

    private void createExitButton() {
        if (exitButton != null) return;
        exitButton = new Button(mega, 50, 200, 350, 70);
    }

    private void logic() {
        if (exitButton.justPressed()) mega.setScreen(mega.screens.firstScreen);
    }

    @Override
    public void render(float delta) {
        logic();

        Viewport v = mega.viewport;
        SpriteBatch b = mega.batch;
        AssetManager a = mega.assets;
        ScreenUtils.clear(Color.BLACK);
        v.apply();
        b.setProjectionMatrix(v.getCamera().combined);
        b.begin();

        b.draw(a.get("sky.png", Texture.class), 0, 0, 1280, 720);
        mega.drawButton(exitButton, "main menu");
        mega.font.getData().setScale(3);
        mega.font.draw(b, "That's it. You won! \nThanks for playing my small adventure game. \nI was in hurry making it form scratch \nThis is my first time being in game jam \nIt is based on ancient machinery because of crossbow and catapults", text.x, text.y);

        b.end();
    }

    @Override
    public void resize(int width, int height) {
        if(width <= 0 || height <= 0) return;

        mega.resize(width, height);
    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void hide() {
        // This method is called when another screen replaces this one.
    }

    @Override
    public void dispose() {
        // Destroy screen's assets here.
    }
}
