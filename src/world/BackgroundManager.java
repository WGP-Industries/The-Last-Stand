package world;

import java.awt.Graphics2D;
import javax.swing.JFrame;

// BackgroundManager manages multiple Background layers to create a parallax
// scrolling effect.
public class BackgroundManager {

    // back to front
    private static final String[] IMAGE_FILES = {
            "images/surface/sky.png",
            "images/surface/jungle_bg.png",
            "images/surface/trees&bushes.png",
            "images/surface/lianas.png",
            "images/surface/fireflys.png",
            "images/surface/grasses.png",
    };

    private static final float[] MOVE_AMOUNTS = { 0.15f, 0.30f, 0.45f, 0.60f, 0.80f, 1.00f };

    private final Background[] backgrounds = new Background[IMAGE_FILES.length];

    public BackgroundManager(JFrame window) {
        for (int i = 0; i < backgrounds.length; i++)
            backgrounds[i] = new Background(window, IMAGE_FILES[i], MOVE_AMOUNTS[i]);
    }

    public void move(float delta) {
        for (Background bg : backgrounds)
            bg.move(delta);
    }

    public void moveUp(float[] amounts) {
        for (int i = 0; i < backgrounds.length; i++)
            backgrounds[i].moveUp(amounts[i]);
    }

    public void moveDown(float[] amounts) {
        for (int i = 0; i < backgrounds.length; i++)
            backgrounds[i].moveDown(amounts[i]);
    }

    public void draw(Graphics2D g2) {
        for (Background bg : backgrounds)
            bg.draw(g2);
    }
}
