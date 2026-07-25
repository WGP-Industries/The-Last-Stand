package world;

import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

// Background class that handles the scrolling background image for the game. It manages two copies of the background image to create a seamless scrolling effect as the player moves left or right.
public class Background {
    private Image bgImage;
    private int drawW; // replaces bgImageWidth everywhere
    private int drawH;

    private Dimension dimension;

    private float backgroundX;
    private float backgroundX2;
    private float bgDX;
    private float bgOffsetY = 0;

    public Background(JFrame window, String imageFile, float bgDX) {

        this.bgImage = loadImage(imageFile);
        dimension = window.getSize();

        drawH = dimension.height;
        drawW = (int) (drawH * (1920.0 / 1080.0));

        this.bgDX = bgDX;

        // initialize side by side from the start
        backgroundX = 0;
        backgroundX2 = drawW;
    }

    public void move(float delta) {

        backgroundX -= delta * bgDX;
        backgroundX2 -= delta * bgDX;

        // Keep wrapping
        if (backgroundX + drawW <= 0) {
            backgroundX = backgroundX2 + drawW;
        }

        if (backgroundX2 + drawW <= 0) {
            backgroundX2 = backgroundX + drawW;
        }

        if (backgroundX >= drawW) {
            backgroundX = backgroundX2 - drawW;
        }

        if (backgroundX2 >= drawW) {
            backgroundX2 = backgroundX - drawW;
        }
    }

    public void draw(Graphics2D g2) {
        g2.drawImage(bgImage, (int) backgroundX, (int) bgOffsetY, drawW, drawH, null);
        g2.drawImage(bgImage, (int) backgroundX2, (int) bgOffsetY, drawW, drawH, null);
    }

    public void moveUp(float amount) {
        bgOffsetY -= amount;
    }

    public void moveDown(float amount) {
        bgOffsetY += amount;
    }

    public Image loadImage(String fileName) {
        return new ImageIcon(fileName).getImage();
    }
}
