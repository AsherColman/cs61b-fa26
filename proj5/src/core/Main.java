package core;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;

import java.awt.Color;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        showMainMenu();
    }


    private static void showMainMenu() {
        StdDraw.setCanvasSize(800, 500);
        StdDraw.setXscale(0, 800);
        StdDraw.setYscale(0, 500);
        StdDraw.enableDoubleBuffering();

        while (true) {
            StdDraw.clear(Color.BLACK);

            StdDraw.setPenColor(Color.YELLOW);
            StdDraw.setFont(new Font("Arial", Font.BOLD, 36));
            StdDraw.text(400, 370, "GOLDEN BEAR RUN");

            StdDraw.setPenColor(Color.WHITE);
            StdDraw.setFont(new Font("Arial", Font.PLAIN, 22));
            StdDraw.text(400, 270, "New Game (N)");
            StdDraw.text(400, 220, "Load Game (L)");
            StdDraw.text(400, 170, "Quit (Q)");

            StdDraw.show();

            if (StdDraw.hasNextKeyTyped()) {
                char key = Character.toUpperCase(StdDraw.nextKeyTyped());

                if (key == 'N') {
                    enterSeed();
                    return;
                } else if (key == 'L') {
                    World savedWorld = SaveManager.load();
                    runGame(savedWorld);
                    return;
                } else if (key == 'Q') {
                    System.exit(0);
                }
            }

            StdDraw.pause(20);
        }
    }

    private static void enterSeed() {
        StringBuilder seed = new StringBuilder();

        while (true) {
            StdDraw.clear(Color.BLACK);

            StdDraw.setPenColor(Color.YELLOW);
            StdDraw.setFont(new Font("Arial", Font.BOLD, 30));
            StdDraw.text(400, 330, "Enter Seed");

            StdDraw.setPenColor(Color.WHITE);
            StdDraw.setFont(new Font("Arial", Font.BOLD, 30));
            StdDraw.text(400, 250, seed.toString());
            StdDraw.text(400, 170, "Press S to Start");

            StdDraw.show();

            if (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();

                if (Character.isDigit(key)) {
                    seed.append(key);
                } else if (Character.toUpperCase(key) == 'S'
                        && seed.length() > 0) {
                    long seedValue = Long.parseLong(seed.toString());
                    startGame(seedValue);
                    return;
                }
            }

            StdDraw.pause(20);
        }
    }

    private static void startGame(long seed) {
        World world = new World(seed);
        runGame(world);
    }

    private static void runGame(World world) {
        TERenderer ter = new TERenderer();
        ter.initialize(World.WIDTH, World.HEIGHT + 3);

        boolean colonPressed = false;
        boolean previousMousePressed = false;

        List<int[]> currentPath = new ArrayList<>();
        int targetX = -1;
        int targetY = -1;

        while (true) {
            if (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();

                if (colonPressed && Character.toUpperCase(key) == 'Q') {
                    SaveManager.save(world);
                    System.exit(0);
                }

                colonPressed = (key == ':');

                if (!colonPressed) {
                    if (Character.toUpperCase(key) == 'T') {
                        world.toggleLineOfSight();
                    } else {
                        int oldX = world.getOskiX();
                        int oldY = world.getOskiY();

                        world.moveOski(key);

                        if (oldX != world.getOskiX() || oldY != world.getOskiY()) {
                            currentPath.clear();
                            targetX = -1;
                            targetY = -1;
                        }
                    }
                }
            }

            boolean mousePressed = StdDraw.isMousePressed();

            if (mousePressed && !previousMousePressed) {
                int x = (int) StdDraw.mouseX();
                int y = (int) StdDraw.mouseY();

                    if (x >= 0 && x < World.WIDTH && y >= 0 && y < World.HEIGHT) {
                        if (x == targetX && y == targetY && !currentPath.isEmpty()) {
                            animatePath(world, ter, currentPath);
                            currentPath.clear();
                            targetX = -1;
                            targetY = -1;
                        } else {
                            currentPath = Pathfinder.findPath(
                                    world, x, y
                            );

                            if (!currentPath.isEmpty()) {
                                targetX = x;
                                targetY = y;
                            } else {
                                targetX = -1;
                                targetY = -1;
                            }
                        }
                    }
                }

            previousMousePressed = StdDraw.isMousePressed();
            if (world.getTotalAxes() > 0
                    && world.getCollectedAxes() == world.getTotalAxes()) {
                showVictoryScreen();
                showMainMenu();
                return;
            }
            drawGame(world, ter, currentPath);
            StdDraw.pause(20);
        }
    }

    private static void drawPath(World world, List<int[]> path) {
        boolean[][] visible = world.getVisibilityMask();

        StdDraw.setPenColor(Color.YELLOW);

        for (int i = 1; i < path.size(); i++) {
            int[] point = path.get(i);

            int x = point[0];
            int y = point[1];

            if (visible[x][y]) {
                StdDraw.filledCircle(
                        x + 0.5,
                        y + 0.5,
                        0.18
                );
            }
        }
    }

    private static void drawGame(World world, TERenderer ter, List<int[]> path) {
        ter.drawTiles(world.getTiles());
        drawPath(world, path);
        drawHUD(world);
        StdDraw.show();
    }

    private static void drawHUD(World world) {
        int x = (int) StdDraw.mouseX();
        int y = (int) StdDraw.mouseY();

        String description = "Outside World";

        if (x >= 0 && x < World.WIDTH
                && y >= 0 && y < World.HEIGHT) {
            description = world.getTiles()[x][y].description();
        }

        StdDraw.setPenColor(Color.BLACK);
        StdDraw.filledRectangle(
                World.WIDTH / 2.0,
                World.HEIGHT + 1.5,
                World.WIDTH / 2.0,
                1.5
        );

        StdDraw.setPenColor(Color.WHITE);
        StdDraw.setFont(new Font("Arial", Font.PLAIN, 14));
        StdDraw.textLeft(1, World.HEIGHT + 1, "Tile: " + description);

        StdDraw.textRight(World.WIDTH - 1, World.HEIGHT + 1,
                "Axe Pieces: " + world.getCollectedAxes() + "/" + world.getTotalAxes());
        String sightStatus = world.isLineOfSightEnabled() ? "ON" : "OFF";

        StdDraw.textLeft(
                1,
                World.HEIGHT + 2,
                "Line of Sight: " + sightStatus + " (T to toggle)"
        );
    }

    private static void animatePath(World world, TERenderer ter, List<int[]> path) {
        for (int i = 1; i < path.size(); i++) {
            int[] next = path.get(i);

            int dx = next[0] - world.getOskiX();
            int dy = next[1] - world.getOskiY();

            if (dx == 1) {
                world.moveOski('D');
            } else if (dx == -1) {
                world.moveOski('A');
            } else if (dy == 1) {
                world.moveOski('W');
            } else if (dy == -1) {
                world.moveOski( 'S');
            }

            drawGame(world, ter, path.subList(i - 1, path.size()));
            StdDraw.pause(100);
        }
    }

    private static void showVictoryScreen() {
        StdDraw.clear(Color.BLACK);
        StdDraw.setPenColor(Color.WHITE);
        StdDraw.setFont(new Font("Arial", Font.BOLD, 30));

        StdDraw.text(World.WIDTH / 2.0,
                World.HEIGHT / 2.0,
                "GO BEARS! YOU GOT THE AXE!");

        StdDraw.show();
        StdDraw.pause(1500);
    }
}
