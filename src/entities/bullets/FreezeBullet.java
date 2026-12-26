package entities.bullets;

import java.util.List;
import javax.swing.JPanel;
import entities.monsters.Monster;

public class FreezeBullet extends AnimatedBullet {
    private static final int FREEZE_TICKS = 4;

    public FreezeBullet(JPanel panel, int xPos, int yPos) {
        super(panel, xPos, yPos, "images/bullets/ice_bullet.png", 10, 80);
        damage = 10;
    }

    @Override public double getSpeed()    { return 30; }

    @Override
    public void onHit(Monster target, List<Monster> allMonsters) {
        if (target.isImmuneToFreeze()) {
            return;
        }
        target.preventSplit();
        int actualDamage = damage * target.elementalDamageMultiplier();
        target.applyFreeze(FREEZE_TICKS);
        if (target.isFrozen()) actualDamage = (int)(actualDamage * 1.5);
        target.takeDamage(actualDamage);
    }
}
