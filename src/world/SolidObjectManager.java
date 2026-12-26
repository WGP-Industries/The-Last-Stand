package world;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

public class SolidObjectManager {

    // where a portal sits: left edge, top and width of whatever holds it
    public record PortalSpawn(int x, int y, int width, boolean ground) {
    }

    private static final Color WOOD = new Color(101, 67, 33);
    private static final Color STONE = new Color(115, 100, 82);
    private static final Color DARK = new Color(70, 55, 40);

    private static final int W = WorldConfig.WORLD_W;

    // platform layout for each level, in order
    private static final List<List<SolidObject>> LEVELS = List.of(
            // level 1
            List.of(),
            // level 2
            List.of(
                    new SolidObject(320, 200, 200, 18, WOOD),
                    new SolidObject(750, 280, 180, 18, STONE),
                    new SolidObject(W - 950, 280, 180, 18, STONE),
                    new SolidObject(W - 520, 200, 200, 18, WOOD)),
            // level 3
            List.of(
                    new SolidObject(260, 190, 220, 20, STONE),
                    new SolidObject(800, 240, 200, 20, STONE),
                    new SolidObject(W - 580, 215, 220, 20, STONE),
                    new SolidObject(W - 220, 190, 160, 20, DARK)),
            // level 4
            List.of(
                    new SolidObject(220, 220, 190, 20, WOOD),
                    new SolidObject(620, 175, 190, 20, DARK),
                    new SolidObject(920, 240, 170, 20, STONE),
                    new SolidObject(W - 900, 175, 170, 20, STONE),
                    new SolidObject(W - 610, 220, 190, 20, DARK),
                    new SolidObject(W - 220, 175, 190, 20, WOOD)),
            // level 5
            List.of(
                    new SolidObject(180, 220, 170, 20, STONE),
                    new SolidObject(520, 180, 170, 20, STONE),
                    new SolidObject(860, 155, 170, 20, DARK),
                    new SolidObject(W - 860, 180, 170, 20, DARK),
                    new SolidObject(W - 520, 160, 170, 20, STONE),
                    new SolidObject(W - 180, 220, 170, 20, STONE)));

    private List<SolidObject> solidObjects = LEVELS.get(0);

    // levels past the last layout reuse it
    public void loadLevel(int level) {
        solidObjects = LEVELS.get(Math.max(1, Math.min(level, LEVELS.size())) - 1);
    }

    // returns the Y position an entity should land on given its current position,
    // checking platforms first then falling back to the floor
    public int getLandingY(int x, int width, int currentY, int height) {
        final int floorSurface = WorldConfig.FLOOR_Y - height;
        int landingY = floorSurface;

        for (SolidObject so : solidObjects) {
            int platSurface = so.getY() - height;
            boolean hOverlap = x + width > so.getX() && x < so.getX() + so.getWidth();
            boolean approachingFromAbove = (currentY + height) <= so.getY() + 22;

            if (hOverlap && approachingFromAbove && platSurface < floorSurface) {
                landingY = platSurface;
            }
        }
        return landingY;
    }

    // left and right ground edges always have a portal, plus one per platform
    public List<PortalSpawn> getPortalSpawnData() {
        List<PortalSpawn> pts = new ArrayList<>();

        pts.add(new PortalSpawn(-50, WorldConfig.FLOOR_Y - 18, 52, true)); // left ground
        pts.add(new PortalSpawn(WorldConfig.WORLD_W - 2, WorldConfig.FLOOR_Y - 18, 52, true)); // right ground

        // Platform portals (levels 2+)
        for (SolidObject so : solidObjects)
            pts.add(new PortalSpawn(so.getX(), so.getY(), so.getWidth(), false));

        return pts;
    }

    public void draw(Graphics2D g2) {
        for (SolidObject so : solidObjects)
            so.draw(g2);
    }
}
