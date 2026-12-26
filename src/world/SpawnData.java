package world;

import entities.monsters.Monster;
import java.util.List;

// What a single wave should spawn
public record SpawnData(int wave, int level, List<Class<? extends Monster>> monsterTypes) {
}
