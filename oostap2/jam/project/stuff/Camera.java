package oostap2.jam.project.stuff;

public class Camera {
    public float x, y, offsetX, offsetY;

    public Camera() {
        x = 0;
        y = 0;
        offsetX = 1280 * 0.5f;
        offsetY = 720 * 0.5f;
    }

    public void set(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void followPlayer(Player player, float dt) {
        x += (player.x + Player.w * 0.5f - x) * 10.0f * dt;
        y += (player.y + Player.h * 0.5f - y) * 10.0f * dt;

        x = clamp(x, offsetX, 99999 - offsetX);
        y = clamp(y, offsetY, 99999 - offsetY);
    }

    private static float clamp(float value, float min, float max) {
        if (min > value) return min;
        return Math.min(max, value);
    }
}
