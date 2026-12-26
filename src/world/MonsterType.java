package world;

import entities.Player;
import entities.Treasure;
import entities.monsters.ArmoredTurtle;
import entities.monsters.BerserkerOrc;
import entities.monsters.FireImp;
import entities.monsters.Ghost;
import entities.monsters.Healer;
import entities.monsters.Monster;
import entities.monsters.ShadowWalker;
import entities.monsters.ShieldGuardian;
import entities.monsters.Snake;
import entities.monsters.SplitSlime;
import javax.swing.JPanel;

// Every monster that can spawn, with the wave it first appears on
public enum MonsterType {
    SNAKE(1, Snake::new),
    GHOST(1, Ghost::new),
    SHADOW_WALKER(3, ShadowWalker::new),
    ARMORED_TURTLE(4, ArmoredTurtle::new),
    HEALER(5, Healer::new),
    SPLIT_SLIME(6, SplitSlime::new, -20),
    FIRE_IMP(8, FireImp::new),
    SHIELD_GUARDIAN(12, ShieldGuardian::new),
    BERSERKER_ORC(15, BerserkerOrc::new);

    private interface Factory {
        Monster create(JPanel panel, int x, int y, Player player, Treasure treasure);
    }

    private final int unlockWave;
    private final Factory factory;
    private final int spawnOffsetY;

    MonsterType(int unlockWave, Factory factory) {
        this(unlockWave, factory, 0);
    }

    MonsterType(int unlockWave, Factory factory, int spawnOffsetY) {
        this.unlockWave = unlockWave;
        this.factory = factory;
        this.spawnOffsetY = spawnOffsetY;
    }

    public int getUnlockWave() {
        return unlockWave;
    }

    public Monster create(JPanel panel, int x, int y, Player player, Treasure treasure) {
        return factory.create(panel, x, y + spawnOffsetY, player, treasure);
    }
}
