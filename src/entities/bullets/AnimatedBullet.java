package entities.bullets;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;
import util.Animation;
import util.ImageManager;

// Base class for bullets that use sprite animations
public abstract class AnimatedBullet extends Bullet {

    protected Animation animation;

    // single row sprite strip
    public AnimatedBullet(JPanel panel, int xPos, int yPos,
            String spriteFile, int frameCount, long frameDuration) {
        this(panel, xPos, yPos, spriteFile, frameCount, 1, frameDuration);
    }

    // sprite sheet read row by row
    public AnimatedBullet(JPanel panel, int xPos, int yPos,
            String spriteFile, int cols, int rows, long frameDuration) {
        super(panel, xPos, yPos);

        BufferedImage[] frames = ImageManager.loadFrames(spriteFile, cols, rows);
        width = frames[0].getWidth();
        height = frames[0].getHeight();

        animation = new Animation(true);
        for (BufferedImage frame : frames)
            animation.addFrame(frame, frameDuration);
        animation.start();
    }

    @Override
    public void move() {
        super.move();
        animation.update();
    }

    @Override
    public void draw(Graphics2D g2) {
        Image frame = animation.getImage();
        if (frame == null)
            return;

        AffineTransform original = g2.getTransform();
        double angle = Math.atan2(vy, vx);
        double cx = x + width / 2.0;
        double cy = y + height / 2.0;

        g2.translate(cx, cy);
        g2.rotate(angle);
        g2.translate(-cx, -cy);
        g2.drawImage(frame, (int) x, (int) y, width, height, null);
        g2.setTransform(original);
    }
}
