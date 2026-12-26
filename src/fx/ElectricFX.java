package fx;

import java.awt.Graphics2D;
import java.awt.Image;

// Shock sparks that follow a monster
public class ElectricFX extends SpriteFX {

    private int x, y, width, height;

    public ElectricFX() {
        super("images/bullets/fx/shocked.png", 8);
    }

    public void trigger(int monsterX, int monsterY, int monsterW, int monsterH) {
        updatePosition(monsterX, monsterY, monsterW, monsterH);
        play();
    }

    public void updatePosition(int monsterX, int monsterY, int monsterW, int monsterH) {
        x = monsterX;
        y = monsterY - 10;
        width = monsterW;
        height = monsterH;
    }

    @Override
    protected void drawFrame(Graphics2D g2, Image frame) {
        g2.drawImage(frame, x, y, width, height, null);
    }
}
