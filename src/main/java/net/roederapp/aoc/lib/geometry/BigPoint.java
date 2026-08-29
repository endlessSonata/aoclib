package net.roederapp.aoc.lib.geometry;

import java.math.BigInteger;

public class BigPoint implements Comparable<BigPoint>, Cloneable {
	public static final BigPoint ORIGIN;
	public final BigInteger x;
	public final BigInteger y;

	public BigPoint(int x, int y) {
		this.x = new BigInteger(Integer.toString(x));
		this.y = new BigInteger(Integer.toString(y));
	}

	public BigPoint(BigInteger x, BigInteger y) {
		this.x = x;
		this.y = y;
	}

	public BigPoint(String x, String y) {
		this(new BigInteger(x), new BigInteger(y));
	}

	public boolean equals(Object o) {
		if (!(o instanceof BigPoint c)) {
			return false;
		} else {
			return c.x.equals(this.x) && c.y.equals(this.y);
		}
	}

	public BigPoint setX(BigInteger newX) {
		return new BigPoint(newX, this.y);
	}

	public BigPoint setY(BigInteger newY) {
		return new BigPoint(this.x, newY);
	}

	public BigPoint add(Direction2D d) {
		return new BigPoint(this.x.add(d.biDx), this.y.add(d.biDy));
	}

	public BigPoint add(int xInt, int yInt) {
		return new BigPoint(this.x.add(new BigInteger(Integer.toString(xInt))), this.y.add(new BigInteger(Integer.toString(yInt))));
	}

	public BigPoint swapAxes() {
		return new BigPoint(this.y, this.x);
	}

	public int hashCode() {
		int o = 37;

		for(int i = 0; i < 3; ++i) {
			o *= this.x.toString().hashCode() * this.y.toString().hashCode();
		}

		return o;
	}

	public BigInteger manhattanDist() {
		return this.x.abs().add(this.y.abs());
	}

	public int compareTo(BigPoint c) {
		return this.x.equals(c.x) ? this.y.compareTo(c.y) : this.x.compareTo(c.x);
	}

	public BigPoint clone() {
		return new BigPoint(new BigInteger(this.x.toString()), new BigInteger(this.y.toString()));
	}

	public static BigPoint promote(Point p) {
		return new BigPoint(new BigInteger("" + p.x), new BigInteger("" + p.y));
	}

	static {
		ORIGIN = new BigPoint(BigInteger.ZERO, BigInteger.ZERO);
	}
}