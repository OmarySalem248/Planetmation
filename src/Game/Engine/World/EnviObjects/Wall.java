package Game.Engine.World.EnviObjects;

import Game.Engine.Player;
import Game.Engine.World.World;

import java.awt.*;

public class Wall extends EnviObject{
    public Wall() {
        super(100);
        this.collidable = true;
    }
    @Override
    public void render(Graphics g, int x, int y, int width, int height) {
        g.setColor(Color.DARK_GRAY);
        g.fillRect(x, y, width, height);
    }

    @Override
    public void interact(Player player, World world) {

    }
}
