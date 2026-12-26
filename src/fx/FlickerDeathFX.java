package fx;

import java.awt.image.BufferedImage;

// Blinks and fades a monster that has no death animation
public class FlickerDeathFX extends PixelFX {

    private static final int TOTAL_TICKS = 64;

    private int ticksElapsed = 0;
    private boolean visible = true;
    private int flickerTimer = 0;

    public void tick() {
        ticksElapsed++;
        flickerTimer++;

        int flickerInterval = Math.max(2, (int) (6 * (1f - progress())));

        if (flickerTimer >= flickerInterval) {
            visible = !visible;
            flickerTimer = 0;
        }
    }

    public boolean isFinished() {
        return ticksElapsed >= TOTAL_TICKS;
    }

    // null while blinked off
    @Override
    public BufferedImage applyToFrame(BufferedImage source) {
        return visible ? super.applyToFrame(source) : null;
    }

    @Override
    protected int applyToPixel(int pixel) {
        int fade = (int) (255 * (1f - progress()));
        return withAlpha(pixel, Math.max(0, Math.min(alphaOf(pixel), fade)));
    }

    private float progress() {
        return (float) ticksElapsed / TOTAL_TICKS;
    }
}
