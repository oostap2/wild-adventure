package oostap2.jam.project.stuff;

public class Boulder {

    public static final float w = 35, h = 35;
    public float x, y, vx, vy;

    public Boulder(float x, float y) {
        this.x = x;
        this.y = y;
        vy = 900;
        vx = 500;
    }

    public void move(float dt) {
        x += vx * dt;
        vy += Player.GRAVITY * dt;
        y += vy * dt;
        vx = (float)(vx * Math.pow(0.6f, dt));
    }
}
