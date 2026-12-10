package oostap2.jam.project.stuff;

public abstract class GrindObject {
    Mega mega;
    public float x, y;
    public static final float w = 60, h = 60;

    public GrindObject(Mega mega, float x, float y) {
        this.mega = mega;
        this.x = x;
        this.y = y;
    }

    public void toGrind() {
        x *= w;
        y *= h;
    }
}
