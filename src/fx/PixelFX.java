package fx;

import java.awt.image.BufferedImage;
import util.ImageManager;

// Base for effects that recolour a frame one pixel at a time
public abstract class PixelFX {

    // returns a changed copy, the source is left alone
    public BufferedImage applyToFrame(BufferedImage source) {
        BufferedImage copy = ImageManager.copyImage(source);
        int w = copy.getWidth(), h = copy.getHeight();
        int[] pixels = copy.getRGB(0, 0, w, h, null, 0, w);
        for (int i = 0; i < pixels.length; i++)
            pixels[i] = applyToPixel(pixels[i]);
        copy.setRGB(0, 0, w, h, pixels, 0, w);
        return copy;
    }

    protected abstract int applyToPixel(int pixel);

    protected static int alphaOf(int pixel) {
        return pixel >>> 24;
    }

    protected static int withAlpha(int pixel, int alpha) {
        return (alpha << 24) | (pixel & 0x00FFFFFF);
    }
}
