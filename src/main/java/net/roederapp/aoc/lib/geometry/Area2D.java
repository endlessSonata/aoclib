package net.roederapp.aoc.lib.geometry;

import lombok.Generated;

import java.math.BigInteger;
import java.util.Iterator;

public class Area2D implements Comparable<Area2D>, Cloneable, Iterable<Point> {
    private final boolean isNormalized;
    public final BigPoint a;
    public final BigPoint b;

    public Area2D(Point a, Point b) {
        this(BigPoint.promote(a), BigPoint.promote(b));
    }

    public Area2D(int[][] grid) {
        this(BigPoint.ORIGIN, new BigPoint(grid[0].length - 1, grid.length - 1));
    }

    public Area2D(char[][] grid) {
        this(BigPoint.ORIGIN, new BigPoint(grid[0].length - 1, grid.length - 1));
    }

    public <T> Area2D(T[][] grid) {
        this(BigPoint.ORIGIN, new BigPoint(grid[0].length - 1, grid.length - 1));
    }

    public Area2D(BigPoint a, BigPoint b) {
        this.a = a;
        this.b = b;
        this.isNormalized = a.x.compareTo(b.x) <= 0 && a.y.compareTo(b.y) <= 0;
    }

    public BigInteger size() {
        return this.width().multiply(this.height());
    }

    public boolean containsPoint(Point p) {
        return this.containsPoint(BigPoint.promote(p));
    }

    public BigInteger width() {
        return this.a.x.compareTo(this.b.x) > 0 ? this.a.x.subtract(this.b.x).add(BigInteger.ONE) : this.b.x.subtract(this.a.x).add(BigInteger.ONE);
    }

    public BigInteger height() {
        return this.a.y.compareTo(this.b.y) > 0 ? this.a.y.subtract(this.b.y).add(BigInteger.ONE) : this.b.y.subtract(this.a.y).add(BigInteger.ONE);
    }

    public Area2D normalisePoints() {
        if (this.isNormalized) {
            return this;
        } else {
            BigPoint negBound = this.a.clone();
            BigPoint posBound = this.b.clone();
            if (posBound.x.compareTo(negBound.x) < 0) {
                BigInteger s = negBound.x;
                negBound = negBound.setX(posBound.x);
                posBound = posBound.setX(s);
            }

            if (posBound.y.compareTo(negBound.y) < 0) {
                BigInteger s = negBound.y;
                negBound = negBound.setY(posBound.y);
                posBound = posBound.setY(s);
            }

            return new Area2D(negBound, posBound);
        }
    }

    public boolean containsPoint(BigPoint p) {
        Area2D bounds = this.normalisePoints();
        return p.x.compareTo(bounds.a.x) != -1 && p.x.compareTo(bounds.b.x) != 1 && p.y.compareTo(bounds.a.y) != -1 && p.y.compareTo(bounds.b.y) != 1;
    }

    public Area2D clone() {
        return new Area2D(this.a.clone(), this.b.clone());
    }

    public Area2D[] quadrants() {
        if (!this.isNormalized) {
            return this.normalisePoints().quadrants();
        } else {
            BigInteger w = this.width();
            BigInteger h = this.height();
            if (w.compareTo(BigInteger.TWO) >= 0 && h.compareTo(BigInteger.TWO) >= 0) {
                BigInteger[] xCleave = cleavagePoints(w, this.a.x);
                BigInteger[] yCleave = cleavagePoints(h, this.a.y);
                BigInteger u = xCleave[0];
                BigInteger i = xCleave[1];
                BigInteger o = yCleave[0];
                BigInteger p = yCleave[1];
                return new Area2D[]{new Area2D(this.a, new BigPoint(u, o)), new Area2D(new BigPoint(i, this.a.y), new BigPoint(this.b.x, o)), new Area2D(new BigPoint(this.a.x, p), new BigPoint(u, this.b.y)), new Area2D(new BigPoint(i, p), this.b)};
            } else {
                return new Area2D[0];
            }
        }
    }

    public static BigInteger[] cleavagePoints(BigInteger size, BigInteger s) {
        boolean isEven = size.mod(BigInteger.TWO).compareTo(BigInteger.ZERO) == 0;
        BigInteger firstBound = size.divide(BigInteger.TWO).add(s).subtract(BigInteger.ONE);
        return new BigInteger[]{firstBound, firstBound.add(isEven ? BigInteger.ONE : BigInteger.TWO)};
    }

    public boolean equals(Object o) {
        if (!(o instanceof Area2D compare)) {
            return false;
        } else {
            return compare.a.equals(this.a) && compare.b.equals(this.b);
        }
    }

    public int compareTo(Area2D i) {
        int o = this.a.compareTo(i.a);
        return o == 0 ? this.b.compareTo(i.b) : o;
    }

    public Iterator<Point> iterator() {
        return this.isNormalized ? new Iterator<>() {
            final long startX, maxX;
            final long maxY;
            long x;
            long y;

            {
                this.maxX = Area2D.this.b.x.longValue();
                this.maxY = Area2D.this.b.y.longValue();
                this.x = Area2D.this.a.x.longValue();
                startX = this.x;
                this.y = Area2D.this.a.y.longValue();
            }

            public boolean hasNext() {
                return this.y <= this.maxY;
            }

            public Point next() {
                Point p = new Point(this.x, this.y);
                if (this.maxX == this.x) {
                    this.x = startX;
                    ++this.y;
                } else {
                    ++this.x;
                }

                return p;
            }
        } : this.normalisePoints().iterator();
    }

    @Generated
    public String toString() {
        return "Area2D(isNormalized=" + this.isNormalized + ", a=" + this.a + ", b=" + this.b + ")";
    }
}
