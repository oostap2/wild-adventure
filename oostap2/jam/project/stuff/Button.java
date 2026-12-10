package oostap2.jam.project.stuff;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;

public class Button {
    public float x, y, w, h;
    private static final Vector2 touchPos = new Vector2(0, 0);
    Mega mega;

    public Button(Mega mega, float x, float y, float w, float h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.mega = mega;
    }

    public boolean justPressed() {
        if (!Gdx.input.justTouched()) return false;
        return checkTouch();
    }

    public boolean isPressed() {
        if (!Gdx.input.isTouched()) return false;
        return checkTouch();
    }

    private boolean checkTouch() {
        for (int i = 0; i < Gdx.input.getMaxPointers(); i++) {
            if (Gdx.input.isTouched(i)) {
                touchPos.set(Gdx.input.getX(i), Gdx.input.getY(i));
                mega.viewport.unproject(touchPos);

                if (touchPos.x > x && touchPos.x < x + w
                    && touchPos.y > y && touchPos.y < y + h) return true;
            }
        }
        return false;
    }
}
