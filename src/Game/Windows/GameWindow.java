package Game.Windows;

import Game.Panels.GamePanel;

import javax.swing.JFrame;

import javax.swing.JFrame;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import Game.InputHandler;

import Game.Engine.Game;

public class GameWindow {

    private JFrame frame;
    private GamePanel panel;

    public GameWindow(Game game) {
        panel = new GamePanel(game);

        frame = new JFrame("PlanetMation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setResizable(false);
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);





    }

    public GamePanel getPanel() {
        return panel;
    }
}

