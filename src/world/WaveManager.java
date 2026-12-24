package world;

import entities.bullets.BulletType;
import entities.monsters.ArmoredTurtle;
import entities.monsters.BerserkerOrc;
import entities.monsters.Ghost;
import entities.monsters.Healer;
import entities.monsters.Monster;
import entities.monsters.ShadowWalker;
import entities.monsters.ShieldGuardian;
import entities.monsters.Snake;
import entities.monsters.SplitSlime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Handles wave progression and unlocks
public class WaveManager {

    private static final int TOTAL_WAVES = 15;

    private int currentWave = 0;
    private int currentLevel = 1;
    private boolean endless = false;
    private final Random random = new Random();

    private final List<Class<? extends Monster>> unlockedMonsters = new ArrayList<>();
    private final List<BulletType> unlockedBullets = new ArrayList<>();

    public WaveManager() {
        reset();
    }

    public int getCurrentWave() {
        return currentWave;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public boolean isFinished() {
        return !endless && currentWave >= TOTAL_WAVES;
    }

    public List<BulletType> getUnlockedBullets() {
        return unlockedBullets;
    }

    public List<Class<? extends Monster>> getUnlockedMonsters() {
        return unlockedMonsters;
    }

    public void setEndless(boolean endless) {
        this.endless = endless;
    }

    // Reset progression
    public void reset() {
        currentWave = 0;
        currentLevel = 1;
        unlockedMonsters.clear();
        unlockedBullets.clear();
        unlockBulletsForLevel(1);
    }

    // Unlock monsters at specific waves
    private void unlockMonstersForWave(int wave) {
        switch (wave) {
            case 1 -> {
                unlockedMonsters.add(Snake.class);
                unlockedMonsters.add(Ghost.class);
            }
            case 3 -> unlockedMonsters.add(ShadowWalker.class);
            case 4 -> unlockedMonsters.add(ArmoredTurtle.class);
            case 5 -> unlockedMonsters.add(Healer.class);
            case 6 -> unlockedMonsters.add(SplitSlime.class);
            case 8 -> unlockedMonsters.add(Healer.class);
            case 12 -> unlockedMonsters.add(ShieldGuardian.class);
            case 15 -> unlockedMonsters.add(BerserkerOrc.class);
        }
    }

    // Unlock every bullet type
    private void unlockAllBullets() {
        for (BulletType type : BulletType.values()) {
            if (!unlockedBullets.contains(type)) {
                unlockedBullets.add(type);
            }
        }
    }

    // Jump to a specific wave
    public void skipToWave(int targetWave) {
        currentWave = 0;
        currentLevel = 1;
        unlockedMonsters.clear();
        unlockedBullets.clear();

        for (int w = 1; w <= targetWave; w++) {
            unlockMonstersForWave(w);
        }
        for (int w = 1; w <= targetWave; w++) {
            unlockBulletsForLevel((int) Math.ceil((double) w / 3));
        }

        currentWave = targetWave;
        currentLevel = (int) Math.ceil((double) currentWave / 3);
    }

    // Unlock bullets based on level
    private void unlockBulletsForLevel(int level) {
        switch (level) {
            case 1 -> {
                unlockedBullets.add(BulletType.BASIC);
                unlockedBullets.add(BulletType.FIRE);
            }
            case 2 -> {
                unlockedBullets.add(BulletType.FREEZE);
                unlockedBullets.add(BulletType.ELECTRIC);
            }
            case 3 -> {
                unlockedBullets.add(BulletType.SPIRIT);
                unlockedBullets.add(BulletType.EXPLOSIVE);
            }
            case 4 -> {
                unlockedBullets.add(BulletType.PIERCING);
                unlockedBullets.add(BulletType.RAPID);
            }
            case 5 -> unlockedBullets.add(BulletType.TELEPORT);
        }
    }

    // Decide how many enemies spawn
    private int getWaveSize() {
        if (currentWave <= 3)
            return random.nextInt(4, 6) + 1;
        if (currentWave <= 6)
            return random.nextInt(4, 7) + 2;
        if (currentWave <= 9)
            return random.nextInt(4, 8) + 3;
        if (currentWave <= 12)
            return random.nextInt(4, 9) + 4;
        return random.nextInt(4) + 5;
    }

    // Generate next wave
    public SpawnData nextWave() {
        currentWave++;

        int newLevel = (int) Math.ceil((double) currentWave / 3);
        if (newLevel != currentLevel) {
            currentLevel = newLevel;
            unlockBulletsForLevel(currentLevel);
        }

        unlockMonstersForWave(currentWave);

        int size = getWaveSize();
        List<Class<? extends Monster>> pool = new ArrayList<>(unlockedMonsters);
        List<Class<? extends Monster>> selected = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            Class<? extends Monster> pick = pool.get(random.nextInt(pool.size()));

            // Prevent all-healer waves
            boolean pickedHealer = pick == Healer.class;
            boolean noNonHealerYet = selected.stream().noneMatch(c -> c != Healer.class);

            if (pickedHealer && noNonHealerYet) {
                List<Class<? extends Monster>> nonHealers = pool.stream()
                        .filter(c -> c != Healer.class)
                        .toList();
                if (!nonHealers.isEmpty()) {
                    selected.add(nonHealers.get(random.nextInt(nonHealers.size())));
                    continue;
                }
            }

            selected.add(pick);
        }

        return new SpawnData(currentWave, currentLevel, selected);
    }
}
