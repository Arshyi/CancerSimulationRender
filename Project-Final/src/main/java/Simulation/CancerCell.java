package Simulation;

import java.util.*;
import Util.Pair;

public class CancerCell extends Cell {
    // Green per README (id 3); strength value unused but kept for symmetry
    public CancerCell(int x, int y) { super(3, 1, x, y); }
    public CancerCell(Pair p)       { this(p.getX(), p.getY()); }

    @Override
    public void interactNeighbors(ArrayList<Cell> world) {
        List<Cell> a = adj(world);
        List<DeadCell>   dead   = only(a, DeadCell.class);
        List<TissueCell> tissue = only(a, TissueCell.class);
        List<ImmuneCell> immune = only(a, ImmuneCell.class);

        // 1) If any DeadCells, always grow into one
        if (!dead.isEmpty()) {
            DeadCell d = pick(dead);
            replace(world, d, new CancerCell(d.getX(), d.getY()));
            return;
        }

        // 2) Else if tissue outnumbers immune and there is at least one tissue: kill a tissue (becomes Dead)
        if (!tissue.isEmpty() && tissue.size() > immune.size()) {
            TissueCell t = pick(tissue);
            replace(world, t, new DeadCell(t.getX(), t.getY()));
            return;
        }

        // 3) Else if any immune, attack one: immune strength-- ; if 0, immune dies (Dead)
        if (!immune.isEmpty()) {
            ImmuneCell i = pick(immune);
            i.setStrength(i.getStrength() - 1);
            if (i.getStrength() <= 0) {
                replace(world, i, new DeadCell(i.getX(), i.getY()));
            }
        }
    }
}
