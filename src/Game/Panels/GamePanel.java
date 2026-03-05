package Game.Panels;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.util.List;

import Game.Engine.*;
import Game.Engine.World.EnviObjects.EnviObject;
import Game.Engine.World.EnviObjects.Rock;
import Game.Engine.World.Tile;
import Game.Engine.World.World;

public class GamePanel extends JPanel {

    private Game game;

    public GamePanel(Game game) {
        this.game = game;

        setBackground(Color.YELLOW);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int cellSize = 20;

        World world = game.getWorld();
        Camera cam = game.getCamera();

        int camX = cam.getX();
        int camY = cam.getY();

        int viewW = cam.getViewWidth();
        int viewH = cam.getViewHeight();

        // Draw visible tiles only
        for (int sx = 0; sx < viewW; sx++) {
            for (int sy = 0; sy < viewH; sy++) {

                int wx = camX + sx;
                int wy = camY + sy;

                if (!world.inBounds(wx, wy)) continue;

                Tile tile = world.getTileAt(wx, wy);

                for (EnviObject obj : tile.getObjects()) {
                    obj.render(
                            g,
                            sx * cellSize,
                            sy * cellSize,
                            cellSize,
                            cellSize
                    );
                }
            }
        }


        Player p = world.getPlayer();

        int screenPX = (p.getX() - camX) * cellSize;
        int screenPY = (p.getY() - camY) * cellSize;

        g.setColor(Color.BLUE);
        g.fillRect(screenPX, screenPY, cellSize, cellSize);
    }




}

