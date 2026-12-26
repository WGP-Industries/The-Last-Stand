package entities;

import java.awt.*;
import util.Animation;

public class Portal {

    private final int cx;
    private final int cy;

    private static final int W = 52, H = 52;

    private final Animation animation;

    public Portal(int platformX, int platformY, int platformW, boolean ground) {
        cx = platformX + platformW / 2;
        cy = ground ? platformY : platformY - 18;

        animation = Animation.fromFiles(true, "images/portal/portal_", 8, 80);
        animation.start();
    }

    public void update() {
        animation.update();
    }

    public void draw(Graphics2D g) {
        Image frame = animation.getImage();
        if (frame != null) {
            g.drawImage(frame, cx - W / 2, cy - H / 2, W, H, null);
        }
    }
}
