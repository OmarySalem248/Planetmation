package Game.Engine.World.EnviObjects;

import Game.Engine.ItemStack;
import Game.Engine.ItemType;
import Game.Engine.World.World;
import Game.Engine.Player;

import java.awt.Color;
import java.awt.Graphics;

public class Rock extends EnviObject {

    public Rock() {
        super(3); // health
    }

    @Override
    public void interact(Player player, World world) {
        damage(1);
        if (isDead()) {
            player.getInventory().add(new ItemStack(ItemType.ROCK, 1));
            world.removeObject(this);
        }
    }
}

