package Game;
import Game.Engine.Actions.Action;
import Game.Engine.Actions.MoveAction;
import Game.Engine.Game;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class InputHandler implements KeyListener {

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
}
