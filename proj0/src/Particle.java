import edu.princeton.cs.algs4.StdRandom;
import jakarta.servlet.http.Part;

import java.awt.*;
import java.nio.file.Path;
import java.util.Map;

public class Particle {
    public ParticleFlavor flavor;
    public int lifespan;

    public static final int PLANT_LIFESPAN = 150;
    public static final int FLOWER_LIFESPAN = 75;
    public static final int FIRE_LIFESPAN = 10;
    public static final Map<ParticleFlavor, Integer> LIFESPANS =
            Map.of(ParticleFlavor.FLOWER, FLOWER_LIFESPAN,
                   ParticleFlavor.PLANT, PLANT_LIFESPAN,
                   ParticleFlavor.FIRE, FIRE_LIFESPAN);

    public Particle(ParticleFlavor flavor) {
        this.flavor = flavor;
        lifespan = -1;

        if (LIFESPANS.containsKey(flavor)) {
            lifespan = LIFESPANS.get(flavor);
        }
    }

    public void decrementLifespan() {
        if (lifespan > 0) {
            lifespan -= 1;
        }
        if (lifespan ==0) {
            flavor = ParticleFlavor.EMPTY;
            lifespan = -1;
        }
    }

    public Color color() {
        if (flavor == ParticleFlavor.EMPTY) {
            return Color.BLACK;
        } else if (flavor == ParticleFlavor.SAND) {
            return Color.YELLOW;
        } else if (flavor == ParticleFlavor.BARRIER) {
            return Color.GRAY;
        } else if (flavor == ParticleFlavor.WATER) {
            return Color.BLUE;
        } else if (flavor == ParticleFlavor.FOUNTAIN) {
            return Color.CYAN;
        }
        if (flavor == ParticleFlavor.FLOWER) {
            double ratio = (double) Math.max(0, Math.min(lifespan, FLOWER_LIFESPAN)) / FLOWER_LIFESPAN;
            int r = 120 + (int) Math.round((255 - 120) * ratio);
            int g = 70 + (int) Math.round((141 - 70) * ratio);
            int b = 80 + (int) Math.round((161 - 80) * ratio);
            return new Color(r, g, b);
        }
        if (flavor == ParticleFlavor.PLANT) {
            double ratio = (double) Math.max(0, Math.min(lifespan, PLANT_LIFESPAN)) / PLANT_LIFESPAN;
            int g = 120 + (int) Math.round((255 - 120) * ratio);
            return new Color(0, g, 0);
        }
        if (flavor == ParticleFlavor.FIRE) {
            double ratio = (double) Math.max(0, Math.min(lifespan, FIRE_LIFESPAN)) / FIRE_LIFESPAN;
            int r = (int) Math.round(255 * ratio);
            return new Color(r, 0, 0);
        }
        return Color.BLACK;
    }

    public void moveInto(Particle other) {
        other.flavor = this.flavor;
        other.lifespan = this.lifespan;
        this.flavor = ParticleFlavor.EMPTY;
        this.lifespan = -1;
    }

    public void fall(Map<Direction, Particle> neighbors) {
        Particle below = neighbors.get(Direction.DOWN);

        if (below.flavor == ParticleFlavor.EMPTY) {
            this.moveInto(below);
        }
    }

    public void flow(Map<Direction, Particle> neighbors) {
        int choice = StdRandom.uniformInt(3);

        if (choice == 1) {
            Particle left = neighbors.get(Direction.LEFT);
            if (left.flavor == ParticleFlavor.EMPTY) {
                this.moveInto(left);
            }
        }
        if (choice == 2) {
            Particle right = neighbors.get(Direction.RIGHT);
            if (right.flavor == ParticleFlavor.EMPTY) {
                this.moveInto(right);
            }
        }
    }

    public void grow(Map<Direction, Particle> neighbors) {
        int choice = StdRandom.uniformInt(10);
        if (choice == 0) {
            Particle up = neighbors.get(Direction.UP);
            if (up.flavor == ParticleFlavor.EMPTY) {
                up.flavor = this.flavor;
                up.lifespan = LIFESPANS.get(this.flavor);
            }
        }
        if (choice == 1) {
            Particle left = neighbors.get(Direction.LEFT);
            if (left.flavor == ParticleFlavor.EMPTY) {
                left.flavor = this.flavor;
                left.lifespan = LIFESPANS.get(this.flavor);
            }
        }
        if (choice == 2) {
            Particle right = neighbors.get(Direction.RIGHT);
            if (right.flavor == ParticleFlavor.EMPTY) {
                right.flavor = this.flavor;
                right.lifespan = LIFESPANS.get(this.flavor);
            }
        }
    }

    public void burn(Map<Direction, Particle> neighbors) {
        Particle up = neighbors.get(Direction.UP);
        Particle down = neighbors.get(Direction.DOWN);
        Particle left = neighbors.get(Direction.LEFT);
        Particle right = neighbors.get(Direction.RIGHT);

        if (up.flavor == ParticleFlavor.PLANT || up.flavor == ParticleFlavor.FLOWER) {
            if (StdRandom.bernoulli(0.4)) {
                up.flavor = ParticleFlavor.FIRE;
                up.lifespan = FIRE_LIFESPAN;
            }
        }

        if (down.flavor == ParticleFlavor.PLANT ||  down.flavor == ParticleFlavor.FLOWER) {
            if (StdRandom.bernoulli(0.4)) {
                down.flavor = ParticleFlavor.FIRE;
                down.lifespan = FIRE_LIFESPAN;
            }
        }
        if (left.flavor == ParticleFlavor.PLANT || left.flavor == ParticleFlavor.FLOWER) {
            if (StdRandom.bernoulli(0.4)) {
                left.flavor = ParticleFlavor.FIRE;
                left.lifespan = FIRE_LIFESPAN;
            }
        }
        if (right.flavor == ParticleFlavor.PLANT || right.flavor == ParticleFlavor.FLOWER) {
            if (StdRandom.bernoulli(0.4)) {
                right.flavor = ParticleFlavor.FIRE;
                right.lifespan = FIRE_LIFESPAN;
            }
        }
    }

    public void action(Map<Direction, Particle> neighbors) {
        if (flavor == ParticleFlavor.EMPTY) {
            return;
        }
        if (flavor != ParticleFlavor.BARRIER) {
            fall(neighbors);
        }
        if (flavor == ParticleFlavor.WATER) {
            flow(neighbors);
        }
        if (flavor == ParticleFlavor.PLANT || flavor == ParticleFlavor.FLOWER) {
            grow(neighbors);
        }
        if (flavor == ParticleFlavor.FIRE) {
            burn(neighbors);
        }
    }
}