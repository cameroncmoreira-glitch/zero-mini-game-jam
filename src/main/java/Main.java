import zero.Color;
import zero.GameApp;
import zero.Key;

public class Main extends GameApp {

    private boolean playing = false;
    private int score = 0;

    private Player player = new Player();
    private Rock rock = new Rock();
    private Bullet bullet = null;

    public void settings() {
        size(800, 500);
        title("Space Shooter");
    }

    private boolean mouseIn(double x, double y, double w, double h) {
        return mouseX() > x && mouseX() < x + w && mouseY() > y && mouseY() < y + h;
    }

    private void drawButton(String label, double x, double y, double w, double h) {
        fill(Color.rgb(40, 90, 130));
        rect(x, y, w, h);
        fill(Color.rgb(255, 255, 255));
        textSize(h * 0.5);
        textCentered(label, x + w / 2, y + h * 0.7);
    }

    private void startGame() {
        playing = true;
        score = 0;
        bullet = null;
        player.reset();
        rock.moveToRandomSpot();
    }

    public void update(double seconds) {
        if (playing) {
            updateGame(seconds);
        } else {
            updateTitle();
        }
    }

    private void updateTitle() {
        boolean clickedStart = mousePressed() && mouseIn(300, 280, 200, 60);
        if (clickedStart || keyPressed(Key.ENTER)) {
            startGame();
        }
    }

    private void updateGame(double seconds) {
        boolean clickedMenu = mousePressed() && mouseIn(690, 10, 100, 36);
        if (clickedMenu || keyPressed(Key.ESCAPE)) {
            playing = false;
            return;
        }

        player.update(this, seconds);
        shootIfWanted();
        updateBullet(seconds);
    }

    private void shootIfWanted() {
        boolean wantsToShoot = keyDown(Key.SPACE) || mouseDown();
        boolean overMenuButton = mouseIn(690, 10, 100, 36);
        if (wantsToShoot && bullet == null && !overMenuButton) {
            bullet = player.shoot(this);
        }
    }

    private void updateBullet(double seconds) {
        if (bullet == null) {
            return;
        }

        bullet.update(seconds);

        if (rock.isHitBy(bullet)) {
            score = score + 1;
            rock.moveToRandomSpot();
            bullet = null;
        } else if (bullet.isOffScreen()) {
            bullet = null;
        }
    }

    public void draw() {
        background(Color.rgb(10, 10, 30));
        if (playing) {
            drawGame();
        } else {
            drawTitle();
        }
    }

    private void drawTitle() {
        fill(Color.rgb(255, 255, 255));
        textSize(48);
        textCentered("SPACE SHOOTER", 400, 160);
        textSize(20);
        textCentered("WASD to move, mouse to aim, SPACE or click to shoot", 400, 220);
        drawButton("START", 300, 280, 200, 60);
    }

    private void drawGame() {
        rock.draw(this);
        if (bullet != null) {
            bullet.draw(this);
        }
        player.draw(this);

        fill(Color.rgb(255, 255, 255));
        textSize(26);
        text("Score: " + score, 15, 36);
        drawButton("MENU", 690, 10, 100, 36);
    }

    public static void main(String[] args) {
        launch(args);
    }
}