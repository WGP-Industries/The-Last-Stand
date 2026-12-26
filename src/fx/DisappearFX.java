package fx;

// Fades a frame towards invisible a little each tick
public class DisappearFX extends PixelFX {

    private static final int FADE_STEP = 10;

    private int alpha = 255;

    public void update() {
        alpha = Math.max(0, alpha - FADE_STEP);
    }

    public void reset() {
        alpha = 255;
    }

    public void setFullyInvisible() {
        alpha = 0;
    }

    public int getAlpha() {
        return alpha;
    }

    @Override
    protected int applyToPixel(int pixel) {
        return alphaOf(pixel) == 0 ? pixel : withAlpha(pixel, alpha);
    }
}
