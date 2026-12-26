package entities;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

// Heals the treasure when the player walks over it
public class HealthPack extends Pickup {

    public static final int SIZE = 36;
    private final int healAmount;

    public HealthPack(int x, int y, int healAmount) {
        super(x, y, SIZE, 0.004, 4.0);
        this.healAmount = healAmount;
    }

    @Override
    protected void drawItem(Graphics2D g2, int drawY, long age) {
        double pulse = Math.sin(age * 0.006) * 0.08 + 0.92;
        int drawSize = (int) (SIZE * pulse);
        int left = x + (SIZE - drawSize) / 2;

        for (int r = 26; r >= 6; r -= 4) {
            float alpha = 0.04f * (26 - r);
            g2.setColor(new Color(0.15f, 0.9f, 0.25f, alpha));
            g2.fillOval(x + SIZE / 2 - r, drawY + SIZE / 2 - r, r * 2, r * 2);
        }

        g2.setColor(new Color(190, 40, 40));
        g2.fillRoundRect(left, drawY, drawSize, drawSize, 10, 10);

        // white cross
        int cw = drawSize / 4;
        int ch = drawSize * 3 / 4;
        g2.setColor(Color.WHITE);
        g2.fillRect(left + (drawSize - cw) / 2, drawY + (drawSize - ch) / 2, cw, ch);
        g2.fillRect(left + (drawSize - ch) / 2, drawY + (drawSize - cw) / 2, ch, cw);

        g2.setStroke(new BasicStroke(2f));
        g2.setColor(new Color(230, 90, 90));
        g2.drawRoundRect(left, drawY, drawSize, drawSize, 10, 10);
        g2.setStroke(new BasicStroke(1f));

        g2.setFont(new Font("Arial", Font.BOLD, 11));
        g2.setColor(new Color(160, 255, 160));
        drawCentredLabel(g2, "+" + healAmount + " HP", drawY + SIZE + 14);
    }

    // true only the first time the player touches it
    public boolean checkCollision(Rectangle2D.Double playerRect) {
        if (!touches(playerRect))
            return false;
        take();
        return true;
    }

    public boolean isCollected() {
        return isTaken();
    }

    public int getHealAmount() {
        return healAmount;
    }
}
