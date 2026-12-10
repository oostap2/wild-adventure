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

public class ThirdScreen implements Screen {
    public Mega mega;
    Player player;
    Array<Dirt> dirt;
    Array<Grass> grass;
    Array<Animal> animal;
    Array<Catapult> catapults;
    CrossbowItem crossbowItem;
    boolean crossbow;
    Crossbow bow;
    Text controls, warning, tutorial, tutorial2, obstacle;
    Arrow arrow;
    Boulder boulder;
    Button left, right, space, jump;

    public ThirdScreen(Mega mega) {
        this.mega = mega;
    }

    @Override
    public void show() {
        addButtons();
        player = new Player(mega, 90, 420);
        addDirt();
        addGrass();
        addCatapults();
        animal = null;
        addAnimal();
        controls = new Text(200, 400);
        warning = new Text(1600, 450);
        tutorial = new Text(2400, 280);
        tutorial2 = new Text(2400, 390);
        obstacle = new Text(3300, 400);
        crossbowItem = new CrossbowItem(mega, 71, 2.5f);
        crossbowItem.toGrind();
        crossbow = false;
        bow = new Crossbow(player);
        arrow = null;
        boulder = null;
        mega.camera.set(700,4300);
    }

    private void addButtons() {
        if (!mega.isAndroid) return;
        left = new Button(mega, 5, 5, 200, 80);
        right = new Button(mega, 210, 5, 220, 80);
        jump = new Button(mega, 1280 - 5 - 200, 5, 200, 80);
        space = new Button(mega, 1280 * 0.5f, 5, 220, 70);
    }

    private void addCatapults() {
        if (catapults != null) return;
        catapults = new Array<>();
        for (int x = 6; x < 64; x+=20) {
            Catapult c = new Catapult(mega, x, 2);
            c.toGrind();
//            System.out.println(c.x + " " + c.y);
            catapults.add(c);
        }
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

        for (int i = 0; i < 11; i++) {
            animal.add(
                new Animal(mega, 13+ i*0.8f, 2)
            );
        }
        for (int i = 0; i < 11; i++) {
            animal.add(
                new Animal(mega, 33+ i*0.8f, 2)
            );
        }
        for (int i = 0; i < 11; i++) {
            animal.add(
                new Animal(mega, 53+ i*0.8f, 2)
            );
        }

        for (int i = 0; i < 11; i++) {
            animal.add(
                new Animal(mega, 83+ i*2.8f, 2)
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

        catapultAndCrossbow(dt);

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

        if (boulder != null) {
            boulder.move(dt);
            for (int i = animal.size -1; i >= 0; i--) {
                Animal a = animal.get(i);
                if (!mega.rectInteraction(
                    a.x, a.y, Animal.w, Animal.h,
                    boulder.x, boulder.y, Boulder.w, Boulder.h
                )) continue;
                animal.removeIndex(i);
            }
        }
        if (boulder != null) if (boulder.y < Boulder.h) boulder = null;

        if (player.x >= 7300) mega.setScreen(new FinalScreen(mega));
    }

    private void catapultAndCrossbow(float dt) {
        for (int i = 0; i < catapults.size; i++) {
            Catapult catapult = catapults.get(i);
            catapult.move(dt);
            if (space != null) {
                if (space.justPressed() &&
                    mega.rectInteraction(
                        player.x, player.y, Player.w, Player.h,
                        catapult.x, catapult.y, Catapult.w, Catapult.h
                    )
                ) {
                    Boulder b = catapult.shot();
                    if (b != null) {
                        boulder = b;
                        return;
                    }
                }
            } else
            if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) &&
            mega.rectInteraction(
                player.x, player.y, Player.w, Player.h,
                catapult.x, catapult.y, Catapult.w, Catapult.h
            )
            ) {
                Boulder b = catapult.shot();
                if (b != null) {
                    boulder = b;
                    return;
                }
            }
        }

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
        mega.drawText(controls, "Level 2\n\npress SPACE when you touch catapult to throw a boulder");
        mega.drawPlayer(player);
        mega.drawArrow(arrow);
        mega.drawBoulder(boulder);
        if (crossbow) mega.drawCrossbow(bow);
        if (!crossbow) mega.drawCrossbowItem(crossbowItem);
        for (int i = 0; i < dirt.size; i++) {
            mega.drawDirt(dirt.get(i));
        }
        for (int i = 0; i < catapults.size; i++) {
            mega.drawCatapult(catapults.get(i));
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
