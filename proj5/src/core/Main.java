package core;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;

public class Main {
    public static void main(String[] args) {
        World world = new World(4895016628022528870L);
        TERenderer ter = new TERenderer();
        ter.initialize(World.WIDTH, World.HEIGHT);
        ter.drawTiles(world.getTiles());
        StdDraw.show();
    }
}
