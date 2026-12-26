package fx;

// Brightens one colour channel
public class TintFX extends PixelFX {

    private static final int STRENGTH = 80;

    private final int shift;

    protected TintFX(int shift) {
        this.shift = shift;
    }

    @Override
    protected int applyToPixel(int pixel) {
        int channel = Math.min(255, ((pixel >> shift) & 255) + STRENGTH);
        return (pixel & ~(255 << shift)) | (channel << shift);
    }
}
