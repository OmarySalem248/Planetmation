package Game.Engine.World.EnviObjects;

import Game.ClickInteractable;
import Game.Engine.ItemStack;
import Game.Engine.Player;
import Game.Engine.World.World;

import java.awt.*;

public abstract class EnviObject implements ClickInteractable {

    protected int health;

    private boolean interactable;
    protected int cellX, cellY;
    protected boolean collidable;

    public EnviObject(int health) {
        this.health = health;
        this.interactable = true;
        this.collidable = false;
    }

    public abstract void interact(Player player, World world);

    public void setCellPosition(int x, int y) {
        cellX = x;
        cellY = y;
    }
    public void render(Graphics g, int x, int y, int width, int height) {
        g.setColor(Color.GRAY);
        g.fillRect(x, y, width, height);
    }
    public boolean getCollidable(){
        return collidable;
    }

    public int getCellX() { return cellX; }
    public int getCellY() { return cellY; }

    public boolean isDead() { return health <= 0; }

    public void damage(int amount) { health -= amount; }


    @Override
    public void onLeftClick(Player player, World world) {
        this.interact(player,world);
    }
}
