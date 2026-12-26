package world;

// Everything that changes with difficulty. MEDIUM is the baseline.
public enum Mode {
    // waves, spawn ticks, health, damage, speed, treasure hp, heal, pack respawn ticks, pack cost
    EASY(0.7, 50, 0.75, 0.6, 0.7, 150, 100, 260, 0.7),
    MEDIUM(1.0, 35, 1.0, 1.0, 1.0, 100, 75, 360, 1.0),
    HARD(1.5, 22, 1.4, 1.4, 1.3, 80, 40, 520, 1.5),
    ENDLESS(1.0, 35, 1.0, 1.0, 1.0, 100, 75, 360, 1.0);

    private static final int FINAL_WAVE = 15;
    private static final double ENDLESS_RAMP = 0.05; // extra strength per wave past the last

    public final double waveSize;
    public final int spawnInterval;
    public final double monsterSpeed;
    public final int treasureHp;
    public final int healAmount;
    public final int healthPackRespawn;
    public final double packCost;

    private final double monsterHealth;
    private final double monsterDamage;

    Mode(double waveSize, int spawnInterval, double monsterHealth, double monsterDamage, double monsterSpeed,
            int treasureHp, int healAmount, int healthPackRespawn, double packCost) {
        this.waveSize = waveSize;
        this.spawnInterval = spawnInterval;
        this.monsterHealth = monsterHealth;
        this.monsterDamage = monsterDamage;
        this.monsterSpeed = monsterSpeed;
        this.treasureHp = treasureHp;
        this.healAmount = healAmount;
        this.healthPackRespawn = healthPackRespawn;
        this.packCost = packCost;
    }

    public double healthAt(int wave) {
        return monsterHealth * ramp(wave);
    }

    public double damageAt(int wave) {
        return monsterDamage * ramp(wave);
    }

    private double ramp(int wave) {
        return this == ENDLESS ? 1 + ENDLESS_RAMP * Math.max(0, wave - FINAL_WAVE) : 1;
    }
}
