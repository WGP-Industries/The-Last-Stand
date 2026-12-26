package fx;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;

// Arc drawn between two monsters when an electric bullet jumps
public class ChainFX extends SpriteFX {

    private double x1, y1, x2, y2;

    public ChainFX() {
        super("images/bullets/fx/chained.png", 4);
    }

    public void trigger(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        play();
    }

    @Override
    protected void drawFrame(Graphics2D g2, Image frame) {
        double dx = x2 - x1;
        double dy = y2 - y1;

        AffineTransform old = g2.getTransform();
        g2.translate(x1, y1);
        g2.rotate(Math.atan2(dy, dx));
        // stretch the sprite to span the distance between monsters
        g2.drawImage(frame, 0, -8, (int) Math.hypot(dx, dy), 16, null);
        g2.setTransform(old);
    }
}
