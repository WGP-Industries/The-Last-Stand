package entities.monsters;

import entities.Player;
import entities.Treasure;
import javax.swing.JPanel;

// Smaller slime left behind by a SplitSlime. It never splits again.
public class MiniSlime extends SplitSlime {

    public MiniSlime(JPanel p, int xPos, int yPos, Player player, Treasure treasure, int parentDx) {
        super(p, xPos, yPos, player, treasure);

        width = 40;
        height = 35;
        hp = 25;
        maxHp = hp;
        dx = parentDx;
        facingLeft = (dx < 0);
    }

    // checks the treasure before the player, unlike other monsters
    @Override
    protected boolean handleCollisions() {
        if (touchesTreasure()) {
            collideWithTreasure();
            return true;
        }
        return super.handleCollisions();
    }

    @Override
    protected void onDeathAnimationFinished() {
        remove();
    }

    @Override
    public boolean isDead() {
        return phase == Phase.DEAD;
    }

    @Override
    public boolean isRemovable() {
        return readyToRemove;
    }

    @Override
    public boolean countsAsKill() {
        return false;
    }
}
