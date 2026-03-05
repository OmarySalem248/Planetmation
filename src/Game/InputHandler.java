package Game;
import Game.Engine.Actions.Action;
import Game.Engine.Actions.MoveAction;
import Game.Engine.Game;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class InputHandler implements KeyListener, MouseListener {

    private final Game game;

    public InputHandler(Game game) {
        this.game = game;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        Action action = null;

        switch (e.getKeyCode()) {
            case KeyEvent.VK_W -> action = new MoveAction(0, -1);
            case KeyEvent.VK_S -> action = new MoveAction(0, 1);
            case KeyEvent.VK_A -> action = new MoveAction(-1, 0);
            case KeyEvent.VK_D -> action = new MoveAction(1, 0);
        }

        if (action != null) {
            game.performAction(action);
        }
    }


    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (e.getButton() != MouseEvent.BUTTON1) return;

        int tileSize = 20;

        // Screen → tile in viewport
        int screenTileX = e.getX() / tileSize;
        int screenTileY = e.getY() / tileSize;

        // Viewport tile → world tile (camera offset)
        int worldX = game.getCamera().getX() + screenTileX;
        int worldY = game.getCamera().getY() + screenTileY-1;

        // Bounds safety
        if (!game.getWorld().inBounds(worldX, worldY)) {
            System.out.println("Click OOB: " + worldX + "," + worldY);
            return;
        }

        // Debug (keep while testing)
        System.out.println("Click screen tile: " + screenTileX + "," + screenTileY);
        System.out.println("Click world tile: " + worldX + "," + worldY);

        game.clickAtCell(worldX, worldY);
    }



    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

}
