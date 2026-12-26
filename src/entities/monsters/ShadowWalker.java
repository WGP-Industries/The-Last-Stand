package entities.monsters;

import entities.Player;
import entities.Treasure;
import fx.DisappearFX;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import util.Animation;

// Fades out as it walks until an electric bullet reveals it
public class ShadowWalker extends Monster {

    private final DisappearFX disappearFX = new DisappearFX();
    private boolean permanentlyRevealed = false;

    public ShadowWalker(JPanel p, int xPos, int yPos, Player player, Treasure treasure) {
        super(p, xPos, yPos, player, treasure, 30);

        width = 45;
        height = 55;
        dx = (xPos < 0) ? 4 : -4;
        hp = 75;
        maxHp = hp;

        setWalkAnimations(
                Animation.fromFiles(true, "images/shadow_walker/shadow_walker_left_", 3, 100),
                Animation.fromFiles(true, "images/shadow_walker/shadow_walker_right_", 3, 100));

        disappearFX.setFullyInvisible(); // start invisible
    }

    @Override
    public void move() {
        if (isElectrocuted()) {
            permanentlyRevealed = true;
            disappearFX.reset();
        }

        if (!permanentlyRevealed)
            disappearFX.update();

        super.move();

        // status effects show it for as long as they last
        if (isBurning() || isFrozen())
            disappearFX.reset();
    }

    private void hide() {
        if (!permanentlyRevealed)
            disappearFX.setFullyInvisible();
    }

    @Override
    protected void collideWithPlayer() {
        hide();
        super.collideWithPlayer();
    }

    @Override
    public void collideWithTreasure() {
        if (touchesTreasure())
            hide();
        super.collideWithTreasure();
    }

    @Override
    protected void drawBody(Graphics2D g2) {
        g2.drawImage(disappearFX.applyToFrame(tintedFrame()), x, y, width, height, null);
    }

    @Override
    protected void drawHealthBar(Graphics2D g2) {
        if (disappearFX.getAlpha() > 0)
            super.drawHealthBar(g2);
    }

    @Override
    protected void playDeathSound() {
        soundManager.playClip("shadow_walker_die", false);
    }
}
