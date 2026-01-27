package Game.Panels;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.util.List;

import Game.Engine.*;
import Game.Engine.World.EnviObjects.EnviObject;
import Game.Engine.World.EnviObjects.Rock;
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

        // Draw objects
        for (int x = 0; x < game.getWorld().getWidth(); x++) {
            for (int y = 0; y < game.getWorld().getHeight(); y++) {
                for (EnviObject obj : game.getWorld().getObjectsAt(x, y)) {
                    obj.render(g, x * cellSize, y * cellSize, cellSize, cellSize);
                }
            }
        }

        // Draw player
        Player p = game.getWorld().getPlayer();
        g.setColor(Color.BLUE);
        g.fillRect(p.getX() * cellSize, p.getY() * cellSize, cellSize, cellSize);
    }




}

