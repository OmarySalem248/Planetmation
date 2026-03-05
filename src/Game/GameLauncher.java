package Game;
import Game.Panels.GamePanel;
import Game.Engine.Game;
import javax.swing.JFrame;
import javax.swing.Timer;

public class GameLauncher {

    public static void main(String[] args) {

        Game game = new Game(
                40, 40,   // world size (cells)
                20, 15    // view size (cells)
        );


        GamePanel panel = new GamePanel(game);

        JFrame frame = new JFrame("PlanetMation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.add(panel);
        InputHandler input = new InputHandler(game);
        frame.addKeyListener(input);
        frame.addMouseListener(input);
        frame.setVisible(true);

        // game loop
        Timer timer = new Timer(50, e -> {
            game.update();
            panel.repaint();
        });
        timer.start();
    }
}
