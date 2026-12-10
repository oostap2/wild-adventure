package oostap2.jam.project.stuff;

import com.badlogic.gdx.utils.Array;

public class Player {
    public static final float MAX_XV = 1500, GRAVITY = -1000;
    Mega mega;
    public float x, y, vx, vy;
    public boolean jump;
    public int dir;
    public static final float w = 30, h = 60;

    public Player(Mega mega, float x, float y) {
        this.mega = mega;
        this.x = x;
        this.y = y;
        vx = 0; vy = 0;
        jump = false;
        dir = 1;
    }

    public void move(float dt, Array<Dirt> dirt) {
        x += vx * dt;
        resolveCollisionsX(dirt);
        vy += GRAVITY * dt;
        y += vy * dt;
        resolveCollisionsY(dirt);
        vx = (float)(vx * Math.pow(0.001f, dt));
    }

    private void resolveCollisionsY(Array<Dirt> dirt) {
        jump = false;
        for (int i = 0; i < dirt.size; i++) {
            Dirt d = dirt.get(i);
            if (mega.rectInteraction(x, y, w, h, d.x, d.y, Dirt.w, Dirt.h)) {
                if (vy <= 0) {
                    y = d.y + Dirt.h;
                    jump = true;
                } else {
                    y = d.y - h;
                }
                vy = 0;
            }
        }
    }

    private void resolveCollisionsX(Array<Dirt> dirt) {
        if (vx == 0) return;

        for (int i = 0; i < dirt.size; i++) {
            Dirt d = dirt.get(i);
            if (mega.rectInteraction(x, y, w, h, d.x, d.y, Dirt.w, Dirt.h)) {
                if (vx > 0) x = d.x - w;
                else x = d.x + Dirt.w;
            }
        }
    }
}
