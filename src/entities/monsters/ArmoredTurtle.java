package entities.monsters;

import entities.Player;
import entities.Treasure;
import javax.swing.JPanel;
import util.Animation;

// Slow and tough, takes half damage from everything
public class ArmoredTurtle extends Monster {

    public ArmoredTurtle(JPanel p, int xPos, int yPos, Player player, Treasure treasure) {
        super(p, xPos, yPos, player, treasure, 40);

        width = 80;
        height = 60;
        dx = (xPos < 0) ? 2 : -2;
        hp = 60;
        maxHp = hp;

        setWalkAnimations(
                Animation.fromFiles(true, "images/armored_turtle/armored_turtle_left_", 8, 100),
                Animation.fromFiles(true, "images/armored_turtle/armored_turtle_right_", 8, 100));
    }

    @Override
    public void takeDamage(int amount) {
        super.takeDamage(amount / 2);
    }

    @Override
    public boolean isResistantToPiercing() {
        return false;
    }

    @Override
    protected void playDeathSound() {
        soundManager.playClip("die", false);
    }
}
