package core;

import tileengine.TETile;
import tileengine.Tileset;
import utils.RandomUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class World {
    public static final int WIDTH = 80;
    public static final int HEIGHT = 45;

    private TETile[][] tiles;
    private Random random;
    private List<int[]> rooms;
    public World(long seed) {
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
    }

    public TETile[][] getTiles() {
        return tiles;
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
                        if (tiles[i][j] == Tileset.FLOOR && !inside(a, i, j) && !inside(b, i, j)) {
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
}
