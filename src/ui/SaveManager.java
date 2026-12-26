package ui;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import world.Mode;

// Reads and writes the save file, one value per line
final class SaveManager {

    record SaveData(int wave, int score, int level, Mode mode) {
    }

    private static final String SAVE_FILE = "data/save.dat";

    void save(SaveData data) {
        try {
            File file = new File(SAVE_FILE);
            file.getParentFile().mkdirs();
            try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
                pw.println(data.wave());
                pw.println(data.score());
                pw.println(data.level());
                pw.println(data.mode().name());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // null when there is no usable save
    SaveData load() {
        try {
            List<String> lines = Files.readAllLines(Path.of(SAVE_FILE));
            return new SaveData(Integer.parseInt(lines.get(0).trim()),
                    Integer.parseInt(lines.get(1).trim()),
                    Integer.parseInt(lines.get(2).trim()),
                    readMode(lines));
        } catch (Exception e) {
            return null;
        }
    }

    private Mode readMode(List<String> lines) {
        try {
            return Mode.valueOf(lines.get(3).trim());
        } catch (Exception e) {
            return Mode.MEDIUM; // old save files have no mode line
        }
    }
}
