package Game.Engine;

public class Camera {

    private int x;
    private int y;
    private int viewWidth;
    private int viewHeight;

    public Camera(int viewWidth, int viewHeight) {
        this.viewWidth = viewWidth;
        this.viewHeight = viewHeight;
    }

    public void follow(Player p, int worldW, int worldH) {
        x = p.getX() - viewWidth / 2;
        y = p.getY() - viewHeight / 2;

        if (x < 0) x = 0;
        if (y < 0) y = 0;
        if (x > worldW - viewWidth) x = worldW - viewWidth;
        if (y > worldH - viewHeight) y = worldH - viewHeight;
    }


    // 👇 THESE are the functions you asked about

    public int getWorldX(int screenTileX) {
        return x + screenTileX;
    }

    public int getWorldY(int screenTileY) {
        return y + screenTileY;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public int getViewWidth() {
        return this.viewWidth;
    }

    public int getViewHeight() {
        return  this.viewHeight;
    }

    public void centerOn(int worldX, int worldY) {
        x = worldX - viewWidth / 2;
        y = worldY - viewHeight / 2;
    }


}



