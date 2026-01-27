package Game.Engine.World.EnviObjects;

import Game.Engine.ItemStack;
import Game.Engine.Player;
import Game.Engine.World.World;

import java.awt.*;

public abstract class EnviObject {

    protected int health;

    private boolean interactable;
    protected int cellX, cellY;

    public EnviObject(int health) {
        this.health = health;
        this.interactable = true;
    }

    public abstract void interact(Player player, World world);

    public void setCellPosition(int x, int y) {
        cellX = x;
        cellY = y;
    }
    public void render(Graphics g, int x, int y, int width, int height) {
        g.setColor(Color.GRAY); // default placeholder
        g.fillRect(x, y, width, height);
    }

    public int getCellX() { return cellX; }
    public int getCellY() { return cellY; }

    public boolean isDead() { return health <= 0; }

    public void damage(int amount) { health -= amount; }

    public boolean isInteractable() {
        return this.interactable;
    }
}
