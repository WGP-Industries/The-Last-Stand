package world;

import java.util.List;

// What a single wave should spawn
public record SpawnData(int wave, int level, List<MonsterType> monsterTypes) {
}
