package Simulation;

import java.util.*;
import Util.Pair;

public class TissueCell extends Cell {
    // Red per README (id 2)
    public TissueCell(int x, int y) { super(2, 0, x, y); }
    public TissueCell(Pair p)       { this(p.getX(), p.getY()); }

    @Override
    public void interactNeighbors(ArrayList<Cell> world) {
        // 70% chance to grow into a neighboring DeadCell
        List<Cell> a = adj(world);
        List<DeadCell> dead = only(a, DeadCell.class);
        if (!dead.isEmpty() && Math.random() < 0.70) {
            DeadCell d = pick(dead);
            replace(world, d, new TissueCell(d.getX(), d.getY()));
        }
    }
}
