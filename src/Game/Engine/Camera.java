package Game.Engine;

public class Camera {
    private int camX, camY;
    private int viewWidth, viewHeight;

    public Camera(int viewWidth, int viewHeight) {
        this.viewWidth = viewWidth;
        this.viewHeight = viewHeight;
    }

    public void follow(Player player, int worldWidth, int worldHeight) {
        camX = player.getX() - viewWidth / 2;
        camY = player.getY() - viewHeight / 2;

        camX = Math.max(0, Math.min(camX, worldWidth - viewWidth));
        camY = Math.max(0, Math.min(camY, worldHeight - viewHeight));
    }

    public int getCamX() { return camX; }
    public int getCamY() { return camY; }
    public int getViewWidth() { return viewWidth; }
    public int getViewHeight() { return viewHeight; }
}



