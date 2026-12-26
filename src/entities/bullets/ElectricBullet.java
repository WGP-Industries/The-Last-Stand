package entities.bullets;

import entities.monsters.Monster;
import fx.ChainFX;
import java.awt.Graphics2D;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.swing.JPanel;

// Hits one monster then jumps to others close by
public class ElectricBullet extends AnimatedBullet {

    private static final int CHAIN_RANGE = 300;
    private static final int MAX_CHAINS = 3;
    private static final int CHAIN_DELAY = 6;

    private boolean spent = false;
    private final List<ChainFX> chainFXList = new ArrayList<>();

    private final List<Monster> pendingChain = new ArrayList<>();
    private Point2D prevHit;
    private int chainTickTimer = 0;
    private int chainDamage = 0;

    public ElectricBullet(JPanel panel, int xPos, int yPos) {
        super(panel, xPos, yPos, "images/bullets/Thunder_projectile.png", 5, 80);
        damage = 20;
    }

    @Override
    public double getSpeed() {
        return 40;
    }

    @Override
    public boolean canHit() {
        return !spent;
    }

    // stays in the list until the chain is done
    @Override
    public boolean isRemovedOnHit() {
        return false;
    }

    @Override
    public boolean isFinished() {
        return spent && pendingChain.isEmpty() && chainFXList.isEmpty();
    }

    @Override
    public void move() {
        if (!spent)
            super.move();
    }

    @Override
    public void draw(Graphics2D g2) {
        if (!spent)
            super.draw(g2);
    }

    @Override
    public void drawEffects(Graphics2D g2) {
        for (ChainFX fx : chainFXList)
            fx.draw(g2);
    }

    @Override
    public void onHit(Monster target, List<Monster> allMonsters) {
        if (spent || target.isDead() || target.isImmuneToElectricity())
            return;

        spent = true;
        shock(target, damage);

        chainDamage = Math.max(1, damage / 2);
        prevHit = centreOf(target);

        allMonsters.stream()
                .filter(m -> m != target && !m.isDead() && !m.isImmuneToElectricity())
                .filter(m -> centreOf(m).distance(prevHit) <= CHAIN_RANGE)
                .sorted(Comparator.comparingDouble(m -> centreOf(m).distance(prevHit)))
                .limit(MAX_CHAINS)
                .forEach(pendingChain::add);

        chainTickTimer = CHAIN_DELAY;
    }

    @Override
    public void tickEffects() {
        chainFXList.removeIf(fx -> {
            fx.tick();
            return !fx.isActive();
        });

        if (pendingChain.isEmpty() || --chainTickTimer > 0)
            return;

        Monster m = pendingChain.remove(0);
        Point2D hit = centreOf(m);

        if (!m.isDead()) {
            shock(m, chainDamage);

            ChainFX arc = new ChainFX();
            arc.trigger(prevHit.getX(), prevHit.getY(), hit.getX(), hit.getY());
            chainFXList.add(arc);
        }

        prevHit = hit;
        chainTickTimer = CHAIN_DELAY;
    }

    private void shock(Monster m, int amount) {
        m.takeDamage(amount);
        m.electrocute();
    }

    private static Point2D centreOf(Monster m) {
        return new Point2D.Double(
                m.getX() + m.getBoundingRectangle().width / 2.0,
                m.getY() + m.getBoundingRectangle().height / 2.0);
    }
}
