package entities;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

// An item in the world that bobs in place until the player takes it
public abstract class Pickup {

    protected final int x, y;
    private final int size;
    private final double bobSpeed;
    private final double bobHeight;
    private final long createdTime = System.currentTimeMillis();
    private boolean taken = false;

    protected Pickup(int x, int y, int size, double bobSpeed, double bobHeight) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.bobSpeed = bobSpeed;
        this.bobHeight = bobHeight;
    }

    public void draw(Graphics2D g2) {
        if (taken)
            return;

        long age = System.currentTimeMillis() - createdTime;
        int drawY = (int) (y + Math.sin(age * bobSpeed) * bobHeight);
        drawItem(g2, drawY, age);
    }

    // drawY is the top of the item after bobbing
    protected abstract void drawItem(Graphics2D g2, int drawY, long age);

    // uses the resting position, not the bobbing one
    protected boolean touches(Rectangle2D.Double rect) {
        return !taken && rect.intersects(x, y, size, size);
    }

    protected void take() {
        taken = true;
    }

    protected boolean isTaken() {
        return taken;
    }

    protected void drawCentredLabel(Graphics2D g2, String text, int textY) {
        g2.drawString(text, x + (size - g2.getFontMetrics().stringWidth(text)) / 2, textY);
    }
}
