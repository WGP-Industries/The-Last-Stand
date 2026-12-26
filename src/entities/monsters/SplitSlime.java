package entities.monsters;

import entities.Player;
import entities.Treasure;
import entities.bullets.Bullet;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;
import util.Animation;
import util.ImageManager;
import world.WorldConfig;

// Splits into three mini slimes when killed, unless the split is prevented
public class SplitSlime extends Monster {

    protected enum Phase {
        WALKING, DYING, SPLITTING, DEAD
    }

    protected Phase phase = Phase.WALKING;

    private final Animation splitAnimation = new Animation(false);
    private final List<MiniSlime> miniSlimes = new ArrayList<>();
    private boolean splitPrevented = false;
    private boolean minisReleased = false;

    public SplitSlime(JPanel p, int xPos, int yPos, Player player, Treasure treasure) {
        super(p, xPos, yPos, player, treasure, 20);

        width = 80;
        height = 70;
        hp = 100;
        maxHp = hp;
        dx = (xPos < 0) ? 3 : -3;
        facingLeft = (dx < 0);

        setWalkAnimations(
                Animation.fromFiles(true, "images/split_slime/split_slime_left_walk_", 8, 100),
                Animation.fromFiles(true, "images/split_slime/split_slime_right_walk_", 8, 100));
        deathLeftAnimation = Animation.fromFiles(false, "images/split_slime/split_slime_death_", 7, 100);
        deathRightAnimation = Animation.fromFiles(false, "images/split_slime/split_slime_death_", 7, 100);

        for (int i = 1; i <= 2; i++)
            splitAnimation.addFrame(ImageManager.loadImage("images/split_slime/split_slime_split_" + i + ".png"), 150);
    }

    @Override
    public void move() {
        if (!panel.isVisible())
            return;

        applyStatusEffects();

        switch (phase) {
            case WALKING -> step();
            case DYING -> {
                Animation anim = getDeathAnimation();
                anim.update();
                if (!anim.isStillActive())
                    onDeathAnimationFinished();
            }
            case SPLITTING -> {
                splitAnimation.update();
                if (!splitAnimation.isStillActive())
                    remove();
            }
            case DEAD -> {
            }
        }
    }

    @Override
    protected void step() {
        x += dx;
        if (dx != 0)
            facingLeft = (dx < 0);
        if (!isFrozen())
            updateWalkAnimation();

        applyGravityAndPlatforms();
        tickAI();

        if (sharedMonsterList != null)
            collideWithMonster(sharedMonsterList);

        if (handleCollisions())
            return;

        if (x < -100 || x > WorldConfig.WORLD_W + 100)
            respawn();
    }

    protected void onDeathAnimationFinished() {
        if (splitPrevented) {
            remove();
            return;
        }
        phase = Phase.SPLITTING;
        splitAnimation.start();
        spawnMiniSlimes();
    }

    protected void remove() {
        phase = Phase.DEAD;
        readyToRemove = true;
    }

    private void spawnMiniSlimes() {
        final int spacing = 50;
        final int miniHeight = 35;

        int spawnDir = (dx < 0) ? -1 : 1;
        int spawnY = y + (height - miniHeight);

        for (int i = -1; i <= 1; i++) {
            MiniSlime mini = new MiniSlime(panel, x + i * spawnDir * spacing, spawnY, player, treasure, dx);
            mini.inheritDifficulty(this);
            mini.setSolidObjectManager(solidObjectManager);
            miniSlimes.add(mini);
        }
    }

    // hands the new minis over once, so the game can start tracking them
    public List<MiniSlime> drainPendingMinis() {
        if (minisReleased || miniSlimes.isEmpty())
            return new ArrayList<>();
        minisReleased = true;
        return new ArrayList<>(miniSlimes);
    }

    public boolean hitMiniSlime(Bullet bullet, List<Monster> allMonsters) {
        if (!bullet.isActive())
            return false;

        for (MiniSlime mini : miniSlimes) {
            if (!mini.isDead() && bullet.getBoundingRectangle().intersects(mini.getBoundingRectangle())) {
                bullet.onHit(mini, allMonsters);
                return true;
            }
        }
        return false;
    }

    @Override
    public void takeDamage(int amount) {
        if (phase == Phase.WALKING)
            super.takeDamage(amount);
    }

    @Override
    protected void die() {
        phase = Phase.DYING;
        super.die();
    }

    // only counts as dead once every mini is gone too
    @Override
    public boolean isDead() {
        if (splitPrevented)
            return phase == Phase.DEAD;
        return !miniSlimes.isEmpty() && miniSlimes.stream().allMatch(MiniSlime::isDead);
    }

    @Override
    public boolean isRemovable() {
        return readyToRemove && (splitPrevented || isDead());
    }

    @Override
    public void preventSplit() {
        splitPrevented = true;
    }

    @Override
    public int elementalDamageMultiplier() {
        return 2;
    }

    // cannot be hit once it starts dying
    @Override
    public Rectangle2D.Double getBoundingRectangle() {
        if (phase == Phase.WALKING)
            return super.getBoundingRectangle();
        return new Rectangle2D.Double(-9999, -9999, 1, 1);
    }

    @Override
    protected Animation getWalkAnimation() {
        if (isFrozen())
            return (getSavedDx() < 0) ? walkLeftAnimation : walkRightAnimation;
        return super.getWalkAnimation();
    }

    @Override
    public void draw(Graphics2D g2) {
        switch (phase) {
            case WALKING -> drawAlive(g2);
            case DYING -> g2.drawImage(getDeathAnimation().getImage(), x, y, width, height, null);
            case SPLITTING -> g2.drawImage(splitAnimation.getImage(), x, y, width, height, null);
            case DEAD -> {
            }
        }
    }

    @Override
    protected void playDeathSound() {
        soundManager.playClip("slime_die", false);
    }
}
