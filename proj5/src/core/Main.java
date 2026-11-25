package core;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;

public class Main {
    public static void main(String[] args) {
        World world = new World(12345);
        TERender ter = new TERenderer();
        ter.initialize(World.WIDTH, World.Height);
        ter.drawTiles(world.getTiles());
        StdDraw.show();
    }
}
