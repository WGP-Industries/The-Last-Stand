package entities.monsters;

import entities.Player;
import entities.Treasure;
import javax.swing.JPanel;
import util.Animation;
import world.WorldConfig;

// Gets faster and hits harder when burning or below 40% health
public class BerserkerOrc extends Monster {

    private static final int BASE_SPEED = 3;
    private static final int BASE_DAMAGE = 30;
    private static final int RAGE_SPEED = 7;
    private static final int RAGE_DAMAGE = 60;

    public BerserkerOrc(JPanel p, int xPos, int yPos, Player player, Treasure treasure) {
        super(p, xPos, yPos, player, treasure, BASE_DAMAGE);

        width = 70;
        height = 80;
        hp = 200;
        maxHp = hp;
        dx = (xPos < 0) ? BASE_SPEED : -BASE_SPEED;
        facingLeft = (dx < 0);

        setWalkAnimations(
                Animation.fromFiles(true, "images/berserker_orc/berserker_orc_left_walk_", 3, 100),
                Animation.fromFiles(true, "images/berserker_orc/berserker_orc_right_walk_", 3, 100));
        deathLeftAnimation = Animation.fromFiles(false, "images/berserker_orc/dead/left/berserker_orc_left_dead_", 8, 100);
        deathRightAnimation = Animation.fromFiles(false, "images/berserker_orc/dead/right/berserker_orc_right_dead_", 8, 100);
    }

    private boolean isRaging() {
        return isBurning() || (float) hp / maxHp <= 0.4f;
    }

    @Override
    protected void updateStats() {
        if (isFrozen())
            return;
        boolean raging = isRaging();
        int speed = scaledSpeed(raging ? RAGE_SPEED : BASE_SPEED);
        dx = facingLeft ? -speed : speed;
        damage = scaledDamage(raging ? RAGE_DAMAGE : BASE_DAMAGE);
    }

    @Override
    public void applyBurn(int dmgPerStep, int steps) {
        super.applyBurn(dmgPerStep * 2, steps);
    }

    @Override
    protected void faceForDeath() {
        facingLeft = (dx <= 0);
    }

    @Override
    public void respawn() {
        x = facingLeft ? WorldConfig.WORLD_W + 50 : -50;
        dx = scaledSpeed(facingLeft ? -BASE_SPEED : BASE_SPEED);
        damage = scaledDamage(BASE_DAMAGE);
        soundManager.playClip("appear", false);
    }

    @Override
    protected void playDeathSound() {
        soundManager.playClip("berserker_orc_die", false);
    }
}
