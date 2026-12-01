package core;

import edu.princeton.cs.algs4.StdDraw;
import tileengine.TERenderer;

public class Main {
    public static void main(String[] args) {
        //4895016628022528870L, 5335096722096883417L, 4708036181543471878L, 8798274878052868617L, 7727520507819663185L
        World world = new World(7727520507819663185L);
        TERenderer ter = new TERenderer();
        ter.initialize(World.WIDTH, World.HEIGHT);
        ter.drawTiles(world.getTiles());
        StdDraw.show();
    }
}
