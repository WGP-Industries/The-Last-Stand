package entities.bullets;

import java.util.List;
import javax.swing.JPanel;
import entities.monsters.Monster;

public class RapidBullet extends AnimatedBullet {
    public RapidBullet(JPanel panel, int xPos, int yPos) {
        super(panel, xPos, yPos, "images/bullets/bullet.png", 8, 60);
        damage = 12;
    }

    @Override public double getSpeed()    { return 70; }

    @Override
    public void onHit(Monster target, List<Monster> allMonsters) {
        target.takeDamage(damage);
    }
}
