package Game.Engine.World;

import Game.Engine.Player;
import Game.Engine.World.Blueprints.Blueprint;
import Game.Engine.World.Blueprints.StarterBasePrints;
import Game.Engine.World.EnviObjects.EnviObject;
import Game.Engine.World.EnviObjects.Rock;
import Game.Engine.World.EnviObjects.Wall;

import java.awt.*;
import java.util.ArrayList;

public class World {
    private int width, height;
    private Tile[][] cells;
    private Player player;

    @SuppressWarnings("unchecked")
    public World(int width, int height) {
        this.width = width;
        this.height = height;
        cells = new Tile[width][height];
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                cells[x][y] = new Tile();
            }
            player = new Player(0, 0);
        }
        this.addObject(new Rock(), 5, 5);
        this.addObject(new Rock(), 6, 5);
        this.addObject(new Rock(), 7, 7);
        this.generateStructure(8,0,new StarterBasePrints());
    }

    public Player getPlayer() { return player; }
    public void generateStructure(int startx, int starty, Blueprint blueprint){
        for (var entry : blueprint.getPrints().entrySet()) {
            Point p = entry.getKey();
            Class<? extends EnviObject> clazz = entry.getValue();

            try {
                EnviObject obj = clazz.getDeclaredConstructor().newInstance();
                this.addObject(obj,p.x+startx,p.y+starty);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
    public void addObject(EnviObject obj, int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            cells[x][y].add(obj);
            obj.setCellPosition(x, y);
        }
    }

    public Tile getTileAt(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height)
            return cells[x][y];
        return new Tile();
    }

    public void removeObject(EnviObject obj) {
        int x = obj.getCellX();
        int y = obj.getCellY();
        if (x >= 0 && x < width && y >= 0 && y < height)
            cells[x][y].remove(obj);
    }

    public void interactAtCell(int x, int y) {
        getTileAt(x,y).onLeftClick(player,this);
    }
    public void handleLeftClick(int tileX, int tileY) {
        System.out.print(tileX+"/");
        System.out.print(tileY);
        if (!inBounds(tileX, tileY)) return;

        cells[tileX][tileY].onLeftClick(player, this);
    }
    public void clickTile(int x, int y) {
        System.out.print("T");
        System.out.print(x+":");
        System.out.print(y);
        if (!inBounds(x, y)) return;
        System.out.print("G");
        cells[x][y].onLeftClick(player, this);
    }


    public boolean inBounds(int x, int y) {
        return x >= 0 && y >= 0 &&
                x < cells.length &&
                y < cells[0].length;
    }



    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }
    public ArrayList<Tile> getSurroundingTiles(int x, int y){
        ArrayList<Tile> tiles = new ArrayList<Tile>();

        for(int xcord = x-1; xcord < x+1; x++){
            for(int ycord = y-1; ycord < y+1; y++){
                if(!(xcord==x) && !(ycord == y)) {
                    tiles.add(getTileAt(xcord, ycord));
                }
            }
        }


        return tiles;
    }
}

