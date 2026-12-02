package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class SaveManager {
    private static final String SAVE_FILE = "save.txt";

    public static void save(World world) {
        try (PrintWriter writer = new PrintWriter(SAVE_FILE)) {
            writer.println(world.getSeed());
            writer.println(world.getOskiX());
            writer.println(world.getOskiY());

            writer.println(world.getCollectedAxes());
            Set<Integer> pieces = world.getAxePieces();
            writer.println(pieces.size());

            for (int position: pieces) {
                writer.println(position);
            }

            writer.println(world.isLineOfSightEnabled());

        } catch (FileNotFoundException e) {
            throw new RuntimeException("Could not save game", e);
        }
    }

    public static World load() {
        try (Scanner scanner = new Scanner(new File(SAVE_FILE))) {
            long seed = scanner.nextLong();
            int x = scanner.nextInt();
            int y = scanner.nextInt();

            int collected = scanner.nextInt();
            int remaining = scanner.nextInt();

            Set<Integer> pieces = new HashSet<>();

            for (int i = 0; i < remaining; i++) {
                pieces.add(scanner.nextInt());
            }

            boolean sightEnabled = scanner.nextBoolean();

            World world = new World(seed);
            world.setOskiPosition(x, y);
            world.restoreAxeState(pieces, collected);
            world.setLineOfSightEnabled(sightEnabled);

            return world;

        } catch (FileNotFoundException e) {
            throw new RuntimeException("No saved game found", e);
        }
    }
}
