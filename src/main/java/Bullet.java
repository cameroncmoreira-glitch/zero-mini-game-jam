import zero.Color;
import zero.GameApp;

public class Bullet {

    public static final double RADIUS = 5;

    private double x;
    private double y;
    private double speedX;
    private double speedY;

    public Bullet(double x, double y, double angle) {
        this.x = x;
        this.y = y;
        this.speedX = Math.cos(angle) * 700;
        this.speedY = Math.sin(angle) * 700;
    }

    public void update(double seconds) {
        x = x + speedX * seconds;
        y = y + speedY * seconds;
    }

    public boolean isOffScreen() {
        return x < 0 || x > 800 || y < 0 || y > 500;
    }

    public void draw(GameApp app) {
        app.fill(Color.rgb(90, 220, 255));
        app.circle(x, y, RADIUS * 2);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}