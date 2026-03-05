package Game.Engine.Actions;

import  Game.Engine.Game;
import Game.Engine.Player;

public class MoveAction extends Action {

    private final int dx;
    private final int dy;

    public MoveAction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    @Override
    public void execute(Game game) {
        Player player = game.getWorld().getPlayer();

        int newX = player.getX() + dx;
        int newY = player.getY() + dy;


        if (newX < 0 || newY < 0 ||
                newX >= game.getWorld().getWidth() ||
                newY >= game.getWorld().getHeight()) {
            return;
        }
        if(game.getWorld().getTileAt(newX,newY).getCollide()){
            return;
        }

        player.setCell(newX, newY);
    }
}
