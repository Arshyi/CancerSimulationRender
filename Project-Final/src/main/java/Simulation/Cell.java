package Simulation;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import Util.Pair;

public class Cell {
    // Color/render id (Pixel maps color by this)
    protected final int id;
    // Only ImmuneCell uses strength, others can ignore
    protected int strength;
    // Grid coordinates
    protected int x, y;

    public Cell(int id, int strength, int x, int y) {
        this.id = id;
        this.strength = strength;
        this.x = x;
        this.y = y;
    }

    public int getId() { return id; }
    // Alias because Logic calls getID()
    public int getID() { return getId(); }

    public int getStrength() { return strength; }
    public void setStrength(int s) { strength = s; }
    public int getX() { return x; }
    public int getY() { return y; }

    /** Default: do nothing (specialized cells override). */
    public void interactNeighbors(ArrayList<Cell> world) { }

    /* ---------------- helpers used by subclasses ---------------- */

    /** Return 8-neighborhood (no wrap). */
    protected List<Cell> adj(ArrayList<Cell> world) {
        List<Cell> out = new ArrayList<>(8);
        for (Cell c : world) {
            if (c == this) continue;
            int dx = Math.abs(c.x - this.x);
            int dy = Math.abs(c.y - this.y);
            if (dx <= 1 && dy <= 1 && !(dx == 0 && dy == 0)) out.add(c);
        }
        return out;
    }

    /** Filter by runtime type (e.g., DeadCell.class). */
    protected static <T extends Cell> List<T> only(List<Cell> cells, Class<T> cls) {
        List<T> out = new ArrayList<>();
        for (Cell c : cells) if (cls.isInstance(c)) out.add(cls.cast(c));
        return out;
    }

    /** Pick a random element from a non-empty list. */
    protected static <T> T pick(List<T> list) {
        return list.get(ThreadLocalRandom.current().nextInt(list.size()));
    }

    /** Replace the target cell instance in the global world list. */
    protected static void replace(ArrayList<Cell> world, Cell target, Cell replacement) {
        int idx = world.indexOf(target);
        if (idx >= 0) world.set(idx, replacement);
    }
}
