package ui;

import entities.Player;
import world.BackgroundManager;
import world.WorldConfig;

// Follows the player and moves the parallax layers to match
final class Camera {

    // vertical movement per background layer, back to front
    private static final float[] LAYER_LIFT = { 0.02f, 0.06f, 0.12f, 0.22f, 0.35f, 0.50f };

    private double x;
    private int lastX; // used to work out how far the camera moved
    private int lastPlayerY;

    void reset(double startX, int playerY) {
        x = startX;
        lastX = (int) startX;
        lastPlayerY = playerY;
    }

    double x() {
        return x;
    }

    void follow(Player player, BackgroundManager background) {
        double targetX = player.getX() + player.getWidth() / 2.0 - WorldConfig.VIEW_W / 2.0;
        x = Math.max(0, Math.min(targetX, WorldConfig.WORLD_W - WorldConfig.VIEW_W));

        background.move((int) x - lastX);
        lastX = (int) x;

        if (player.getY() < lastPlayerY)
            background.moveUp(LAYER_LIFT);
        else if (player.getY() > lastPlayerY)
            background.moveDown(LAYER_LIFT);
        lastPlayerY = player.getY();
    }
}
