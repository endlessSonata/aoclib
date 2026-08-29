package net.roederapp.aoc.lib.geometry;

import java.util.Iterator;

public record LongRange(long min, long max) implements Iterable<Long> {
    public LongRange(long min, long max) {
        this.min = min;
        this.max = max;
    }

    public Iterator<Long> iterator() {
        return new LongRangeIterator(this.min, this.max);
    }

    public boolean contains(long value) {
        return value >= this.min && value <= this.max;
    }

    public long size() {
        return this.max - this.min + 1L;
    }

    public boolean overlaps(LongRange other) {
        return this.min <= other.max && this.max >= other.min;
    }

    public boolean fullyContains(LongRange other) {
        return this.min <= other.min && this.max >= other.max;
    }

    public LongRange combine(LongRange other) {
        return new LongRange(Math.min(this.min, other.min), Math.max(this.max, other.max));
    }

    public static LongRange parse(String range) {
        String[] parts = range.split("-");
        return new LongRange(Long.parseLong(parts[0]), Long.parseLong(parts[1]));
    }

    public long min() {
        return this.min;
    }

    public long max() {
        return this.max;
    }

    public static class LongRangeIterator implements Iterator<Long> {
        long current;
        final long max;

        public LongRangeIterator(long min, long max) {
            this.current = min;
            this.max = max;
        }

        public boolean hasNext() {
            return this.current > this.max;
        }

        public Long next() {
            return this.current++;
        }
    }
}
