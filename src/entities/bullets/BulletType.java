package entities.bullets;

import javax.swing.JPanel;

// Add new bullet types easier: give it a cooldown and a constructor
// Order matches the number keys 1 to 9
public enum BulletType {
    BASIC(250, BasicBullet::new), // Standard bullet
    FIRE(350, FireBullet::new), // Damage over time
    FREEZE(400, FreezeBullet::new), // Slows enemies
    ELECTRIC(300, ElectricBullet::new), // Chains to nearby enemies
    SPIRIT(300, SpiritBullet::new), // Pushes enemies back
    RAPID(80, RapidBullet::new), // Fast, low cooldown
    PIERCING(400, PiercingBullet::new), // Passes through all enemies
    EXPLOSIVE(1200, ExplosiveBullet::new), // Area-of-effect blast
    TELEPORT(350, TeleportBullet::new); // Moves enemy away from treasure

    private interface Factory {
        Bullet create(JPanel panel, int x, int y);
    }

    private final int cooldown;
    private final Factory factory;

    BulletType(int cooldown, Factory factory) {
        this.cooldown = cooldown;
        this.factory = factory;
    }

    public int getCooldown() {
        return cooldown;
    }

    public Bullet create(JPanel panel, int x, int y) {
        return factory.create(panel, x, y);
    }
}
