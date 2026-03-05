package Game.Engine;

import Game.Engine.Actions.Action;
import Game.Engine.World.EnviObjects.EnviObject;
import Game.Engine.World.World;
import Game.Panels.GamePanel;
import Game.Windows.GameWindow;

import javax.swing.Timer;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Game {

    private final World world;
    private final Camera camera;

    public Game(int worldWidth, int worldHeight,
                int viewWidth, int viewHeight) {

        this.world = new World(worldWidth, worldHeight);
        this.camera = new Camera(viewWidth, viewHeight);
    }

    /**
     * Called once per tick/frame.
     * Updates engine state only (no rendering).
     */
    public void update() {
        camera.follow(
                world.getPlayer(),
                world.getWidth(),
                world.getHeight()
        );
        camera.centerOn(world.getPlayer().getX(), world.getPlayer().getY());

    }

    /**
     * Called by the UI when the user clicks a cell.
     * Coordinates are already in WORLD CELL SPACE.
     */
    public void clickAtCell(int x, int y) {
        world.clickTile(x, y);
    }

    public void performAction(Action action) {
        action.execute(this);
    }
    public World getWorld() {
        return world;
    }

    public Camera getCamera() {
        return camera;
    }

}


