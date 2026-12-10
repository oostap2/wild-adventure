package oostap2.jam.project.stuff;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import oostap2.jam.project.Main;

public class Mega {
    public boolean isAndroid = Gdx.app.getType() == Application.ApplicationType.Android;
    private final Main main;
    public SpriteBatch batch;
    public Viewport viewport;
    public Screens screens;
    public AssetManager assets;
    private Texture fontTexture;
    public BitmapFont font;
    public Camera camera;
    public Music music;

    public Mega(Main main) {
        this.main = main;
        batch = new SpriteBatch();
        viewport = new FitViewport(1280, 720);
        screens = new Screens(this);
        camera = new Camera();
        music = Gdx.audio.newMusic(Gdx.files.internal("space.ogg"));
        music.setVolume(0.9f);
        music.setLooping(true);

        loadAssets();
        loadFont();
    }

    public void drawButton(Button button, String text) {
        if (button == null) return;
        batch.draw(assets.get("button.png", Texture.class), button.x, button.y, button.w, button.h);
        font.getData().setScale(0.1f * button.h);
        font.draw(batch, " " + text, button.x, button.y + button.h * 0.7f);
    }

    private void drawGrindObject(GrindObject object, String texture) {
        batch.draw(assets.get(texture, Texture.class), object.x - camera.x + camera.offsetX, object.y - camera.y + camera.offsetY, GrindObject.w, GrindObject.h);
    }

    private void drawCatapultObject(Catapult object, String texture) {
        batch.draw(assets.get(texture, Texture.class), object.x - camera.x + camera.offsetX, object.y - camera.y + camera.offsetY, Catapult.w, Catapult.h);
    }

    public void drawPlayer(Player player) {
        batch.draw(assets.get("player.png", Texture.class), player.x - camera.x + camera.offsetX, player.y - camera.y + camera.offsetY, Player.w, Player.h);
    }

    public void drawArrow(Arrow arrow) {
        if (arrow == null) return;
        if (arrow.vx > 0) {
            batch.draw(assets.get("arrow.png", Texture.class), arrow.x - camera.x + camera.offsetX, arrow.y - camera.y + camera.offsetY, Arrow.w, Arrow.h);
            return;
        }
        batch.draw(assets.get("arrow.png", Texture.class), arrow.x - camera.x + camera.offsetX, arrow.y - camera.y + camera.offsetY, Arrow.w, Arrow.h, 0,0,144,12,true, false);
    }

    public void drawBoulder(Boulder arrow) {
        if (arrow == null) return;
        batch.draw(assets.get("boulder.png", Texture.class), arrow.x - camera.x + camera.offsetX, arrow.y - camera.y + camera.offsetY, Boulder.w, Boulder.h);
    }

    public void drawCrossbow(Crossbow crossbow) {
        String fileName = "crossbow_empty.png";
        if (crossbow.recharge < 0) fileName = "crossbow.png";
        if (crossbow.player.dir > 0) {
            batch.draw(assets.get(fileName, Texture.class), crossbow.player.x - camera.x + camera.offsetX +15, crossbow.player.y - camera.y + camera.offsetY +5, 40, 40);
            return;
        }
        batch.draw(assets.get(fileName, Texture.class), crossbow.player.x - camera.x + camera.offsetX -15, crossbow.player.y - camera.y + camera.offsetY +5, 40, 40, 0,0,144,144,true, false);
    }

    public void drawDirt(Dirt dirt) {
        drawGrindObject(dirt, "dirt.png");
    }

    public void drawGrass(Grass grass) {
        drawGrindObject(grass, "grass.png");
    }

    public void drawAnimal(Animal animal) {
        drawGrindObject(animal, "animal.png");
    }

    public void drawCrossbowItem(CrossbowItem crossbowItem) {
        drawGrindObject(crossbowItem, "crossbow_empty.png");
    }

    public void drawCatapult(Catapult catapult) {
        if (catapult.recharge <= 0) drawCatapultObject(catapult, "catapult.png");
        else if (catapult.recharge < 0.5f) drawCatapultObject(catapult, "catapult_empty.png");
        else drawCatapultObject(catapult, "catapult_used.png");
    }

    public void drawText(Text text, String s) {
        font.getData().setScale(2);
        font.draw(batch, " " + s, text.x - camera.x + camera.offsetX, text.y - camera.y + camera.offsetY);
    }

    public void setScreen(Screen screen) {
        main.setScreen(screen);
    }

    private void loadAssets() {
        assets = new AssetManager();
        assets.load("player.png", Texture.class);
        assets.load("boulder.png", Texture.class);
        assets.load("catapult.png", Texture.class);
        assets.load("catapult_empty.png", Texture.class);
        assets.load("catapult_used.png", Texture.class);
        assets.load("crossbow.png", Texture.class);
        assets.load("crossbow_empty.png", Texture.class);
        assets.load("grass.png", Texture.class);
        assets.load("arrow.png", Texture.class);
        assets.load("sky.png", Texture.class);
        assets.load("button.png", Texture.class);
        assets.load("dirt.png", Texture.class);
        assets.load("animal.png", Texture.class);
        assets.finishLoading();
    }

    private void loadFont() {
        fontTexture = new Texture(Gdx.files.internal("font/font.png"), true);
        fontTexture.setFilter(Texture.TextureFilter.MipMapLinearLinear, Texture.TextureFilter.Nearest);
        font = new BitmapFont(Gdx.files.internal("font/font.fnt"), new TextureRegion(fontTexture), false);
    }

    public void resize(int w, int h) {
        viewport.update(w, h, true);
    }

    public void dispose() {
        fontTexture.dispose();
        font.dispose();
        assets.dispose();
        batch.dispose();
        music.dispose();
    }

    public boolean rectInteraction
        (float x1, float y1, float w1, float h1,
         float x2, float y2, float w2, float h2) {

        if (x1 + w1 <= x2) return false;
        if (x1 >= x2 + w2) return false;
        if (y1 + h1 <= y2) return false;
        return !(y1 >= y2 + h2);
    }
}
