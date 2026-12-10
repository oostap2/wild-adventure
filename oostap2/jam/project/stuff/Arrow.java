package oostap2.jam.project.stuff;

public class Arrow {
    public float x, y, vx;
    public static final float w = 5 * 12, h = 5;

    public Arrow(float x, float y, float vx) {
        this.x = x;
        this.y = y;
        this.vx = vx;
    }

    public void set(float x, float y, float vx) {
        this.x = x;
        this.y = y;
        this.vx = vx;
    }

    public void move(float dt) {
        x += vx * dt;
//        Gdx.app.log("ad", " x"+x+" y"+y+" vx"+vx);
    }
}
