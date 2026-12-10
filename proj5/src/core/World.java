package core;

import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import java.awt.Color;
import java.util.HashSet;
import java.util.Set;

import java.util.ArrayDeque;

public class World {
    public static final int WIDTH = 80;
    public static final int HEIGHT = 45;
    private int oskiX;
    private int oskiY;
    private long seed;
    private Set<Integer> axePieces;
    private int collectedAxes;

    private boolean lineOfSightEnabled = true;
    private static final int SIGHT_RANGE = 14;

    private TETile[][] tiles;
    private Random random;
    private List<int[]> rooms;

    private static final TETile AXE_TILE = new TETile('A', Color.YELLOW, Color.BLACK, "Stanford Axe piece", 0);
    private static final int AXE_COUNT = 5;

    public World(long seed) {
        this.seed = seed;
        random = new Random(seed);
        tiles = new TETile[WIDTH][HEIGHT];
        rooms = new ArrayList<>();
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                tiles[x][y] = Tileset.NOTHING;
            }
        }
        addRooms();
        addWalls();
        placeOski();

        axePieces = new HashSet<>();
        collectedAxes = 0;
        placeAxePieces();
    }

    public TETile[][] getTiles() {
        TETile[][] display = new TETile[WIDTH][HEIGHT];

        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                display[x][y] = tiles[x][y];
            }
        }

        for (int position : axePieces) {
            int x = position % WIDTH;
            int y = position / WIDTH;

            if (tiles[x][y] == Tileset.FLOOR) {
                display[x][y] = AXE_TILE;
            }
        }

        boolean[][] visible = getVisibilityMask();
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                if (!visible[x][y]) {
                    display[x][y] = Tileset.NOTHING;
                }
            }
        }

        return display;
    }

    private void addRooms() {
        int numRooms = RandomUtils.uniform(random, 15, 25);
        for (int i = 0; i < 3000 && rooms.size() < numRooms; i++) {
            int w = RandomUtils.uniform(random, 5, 15);
            int h = RandomUtils.uniform(random, 4, 11);
            int x = RandomUtils.uniform(random, 1, WIDTH - w);
            int y = RandomUtils.uniform(random, 1, HEIGHT - h);
            int[] room = {x, y, w, h};
            if (isClear(room) && (rooms.isEmpty() || connect(room))) {
                drawFloor(x, y, w, h);
                rooms.add(room);
            }
        }
    }

    private boolean isClear(int[] r) {
        for (int i = Math.max(0, r[0] - 2); i<= Math.min(WIDTH - 1, r[0] + r[2] + 1); i++) {
            for (int j = Math.max(0, r[1] - 2); j <= Math.min(HEIGHT - 1, r[1] + r[3] + 1); j++) {
                if (tiles[i][j] == Tileset.FLOOR) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean connect(int[] room) {
        List<int[]> sorted = new ArrayList<>(rooms);
        sorted.sort((p, q) -> distance(room, p) - distance(room, q));
        for (int[] other : sorted) {
            if (tryHallway(room, other) || tryHallway(other, room)) {
                return true;
            }
        }
        return false;
    }

    private int distance(int[] a, int[] b) {
        return Math.abs(a[0] + a[2] / 2 - b[0] - b[2] / 2) + Math.abs(a[1] + a[3] / 2 - b[1] - b[3] / 2);
        }

    private boolean tryHallway(int[] a, int[] b){

            int ax = a[0] + a[2] / 2;
            int ay = a[1] + a[3] / 2;
            int bx = b[0] + b[2] / 2;
            int by = b[1] + b[3] / 2;
            if (bx == a[0] - 1 || bx == a[0] + a[2] || ay == b[1] - 1 || ay == b[1] + b[3]) {
                return false;
            }
            List<int[]> path = new ArrayList<>();
            for (int x = Math.min(ax, bx); x <= Math.max(ax, bx); x++) {
                path.add(new int[]{x, ay});
            }
            for (int y = Math.min(ay, by); y <= Math.max(ay, by); y++) {
                path.add(new int[]{bx, y});
            }

            for (int[] p : path) {
                if (inside(a, p[0], p[1]) || inside(b, p[0], p[1])) {
                    continue;
                }
                for (int i = p[0] - 1; i <= p[0] + 1; i++) {
                    for (int j = p[1] - 1; j <= p[1] + 1; j++) {
                        if (i < 0 || i >= WIDTH || j < 0 || j >= HEIGHT) {
                            continue;
                        }

                        if (tiles[i][j] == Tileset.FLOOR
                                && !inside(a, i, j) && !inside(b, i, j)) {
                            return false;
                        }
                    }
                }
            }

        for (int[] p : path) {
            tiles[p[0]][p[1]] = Tileset.FLOOR;
        }
        return true;
    }

        private boolean inside(int[] r, int x, int y) {
        return x>= r[0] && x < r[0] + r[2] && y >= r[1] && y < r[1] + r[3];
    }

    private void drawFloor(int x, int y, int w, int h) {
        for (int i = x; i < x + w; i++) {
            for (int j = y; j < y + h; j++) {
                tiles[i][j] = Tileset.FLOOR;
            }
        }
    }

    private void addWalls() {
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                if (tiles[x][y] == Tileset.NOTHING && nextToFloor(x, y)) {
                    tiles[x][y] = Tileset.WALL;
                }
            }
        }
    }

    private void placeOski() {
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                if (tiles[x][y] == Tileset.FLOOR) {
                    oskiX = x;
                    oskiY = y;
                    tiles[x][y] = Tileset.AVATAR;
                    return;
                }
            }
        }
    }

    private void placeAxePieces() {
        List<Integer> floorPositions = new ArrayList<> ();

        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                if (tiles[x][y] == Tileset.FLOOR) {
                    floorPositions.add(x + y * WIDTH);
                }
            }
        }

        java.util.Collections.shuffle(floorPositions, random);
        int count = Math.min(AXE_COUNT, floorPositions.size());

        for (int i = 0; i < count; i++) {
            axePieces.add(floorPositions.get(i));
        }
    }

    public void moveOski(char key) {
        int newX = oskiX;
        int newY = oskiY;

        switch (Character.toUpperCase(key)) {
            case 'W':
                newY++;
                break;
            case 'A':
                newX--;
                break;
            case 'S':
                newY--;
                break;
            case 'D':
                newX++;
                break;
            default:
                return;
        }

        if (newX < 0 || newX >= WIDTH || newY < 0 || newY >= HEIGHT) {
            return;
        }

        if (tiles[newX][newY] != Tileset.FLOOR) {
            return;
        }

        tiles[oskiX][oskiY] = Tileset.FLOOR;
        oskiX = newX;
        oskiY = newY;
        int position = oskiX + oskiY * WIDTH;
        if (axePieces.remove(position)) {
            collectedAxes++;
        }
        tiles[oskiX][oskiY] = Tileset.AVATAR;
    }

    private boolean nextToFloor(int x, int y) {
        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {
                if (i >= 0 && i < WIDTH && j >= 0 && j < HEIGHT && tiles[i][j] == Tileset.FLOOR) {
                    return true;
                }
            }
        }
        return false;
    }

    public long getSeed() {
        return seed;
    }

    public int getOskiX() {
        return oskiX;
    }

    public int getOskiY() {
        return oskiY;
    }

    public void setOskiPosition(int x, int y) {
        if (x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT) {
            return;
        }

        if (tiles[x][y] != Tileset.FLOOR
            && !(x == oskiX && y == oskiY)) {
            return;
        }

        tiles[oskiX][oskiY] = Tileset.FLOOR;
        oskiX = x;
        oskiY = y;
        tiles[x][y] = Tileset.AVATAR;
    }

    public int getCollectedAxes() {
        return collectedAxes;
    }

    public int getTotalAxes() {
        return collectedAxes + axePieces.size();
    }

    public Set<Integer> getAxePieces() {
        return new HashSet<>(axePieces);
    }

    public boolean isWalkable(int x, int y) {
        if (x < 0 || x >= WIDTH || y < 0 || y >= HEIGHT) {
            return false;
        }

        return tiles[x][y] == Tileset.FLOOR || (x == oskiX && y == oskiY);
    }

    public void restoreAxeState(Set<Integer> savedPieces, int savedCount) {
        axePieces.clear();

        for (int position : savedPieces) {
            int x = position % WIDTH;
            int y = position / WIDTH;

            if (x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT && tiles[x][y] == Tileset.FLOOR) {
                axePieces.add(position);
            }
        }

        collectedAxes = savedCount;
    }

    public void toggleLineOfSight() {
        lineOfSightEnabled = !lineOfSightEnabled;
    }

    public boolean isLineOfSightEnabled() {
        return lineOfSightEnabled;
    }

    public void setLineOfSightEnabled(boolean enabled) {
        lineOfSightEnabled = enabled;
    }

    public boolean[][] getVisibilityMask() {
        boolean[][] visible = new boolean[WIDTH][HEIGHT];

        if (!lineOfSightEnabled) {
            for (int x = 0; x < WIDTH; x++) {
                for (int y = 0; y < HEIGHT; y++) {
                    visible[x][y] = true;
                }
            }
            return visible;
        }

        boolean[][] visited = new boolean[WIDTH][HEIGHT];
        ArrayDeque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{oskiX, oskiY, 0});
        visited[oskiX][oskiY] = true;
        int[][] directions = {
                {0, 1}, {0, -1}, {-1, 0}, {1, 0}
        };

        while (!queue.isEmpty()) {
            int[] current = queue.remove();

            int x = current[0];
            int y = current[1];
            int distance = current[2];

            visible[x][y] = true;

            for (int dx = -1; dx <= 1; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    int wx = x + dx;
                    int wy = y + dy;

                    if (wx >= 0 && wx < WIDTH && wy >= 0 && wy < HEIGHT && tiles[wx][wy] == Tileset.WALL) {
                        visible[wx][wy] = true;
                    }
                }
            }

            if (distance >= SIGHT_RANGE) {
                continue;
            }

            for (int[] direction : directions) {
                int nx = x + direction[0];
                int ny = y + direction[1];

                if (nx < 0 || nx >= WIDTH || ny < 0 || ny >= HEIGHT) {
                    continue;
                }

                if (visited[nx][ny]) {
                    continue;
                }

                if (!isWalkable(nx, ny)) {
                    continue;
                }

                visited[nx][ny] = true;
                visible[nx][ny] = true;

                queue.add(new int[]{nx, ny, distance + 1});
            }
        }

        return visible;
    }
}
