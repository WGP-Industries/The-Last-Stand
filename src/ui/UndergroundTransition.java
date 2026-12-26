package ui;

import java.awt.Color;
import java.awt.Graphics2D;
import world.WorldConfig;

// The fade to black and back when changing between surface and underground
final class UndergroundTransition {

    private static final int DURATION = 12;

    private int ticksLeft = 0;

    void start() {
        ticksLeft = DURATION;
    }

    void reset() {
        ticksLeft = 0;
    }

    boolean isRunning() {
        return ticksLeft > 0;
    }

    // true on the darkest tick, when the view should swap
    boolean tick() {
        if (ticksLeft <= 0)
            return false;
        ticksLeft--;
        return ticksLeft == DURATION / 2;
    }

    void draw(Graphics2D g) {
        int alpha = alpha();
        if (alpha <= 0)
            return;
        g.setColor(new Color(0, 0, 0, alpha));
        g.fillRect(0, 0, WorldConfig.VIEW_W, WorldConfig.VIEW_H);
    }

    private int alpha() {
        if (ticksLeft == 0)
            return 0;
        int half = DURATION / 2;
        int step = ticksLeft > half ? DURATION - ticksLeft : ticksLeft;
        return Math.min(255, (int) (255f * step / half));
    }
}
