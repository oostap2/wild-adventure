package oostap2.jam.project.stuff;

public class Catapult {
    public float recharge;
    public float x; public float y;
    public static float w = 150, h = 150;

    public Catapult(Mega mega, float x, float y) {
        recharge = 0;
        this.x = x;
        this.y = y;
    }

    public void move(float dt) {
        if (recharge <= 0) return;
        recharge -= dt * 0.5f;
    }

    public Boulder shot() {
        if (recharge > 0) return null;
        recharge = 1;

        return new Boulder(x + w * 0.5f, y + 21);
    }

    public void toGrind() {
        x *= GrindObject.w;
        y *= GrindObject.h;
    }
}
