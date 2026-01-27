package Game.Engine.World;

import Game.Engine.Player;
import Game.Engine.World.EnviObjects.EnviObject;
import Game.Engine.World.EnviObjects.Rock;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import java.util.ArrayList;
import java.util.List;

public class World {
    private int width, height;
    private List<EnviObject>[][] cells;
    private Player player;

    @SuppressWarnings("unchecked")
    public World(int width, int height) {
        this.width = width;
        this.height = height;
        cells = new ArrayList[width][height];
        for (int x = 0; x < width; x++)
            for (int y = 0; y < height; y++)
                cells[x][y] = new ArrayList<>();
        player = new Player(0, 0);
        this.addObject(new Rock(), 5, 5);
        this.addObject(new Rock(), 6, 5);
        this.addObject(new Rock(), 7, 7);
    }

    public Player getPlayer() { return player; }

    public void addObject(EnviObject obj, int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            cells[x][y].add(obj);
            obj.setCellPosition(x, y);
        }
    }

    public List<EnviObject> getObjectsAt(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height)
            return cells[x][y];
        return new ArrayList<>();
    }

    public void removeObject(EnviObject obj) {
        int x = obj.getCellX();
        int y = obj.getCellY();
        if (x >= 0 && x < width && y >= 0 && y < height)
            cells[x][y].remove(obj);
    }

    public void interactAtCell(int x, int y) {
        for (EnviObject obj : getObjectsAt(x, y)) {
            obj.interact(player, this); // polymorphic
        }
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }
}

