package Simulation;

import java.util.*;
import Util.Pair;

public class ImmuneCell extends Cell {
    // White per README (id 4); start strength 3
    public ImmuneCell(int x, int y) { super(4, 3, x, y); }
    public ImmuneCell(Pair p)       { this(p.getX(), p.getY()); }

    @Override
    public void interactNeighbors(ArrayList<Cell> world) {
        List<Cell> a = adj(world);
        List<CancerCell> cancers = only(a, CancerCell.class);
        if (cancers.isEmpty()) return;

        // Kill one neighboring cancer cell
        CancerCell target = pick(cancers);
        replace(world, target, new DeadCell(target.getX(), target.getY()));

        // OPTIONAL: 50% chance to chain additional kills
        while (Math.random() < 0.50) {
            cancers = only(adj(world), CancerCell.class);
            if (cancers.isEmpty()) break;
            target = pick(cancers);
            replace(world, target, new DeadCell(target.getX(), target.getY()));
        }
    }
}
