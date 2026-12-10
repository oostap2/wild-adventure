package oostap2.jam.project;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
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

public class FirstScreen implements Screen {
    public Mega mega;
    public Button buttonStart, exitButton;
    Text text, sad;

    public FirstScreen(Mega mega) {
        this.mega = mega;
    }

    @Override
    public void show() {
        createStartButton();
        createExitButton();
        text = new Text(30, 650);
    }

    private void createStartButton() {
        if (buttonStart != null) return;
        buttonStart = new Button(mega, 50, 400, 220, 70);
    }

    private void createExitButton() {
        if (exitButton != null) return;
        exitButton = new Button(mega, 50, 200, 220, 70);
    }

    private void logic() {
//        if (buttonStart.isPressed() || Gdx.input.isKeyPressed(Input.Keys.ENTER)) mega.setScreen(new FinalScreen(mega));
        if (buttonStart.justPressed() || Gdx.input.isKeyPressed(Input.Keys.ENTER)) mega.setScreen(new SecondScreen(mega));
        if (exitButton.justPressed()) {
            Gdx.app.exit();
            sad = new Text(-350, 60);
        }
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
        mega.drawButton(buttonStart, "Start");
        mega.drawButton(exitButton, "Exit");

        mega.font.getData().setScale(18);
        mega.font.draw(b, "Wild Adventure", text.x, text.y);
        if (sad != null) mega.drawText(sad, "you can't exit the game if it is in the browser, just close this page or something");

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
