package entities.monsters;

import entities.Player;
import entities.Treasure;
import entities.bullets.Bullet;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;
import util.Animation;

// Walks to a spot near the treasure and holds it behind a shield
public class ShieldGuardian extends Monster {

    private static final int STOP_DISTANCE = 250;
    private static final int SPEED = 2;

    private final Shield shield = new Shield();
    private boolean reachedStop = false;
    private int stopX = -1;

    public ShieldGuardian(JPanel p, int xPos, int yPos, Player player, Treasure treasure) {
        super(p, xPos, yPos, player, treasure, 50);

        width = 70;
        height = 80;
        hp = 300;
        maxHp = hp;
        dx = (xPos < 0) ? SPEED : -SPEED;
        facingLeft = (dx < 0);

        setWalkAnimations(
                Animation.fromFiles(true, "images/shield_guardian/shield_guardian_left_walk_", 3, 150),
                Animation.fromFiles(true, "images/shield_guardian/shield_guardian_right_walk_", 3, 150));
    }

    private void initStopX() {
        if (stopX == -1) {
            int tx = (int) treasure.getBoundingRectangle().getCenterX();
            stopX = (dx > 0) ? tx - STOP_DISTANCE : tx + STOP_DISTANCE;
        }
    }

    @Override
    protected void step() {
        initStopX();

        if (!reachedStop) {
            x += dx;
            facingLeft = (dx < 0);
            updateWalkAnimation();

            if ((dx > 0 && x >= stopX) || (dx < 0 && x <= stopX)) {
                x = stopX;
                dx = 0;
                reachedStop = true;
            }
        }

        applyGravityAndPlatforms();
        tickAI();
        shield.update(x, y, width, facingLeft);
        handleCollisions();
    }

    @Override
    public boolean blocks(Bullet bullet, Rectangle2D path) {
        return shield.blocks(bullet, path);
    }

    // has no death animation so it goes straight away
    @Override
    protected void die() {
        super.die();
        readyToRemove = true;
    }

    @Override
    public void respawn() {
        super.respawn();

        reachedStop = false;
        stopX = -1;
        dx = scaledSpeed((dx < 0) ? -SPEED : SPEED);
    }

    @Override
    protected void drawExtras(Graphics2D g2) {
        shield.draw(g2);
    }

    @Override
    protected void playDeathSound() {
        soundManager.playClip("shield_guardian_die", false);
    }
}
