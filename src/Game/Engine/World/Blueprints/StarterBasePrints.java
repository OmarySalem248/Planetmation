package Game.Engine.World.Blueprints;

import Game.Engine.World.EnviObjects.EnviObject;
import Game.Engine.World.EnviObjects.Wall;

import java.awt.*;
import java.util.HashMap;

public class StarterBasePrints extends Blueprint{
    public StarterBasePrints() {
        super(10, 10);
    }
    @Override
    public HashMap<Point, Class<? extends EnviObject>>create() {
        HashMap<Point, Class<? extends EnviObject>>print = new HashMap<>();

        int w = this.getDimx();
        int h = this.getDimy();


        int entranceStart = (w / 2) - 1;
        int entranceEnd   = (w / 2);

        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {

                boolean isEdge =
                        x == 0 || x == w - 1 ||
                                y == 0 || y == h - 1;

                if (isEdge) {
                    if (y == h - 1 && x >= entranceStart && x <= entranceEnd) {
                        continue;
                    }
                    print.put(new Point(x, y), Wall.class);
                }
            }
        }

        return print;
    }
}
