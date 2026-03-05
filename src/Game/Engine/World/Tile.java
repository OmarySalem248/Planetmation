package Game.Engine.World;

import Game.ClickInteractable;
import Game.Engine.Player;
import Game.Engine.World.EnviObjects.EnviObject;

import java.util.ArrayList;
import java.util.List;

public class Tile implements ClickInteractable {
    private List<EnviObject> objects;
    private int collidablecount;
    public Tile(){
        this.objects = new ArrayList<>();
        this.collidablecount =0;
    }

    public void add(EnviObject obj) {
        objects.add(obj);
        if(obj.getCollidable()){
            collidablecount ++;
        }
    }

    public void remove(EnviObject obj) {
        objects.remove(obj);
        if(obj.getCollidable()){
            collidablecount --;
        }
    }

    public boolean getCollide(){
        return  collidablecount >0;
    }
    public List<EnviObject> getObjects() {
        return objects;
    }

    @Override
    public void onLeftClick(Player player, World world) {
        System.out.print("Hi");
        System.out.print(this.collidablecount);
        for(EnviObject obj: objects ){
            System.out.print(obj);
            obj.onLeftClick(player,world);
            break;
        }
        
    }
}
