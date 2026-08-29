package net.roederapp.aoc.lib.geometry;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;

public class Point implements Comparable<Point>, Cloneable {
	public static final Point ORIGIN = new Point(0L, 0L);
	public final long x;
	public final long y;

	public Point(String x, String y) {
		this.x = Long.parseLong(x);
		this.y = Long.parseLong(y);
	}

	public Point(long x, long y) {
		this.x = x;
		this.y = y;
	}

	public Point add(Point p) {
		return new Point(this.x + p.x, this.y + p.y);
	}

	public Point add(Direction2D d) {
		return new Point(this.x + d.dx, this.y + d.dy);
	}

	public Point swapAxes() {
		return new Point(this.y, this.x);
	}

	public Point negate() {
		return new Point(-this.x, -this.y);
	}

	public boolean equals(Object o) {
		if (!(o instanceof Point c)) {
			return false;
		} else {
			return c.x == this.x && c.y == this.y;
		}
	}

	public int hashCode() {
		int o = 37;

		for(int i = 0; i < 3; ++i) {
			o *= Long.toString(this.x).hashCode() * Long.toString(this.y).hashCode();
		}

		return o;
	}

	public long manhattanDist() {
		return Math.abs(this.x) + Math.abs(this.y);
	}

	public long manhattanDist(Point that) {
		return (new Point(this.x - that.x, this.y - that.y)).manhattanDist();
	}

	public Set<Point> adjacentSet() {
		Set<Point> result = new HashSet();

		for(int dx = -1; dx < 2; ++dx) {
			for(int dy = -1; dy < 2; ++dy) {
				if (dx != 0 || dy != 0) {
					result.add(new Point(this.x + (long)dx, this.y + (long)dy));
				}
			}
		}

		return result;
	}

	public Set<Point> pointsWithinManhattanDist(long manhattanDist, Predicate<Point> inBounds) {
		Set<Point> result = new TreeSet();

		for(long y = -manhattanDist; y <= manhattanDist; ++y) {
			long absY = Math.abs(y);

			for(long x = -manhattanDist + Math.abs(y); Math.abs(x) + absY <= manhattanDist; ++x) {
				Point p = new Point(this.x + x, this.y + y);
				if (inBounds.test(p)) {
					result.add(p);
				}
			}
		}

		return result;
	}

	public Set<Point> pointsWithinManhattanDist(int manhattanDist) {
		return this.pointsWithinManhattanDist((long)manhattanDist, (p) -> true);
	}

	public boolean isNotNegative() {
		return this.x >= 0L && this.y >= 0L;
	}

	public int compareTo(Point c) {
		if (this.x == c.x) {
			return Long.compare(this.y, c.y);
		} else {
			return this.x < c.x ? -1 : 1;
		}
	}

	public Point clone() {
		return new Point(this.x, this.y);
	}

	public String toString() {
		return String.format("(%d,%d)", this.x, this.y);
	}
}