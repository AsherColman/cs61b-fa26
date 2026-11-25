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
        addHallways();
        addWalls();
    }

    public TETile[][] getTiles() {
        return tiles;
    }

    private void addRooms() {
        int numRooms = RandomUtils.uniform(random, 12, 20);
        for (int i = 0; i < 1000 && rooms.size() < numRooms; i++) {
            int w = RandomUtils.uniform(random, 4, 13);
            int h = RandomUtils.uniform(random, 4, 10);
            int x = RandomUtils.uniform(random, 1, WIDTH - w);
            int y = RandomUtils.uniform(random, 1, HEIGHT - h);
            if (!overlaps(x, y, w, h)) {
                rooms.add(new int[]{x, y, w, h});
                drawFloor(x, y, w, h);
            }
        }
    }

    private boolean overlaps(int x, int y, int w, int h) {
        for (int[] r : rooms) {
            if (x - 1 < r[0] + r[2] && x + w + 1 > r[0] && y - 1 <r[1] + r[3] && y + h + 1 > r[1]) {
                return true;
            }
        }
        return false;
    }

    private void addHallways() {
        for (int i = 1; i < rooms.size(); i++) {
            int[] a = rooms.get(i-1);
            int[] b = rooms.get(i);
            int ax = a[0] + a[2] / 2;
            int ay = a[1] + a[3] / 2;
            int bx = b[0] + b[2] / 2;
            int by = b[1] + b[3] / 2;
            drawFloor(Math.min(ax, bx), ay, Math.abs(ax - bx) + 1, 1);
            drawFloor(bx, Math.min(ay, by), 1, Math.abs(ay - by) + 1);
        }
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
