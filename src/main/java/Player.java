import zero.Color;
import zero.GameApp;
import zero.Key;

public class Player {

    private double x = 400;
    private double y = 280;

    public void update(GameApp app, double seconds) {
        if (app.keyDown(Key.W)) {
            y = y - 250 * seconds;
        }
        if (app.keyDown(Key.S)) {
            y = y + 250 * seconds;
        }
        if (app.keyDown(Key.A)) {
            x = x - 250 * seconds;
        }
        if (app.keyDown(Key.D)) {
            x = x + 250 * seconds;
        }

        x = Math.max(20, Math.min(780, x));
        y = Math.max(70, Math.min(480, y));
    }

    public double getAimAngle(GameApp app) {
        return Math.atan2(app.mouseY() - y, app.mouseX() - x);
    }

    public Bullet shoot(GameApp app) {
        return new Bullet(x, y, getAimAngle(app));
    }

    public void reset() {
        x = 400;
        y = 280;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void draw(GameApp app) {
        double angle = getAimAngle(app);

        // the gun, pointing at the mouse
        app.stroke(Color.rgb(90, 220, 255));
        app.strokeWidth(6);
        app.line(x, y, x + Math.cos(angle) * 34, y + Math.sin(angle) * 34);

        // the body
        app.fill(Color.rgb(230, 230, 255));
        app.circle(x, y, 36);
    }
}