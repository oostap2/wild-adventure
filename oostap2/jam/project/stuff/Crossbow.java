package oostap2.jam.project.stuff;

public class Crossbow {
    public Player player;
    float recharge;
    public int dir;

    public Crossbow(Player player) {
        this.player = player;
        recharge = 1;
        dir = 1;
    }

    public void move(float dt) {
        if (recharge >= 0) recharge -= dt;
    }

    public Arrow shot() {
        if (recharge >= 0) return null;
        recharge = 1;

        return new Arrow(player.x, player.y + 21, dir * 2000);
    }
}
