package Game;

import Game.Engine.Player;
import Game.Engine.World.World;

public interface ClickInteractable {
    void onLeftClick(Player player, World world);
}
