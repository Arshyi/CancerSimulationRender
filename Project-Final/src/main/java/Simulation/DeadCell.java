package Simulation;

import java.util.ArrayList;
import Util.Pair;

public class DeadCell extends Cell {
    // Black per README (id 1)
    public DeadCell(int x, int y) { super(1, 0, x, y); }
    public DeadCell(Pair p)       { this(p.getX(), p.getY()); }

    @Override
    public void interactNeighbors(ArrayList<Cell> world) {
        // Dead cells do nothing
    }
}
