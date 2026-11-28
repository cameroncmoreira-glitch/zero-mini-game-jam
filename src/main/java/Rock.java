import zero.Collisions;
import zero.Color;
import zero.GameApp;

public class Rock {

    public static final double RADIUS = 28;

    private double x;
    private double y;

    public Rock() {
        moveToRandomSpot();
    }

    public void moveToRandomSpot() {
        x = 60 + Math.random() * 680;
        y = 110 + Math.random() * 350;
    }

    // true if the bullet is touching this rock
    public boolean isHitBy(Bullet bullet) {
        return Collisions.circleHitsCircle(bullet.getX(), bullet.getY(), Bullet.RADIUS,
                                           x, y, RADIUS);
    }

    public void draw(GameApp app) {
        app.fill(Color.rgb(130, 110, 100));
        app.circle(x, y, RADIUS * 2);
        app.fill(Color.rgb(100, 85, 78));
        app.circle(x - 8, y - 6, 16);
        app.circle(x + 10, y + 9, 12);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}