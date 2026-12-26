package fx;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import util.Animation;
import util.ImageManager;

// Base for one shot animated effects
public abstract class SpriteFX {

    private static final long FRAME_MS = 80;

    private final Animation animation = new Animation(false);
    private boolean active = false;

    protected SpriteFX(String stripFile, int frameCount) {
        for (BufferedImage frame : ImageManager.loadFrames(stripFile, frameCount, 1))
            animation.addFrame(frame, FRAME_MS);
    }

    protected void play() {
        animation.start();
        active = true;
    }

    public void tick() {
        if (!active)
            return;
        animation.update();
        if (!animation.isStillActive())
            active = false;
    }

    public boolean isActive() {
        return active;
    }

    public void draw(Graphics2D g2) {
        Image frame = active ? animation.getImage() : null;
        if (frame != null)
            drawFrame(g2, frame);
    }

    // where the current frame goes
    protected abstract void drawFrame(Graphics2D g2, Image frame);
}
