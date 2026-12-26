package entities.monsters;

import entities.Player;
import entities.Treasure;
import javax.swing.JPanel;
import util.ImageManager;

public class Snake extends Monster {

    public Snake(JPanel p, int xPos, int yPos, Player player, Treasure treasure) {
        super(p, xPos, yPos, player, treasure, 10);

        width = 140;
        height = 35;
        dx = (xPos < 0) ? 3 : -3;
        hp = 100;
        maxHp = hp;

        monsterImageRight = ImageManager.loadImage("images/snake/snake_right.png");
        monsterImageLeft = ImageManager.loadImage("images/snake/snake_left.png");
    }

    // a frozen snake dies in one hit
    @Override
    public void takeDamage(int amount) {
        super.takeDamage(isFrozen() ? maxHp : amount);
    }

    @Override
    protected void playDeathSound() {
        soundManager.playClip("die2", false);
    }
}
