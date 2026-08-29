package net.roederapp.aoc.lib.geometry;

import java.util.HashSet;
import java.util.Set;

public class Point3D implements Comparable<Point3D>, Cloneable {
    public final long x;
    public final long y;
    public final long z;

    public Point3D(String x, String y, String z) {
        this.x = Long.parseLong(x);
        this.y = Long.parseLong(y);
        this.z = Long.parseLong(z);
    }

    public Point3D(Long x, Long y, Long z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Point3D add(Point3D p) {
        return new Point3D(this.x + p.x, this.y + p.y, this.z + p.z);
    }

    public boolean equals(Object o) {
        if (!(o instanceof Point3D c)) {
            return false;
        } else {
            return c.x == this.x && c.y == this.y && c.z == this.z;
        }
    }

    public int hashCode() {
        int o = 37;

        for(int i = 0; i < 3; ++i) {
            o *= Long.toString(this.x).hashCode() * Long.toString(this.y).hashCode() * Long.toString(this.z).hashCode();
        }

        return o;
    }

    public double distance(Point3D that) {
        return Math.sqrt((double)(square(that.x - this.x) + square(that.y - this.y) + square(that.z - this.z)));
    }

    public long manhattanDist() {
        return Math.abs(this.x) + Math.abs(this.y) + Math.abs(this.z);
    }

    public long manhattanDist(Point3D that) {
        return (new Point3D(this.x - that.x, this.y - that.y, this.z - that.z)).manhattanDist();
    }

    public Set<Point3D> adjacentSet() {
        Set<Point3D> result = new HashSet<>();

        for(long dx = -1L; dx < 2L; ++dx) {
            for(long dy = -1L; dy < 2L; ++dy) {
                for(long dz = -1L; dz < 2L; ++dz) {
                    if (dx != 0L || dy != 0L || dz != 0L) {
                        result.add(new Point3D(this.x + dx, this.y + dy, this.y + dz));
                    }
                }
            }
        }

        return result;
    }

    public boolean isNotNegative() {
        return this.x >= 0L && this.y >= 0L && this.z >= 0L;
    }

    public int compareTo(Point3D c) {
        if (this.x == c.x) {
            return this.y == c.y ? Long.compare(this.z, c.z) : Long.compare(this.y, c.y);
        } else {
            return Long.compare(this.x, c.x);
        }
    }

    public Point3D clone() {
        return new Point3D(this.x, this.y, this.z);
    }

    private static long square(long x) {
        return x * x;
    }
}
