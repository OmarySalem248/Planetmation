package Game.Engine.World.EnviObjects;

import Game.ClickInteractable;
import Game.Engine.ItemStack;
import Game.Engine.ItemType;
import Game.Engine.Items.Stone;
import Game.Engine.World.World;
import Game.Engine.Player;

public class Rock extends EnviObject implements ClickInteractable  {

    public Rock() {
        super(3); // health
        this.collidable = true;
    }

    @Override
    public void interact(Player player, World world) {
        damage(1);
        if (isDead()) {
            player.getInventory().add(new ItemStack(ItemType.STONE, 1));
            world.removeObject(this);
        }
    }


    @Override
    public void onLeftClick(Player player, World world) {
        System.out.print("efdverds");
        this.interact(player,world);
    }
}

