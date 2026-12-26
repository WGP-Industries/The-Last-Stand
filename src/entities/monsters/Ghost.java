package entities.monsters;

import entities.Player;
import entities.Treasure;
import javax.swing.JPanel;
import util.ImageManager;

// Ignores most damage types and passes through the player
public class Ghost extends Monster {

    public Ghost(JPanel p, int xPos, int yPos, Player player, Treasure treasure) {
        super(p, xPos, yPos, player, treasure, 20);

        width = 45;
        height = 55;
        dx = (xPos < 0) ? 6 : -6;
        hp = 50;
        maxHp = hp;

        monsterImageLeft = ImageManager.loadImage("images/ghost.png");
        monsterImageRight = monsterImageLeft;
    }

    @Override
    public boolean isImmuneToFreeze() {
        return true;
    }

    @Override
    public boolean isImmuneToElectricity() {
        return true;
    }

    @Override
    public boolean isImmuneToFire() {
        return true;
    }

    @Override
    public boolean isImmuneToExplosive() {
        return true;
    }

    @Override
    public boolean isResistantToSpirit() {
        return false;
    }

    @Override
    public boolean canBeStomped() {
        return false;
    }

    @Override
    protected void collideWithPlayer() {
    }

    @Override
    protected void playDeathSound() {
        soundManager.playClip("die", false);
    }
}
