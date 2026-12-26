package entities.bullets;

import java.util.List;
import javax.swing.JPanel;
import entities.monsters.Monster;

public class SpiritBullet extends AnimatedBullet {
    private static final int PUSH_AMOUNT = 20;

    public SpiritBullet(JPanel panel, int xPos, int yPos) {
        super(panel, xPos, yPos, "images/bullets/wind_bullet.png", 4, 2, 80);
        damage = 5;
    }

    @Override
    public double getSpeed() {
        return 40;
    }

    @Override
    public void onHit(Monster target, List<Monster> allMonsters) {
        if (target.isResistantToSpirit()) {
            target.takeDamage(damage);
        } else {
            target.takeDamage(damage * 20);
        }

        target.push(PUSH_AMOUNT, (int) Math.signum(vx));

    }
}
