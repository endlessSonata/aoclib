package net.roederapp.aoc.lib.geometry;

import java.math.BigInteger;
import java.util.Iterator;

public class AxisSegment2D implements Iterable<Point> {
    private final BigInteger TWO;
    public final BigInteger start;
    public final BigInteger end;
    public final BigInteger constant;
    public final boolean isVertical;

    public AxisSegment2D(Point a, Point b) {
        this(BigPoint.promote(a), BigPoint.promote(b));
    }

    public AxisSegment2D(BigPoint a, BigPoint b) {
        this.TWO = new BigInteger("2");

        assert !a.equals(b);

        this.isVertical = a.x.compareTo(b.x) == 0;

        assert this.isVertical || a.y.compareTo(b.y) == 0;

        this.constant = this.isVertical ? a.x : a.y;
        BigInteger start = this.isVertical ? a.y : a.x;
        BigInteger end = this.isVertical ? b.y : b.x;
        if (start.compareTo(end) > 0) {
            this.start = end;
            this.end = start;
        } else {
            this.start = start;
            this.end = end;
        }

    }

    public boolean isVertical() {
        return this.isVertical;
    }

    public boolean isHorizontal() {
        return !this.isVertical();
    }

    public boolean contains(Point p) {
        return this.contains(BigPoint.promote(p));
    }

    public boolean contains(BigPoint p) {
        if (this.isVertical) {
            return p.x.compareTo(this.constant) == 0 && p.y.compareTo(this.start) >= 0 && p.y.compareTo(this.end) <= 0;
        } else {
            return p.y.compareTo(this.constant) == 0 && p.x.compareTo(this.start) >= 0 && p.x.compareTo(this.end) <= 0;
        }
    }

    public boolean clipsInto(Area2D a) {
        if ((!this.isVertical || a.width().compareTo(this.TWO) > 0) && (!this.isHorizontal() || a.height().compareTo(this.TWO) > 0)) {
            a = a.normalisePoints();
            if (this.isVertical) {
                if (this.constant.compareTo(a.a.x) > 0 && this.constant.compareTo(a.b.x) < 0) {
                    return this.start.compareTo(a.b.y) < 0 && this.end.compareTo(a.a.y) > 0;
                }
            } else if (this.constant.compareTo(a.a.y) > 0 && this.constant.compareTo(a.b.y) < 0) {
                return this.start.compareTo(a.b.x) < 0 && this.end.compareTo(a.a.x) > 0;
            }

            return false;
        } else {
            return false;
        }
    }

    public boolean equals(Object o) {
        if (!(o instanceof AxisSegment2D that)) {
            return false;
        } else {
            return this.start.compareTo(that.start) == 0 && this.end.compareTo(that.end) == 0 && this.constant.compareTo(that.constant) == 0 && this.isVertical == that.isVertical;
        }
    }

    public Iterator<Point> iterator() {
        return new Iterator<>() {
            final long s;
            final long e;
            final long c;
            long i;

            {
                this.s = AxisSegment2D.this.start.longValue();
                this.e = AxisSegment2D.this.end.longValue();
                this.c = AxisSegment2D.this.constant.longValue();
                this.i = this.s;
            }

            public boolean hasNext() {
                return this.i <= this.e;
            }

            public Point next() {
                assert this.hasNext();

                return AxisSegment2D.this.isVertical ? new Point(this.c, (this.i++)) : new Point((this.i++), this.c);
            }
        };
    }
}
