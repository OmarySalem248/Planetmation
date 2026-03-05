package Game.Engine.World.Blueprints;

import Game.Engine.World.EnviObjects.EnviObject;

import java.awt.*;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;

public abstract class Blueprint {
    private HashMap<Point, Class<? extends EnviObject>> prints;
    private int dimx;
    private int dimy;
    public Blueprint(int dimx,int dimy) {
        this.dimx = dimx;
        this.dimy = dimy;
        this.prints = this.create();
    }

    public int getDimx() {
        return dimx;
    }

    public int getDimy() {
        return dimy;
    }
    public HashMap<Point, Class<? extends EnviObject>> getPrints(){
        return prints;
    }

    public HashMap<Point, Class<? extends EnviObject>> create(){
        HashMap<Point, Class<? extends EnviObject>> print = new HashMap<>();
        return print;
    }
}
