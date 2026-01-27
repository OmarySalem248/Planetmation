package Game.Engine;

public class Player {

    private int x, y;
    private int range;
    private int vel;
    private Inventory inventory;
    public static final int SIZE = 5;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
        this.inventory = new Inventory();
        this.range = 5;
        this.vel = 2;
    }

    public void move(int dx, int dy) {
        x += this.vel*dx;
        y += this.vel*dy;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public Inventory getInventory() {
        return inventory;
    }

    public boolean isNearCell(int cellX, int cellY) {
        int xdis = this.getX() - cellX;
        int ydis = this.getY() -cellY;
        return  xdis <= this.range && ydis <= this.range;
    }

    public void setCell(int x, int i) {
        this.x = x;
        this.y = i;
    }
}
