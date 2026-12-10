package core;

import tileengine.TETile;
import tileengine.Tileset;

import java.util.*;

public class Pathfinder {
    public static List<int[]> findPath(World world, int targetX, int targetY) {
        List<int[]> path = new ArrayList<>();
        TETile[][] tiles = world.getTiles();

        int width = World.WIDTH;
        int height = World.HEIGHT;

        if (targetX < 0 || targetX >= width || targetY < 0 || targetY >= height) {
            return path;
        }

        int startX = world.getOskiX();
        int startY = world.getOskiY();

        if (!world.isWalkable(startX, startY)) {
            return path;
        }

        boolean[][] visited = new boolean[width][height];
        int[][] previousX = new int[width][height];
        int[][] previousY = new int[width][height];

        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{startX, startY});
        visited[startX][startY] = true;

        int[][] directions = {
                {0, 1}, {0, -1}, {-1, 0}, {1, 0}
        };

        while (!queue.isEmpty()) {
            int[] current = queue.remove();
            int x = current[0];
            int y = current[1];

            if (x == targetX && y == targetY) {
                break;
            }

            for (int[] direction : directions) {
                int nx = x + direction[0];
                int ny = y + direction[1];

                if (nx < 0 || nx >= width || ny < 0 || ny >= height) {
                    continue;
                }

                if (visited[nx][ny]) {
                    continue;
                }

                if (!world.isWalkable(nx, ny)) {
                    continue;
                }

                visited[nx][ny] = true;
                previousX[nx][ny] = x;
                previousY[nx][ny] = y;

                queue.add(new int[]{nx, ny});
            }
        }

        if (!visited[targetX][targetY]) {
            return path;
        }

        int x = targetX;
        int y = targetY;

        int steps = 0;
        int maxSteps = width * height;

        while (x != startX || y != startY) {
            if (steps >= maxSteps) {
                return new ArrayList<>();
            }

            path.add(new int[]{x, y});

            int px = previousX[x][y];
            int py = previousY[x][y];

            x = px;
            y = py;
            steps++;
        }

        path.add(new int[]{startX, startY});
        Collections.reverse(path);

        return path;
    }
}
