package oostap2.jam.project;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.Viewport;
import oostap2.jam.project.stuff.*;

public class SecondScreen implements Screen {
    public Mega mega;
    Player player;
    Array<Dirt> dirt;
    Array<Grass> grass;
    Array<Animal> animal;
    CrossbowItem crossbowItem;
    boolean crossbow;
    Crossbow bow;
    Text controls, warning, tutorial, tutorial2, obstacle, parkour;
    Arrow arrow;
    Button left, right, jump, space;

    public SecondScreen(Mega mega) {
        this.mega = mega;
    }

    @Override
    public void show() {
        addButtons();
        player = new Player(mega, 90, 420);
        addDirt();
        addGrass();
        animal = null;
        addAnimal();
        controls = new Text(200, 400);
        warning = new Text(1600, 450);
        tutorial = new Text(2400, 280);
        tutorial2 = new Text(2400, 390);
        obstacle = new Text(3300, 400);
        parkour = new Text(7300, 550);
        crossbowItem = new CrossbowItem(mega, 41, 5);
        crossbowItem.toGrind();
        crossbow = false;
        bow = new Crossbow(player);
        arrow = null;
        if (!mega.music.isPlaying()) mega.music.play();
    }

    private void addButtons() {
        if (!mega.isAndroid) return;
        left = new Button(mega, 5, 5, 200, 80);
        right = new Button(mega, 210, 5, 220, 80);
        jump = new Button(mega, 1280 - 5 - 200, 5, 200, 80);
        space = new Button(mega, 1280 * 0.5f, 5, 220, 70);
    }

    private void addDirt() {
        if (dirt != null) return;
        dirt = new Array<>();
        for (int y = 0; y < 2; y++) {
            for (int x = 0; x < 150; x++) {
                Dirt d = new Dirt(mega, x, y);
                d.toGrind();
                dirt.add(d);
            }
        }
        for (int y = 2; y < 14; y++) {
            Dirt d = new Dirt(mega, 0, y);
            d.toGrind();
            dirt.add(d);
        }
        Dirt d2 = new Dirt(mega, 88, 3);
        d2.toGrind();
        dirt.add(d2);
        for (int i = 0; i < 5; i++) {
            Dirt d = new Dirt(mega, 90+i*7, 6);
            d.toGrind();
            dirt.add(d);
        }
        for (int y = 2; y < 8; y++) {
            Dirt d = new Dirt(mega, 122, y);
            d.toGrind();
            dirt.add(d);
        }
    }

    private void addGrass() {
        if (grass != null) return;
        grass = new Array<>();
        for (int x = 1; x < 150; x++) {
            Grass g = new Grass(mega, x, 2);
            g.toGrind();
            grass.add(g);
        }
    }

    private void addAnimal() {
        if (animal != null) return;
        animal = new Array<>();
        animal.add(
            new Animal(mega, 30, 2)
        );
        for (int i = 0; i < 20; i++) {
            animal.add(
                new Animal(mega, 70+ i*0.8f, 2)
            );
        }
        for (int i = 0; i < animal.size; i++) {
            animal.get(i).toGrind();
        }
    }

    private void logic(float dt) {
        if (player.vx > 0) {
            bow.dir = 1; player.dir = 1;
        }
        if (player.vx < 0) {
            bow.dir = -1; player.dir = -1;
        }
        if (left != null && right != null && jump != null) {
            if (left.isPressed()) {
                player.vx = Math.max(-Player.MAX_XV, player.vx - 2220 * dt);
            }
            if (right.isPressed()) {
                player.vx = Math.min(Player.MAX_XV, player.vx + 2220 * dt);
            }
            if (jump.isPressed() && player.jump) {
                player.vy = 700;
            }
        } else {
            if (Gdx.input.isKeyPressed(Input.Keys.A)) {
                player.vx = Math.max(-Player.MAX_XV, player.vx - 2220 * dt);
            }
            if (Gdx.input.isKeyPressed(Input.Keys.D)) {
                player.vx = Math.min(Player.MAX_XV, player.vx + 2220 * dt);
            }
            if (Gdx.input.isKeyPressed(Input.Keys.W) && player.jump) {
                player.vy = 700;
            }
        }
        player.move(dt, dirt);
        mega.camera.followPlayer(player, dt);

        for (int i = 0; i < animal.size; i++) {
            Animal a = animal.get(i);
            if (!mega.rectInteraction(
                a.x, a.y, Animal.w, Animal.h,
                player.x, player.y, Player.w, Player.h
            )) continue;
            mega.setScreen(new TryAgainScreen(mega, this));
            return;
        }

        if (mega.rectInteraction(
            crossbowItem.x, crossbowItem.y, CrossbowItem.w, CrossbowItem.h,
            player.x, player.y, Player.w, Player.h
        )) crossbow = true;

        if (crossbow) {
            bow.move(dt);
            if (space != null) {
                if (space.justPressed()) {
                    Arrow a = bow.shot();
                    if (a != null) arrow = a;
                }
            } else
            if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
                Arrow a = bow.shot();
                if (a != null) arrow = a;
            }
        }

        if (arrow != null) {
            arrow.move(dt);
            for (int i = animal.size -1; i >= 0; i--) {
                Animal a = animal.get(i);
                if (!mega.rectInteraction(
                    a.x, a.y, Animal.w, Animal.h,
                    arrow.x, arrow.y, Arrow.w, Arrow.h
                )) continue;
                arrow = null;
                animal.removeIndex(i);
                break;
            }
        }
        if (arrow != null) if (Math.max(player.x, arrow.x) - Math.min(player.x, arrow.x) > 800) arrow = null;

        if (player.x >= 8300) mega.setScreen(new ThirdScreen(mega));
    }

    @Override
    public void render(float delta) {
        logic(Math.min(0.05f, delta));

        Viewport v = mega.viewport;
        SpriteBatch b = mega.batch;
        AssetManager a = mega.assets;
        ScreenUtils.clear(Color.BLACK);
        v.apply();
        b.setProjectionMatrix(v.getCamera().combined);
        b.begin();

        b.draw(a.get("sky.png", Texture.class), 0, 0, 1280, 720);
        mega.drawText(controls, "Use keys W A D to move \n\n go right");
        mega.drawText(warning, "Avoid this dangerous wild animal");
        if (!crossbow) mega.drawText(tutorial, "Take the crossbow, you will need it");
        else mega.drawText(tutorial2, "Now you can shoot arrows by pressing SPACE");
        mega.drawText(obstacle, "Oh no there are so many wild animals forward\n\nbut you can get rid of them using crossbow");
        mega.drawText(parkour, "parkour over the wall and go forward");
        mega.drawPlayer(player);
        mega.drawArrow(arrow);
        if (crossbow) mega.drawCrossbow(bow);
        if (!crossbow) mega.drawCrossbowItem(crossbowItem);
        for (int i = 0; i < dirt.size; i++) {
            mega.drawDirt(dirt.get(i));
        }
        for (int i = 0; i < grass.size; i++) {
            mega.drawGrass(grass.get(i));
        }
        for (int i = 0; i < animal.size; i++) {
            mega.drawAnimal(animal.get(i));
        }

        mega.drawButton(left, "left");
        mega.drawButton(right, "right");
        mega.drawButton(space, "space");
        mega.drawButton(jump, "jump");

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
