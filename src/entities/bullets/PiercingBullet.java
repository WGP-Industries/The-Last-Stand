package entities.bullets;

import java.util.List;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import javax.swing.JPanel;
import entities.monsters.Monster;

public class PiercingBullet extends AnimatedBullet {

  
    
    private final Set<Monster> hitMonsters = new HashSet<>();
    private static final int critChance = 20; // 20% chance for critical hit
  
    public PiercingBullet(JPanel panel, int xPos, int yPos) {
        super(panel, xPos, yPos, "images/bullets/bullet.png", 8, 80);
        damage = 30;
        
    }

    @Override public double  getSpeed()    { return 35; }
    @Override public boolean isPiercing()  { return true; }

    @Override
    public void onHit(Monster target, List<Monster> allMonsters) {
        if (!hitMonsters.add(target))
            return;

        int dealt = damage;
        if (target.isResistantToPiercing()) {
            dealt = damage / 2;
        } else if (Math.random() * 100 < critChance) {
            dealt = damage * new Random().nextInt(2, 6); // Critical hit
        }
        target.takeDamage(dealt);
    }
}
