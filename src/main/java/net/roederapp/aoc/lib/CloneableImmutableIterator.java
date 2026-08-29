package net.roederapp.aoc.lib;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class CloneableImmutableIterator<T> implements Iterator<T>, Cloneable {
    private final List<T> underlyingData;
    private int i = 0;

    public CloneableImmutableIterator(List<T> items) {
        this.underlyingData = Collections.unmodifiableList(items);
    }

    public CloneableImmutableIterator(Collection<T> items) {
        this.underlyingData = items.stream().toList();
    }

    public CloneableImmutableIterator(T[] items) {
        this.underlyingData = Arrays.stream(items).toList();
    }

    public static CloneableImmutableIterator<Character> fromPrimitiveArr(char[] arr) {
        List<Character> items = new ArrayList<>(arr.length);

        for(char c : arr) {
            items.add(c);
        }

        return new CloneableImmutableIterator<>(items);
    }

    public static CloneableImmutableIterator<Integer> fromPrimitiveArr(int[] arr) {
        List<Integer> items = new ArrayList<>(arr.length);

        for(int c : arr) {
            items.add(c);
        }

        return new CloneableImmutableIterator<>(items);
    }

    public static CloneableImmutableIterator<Long> fromPrimitiveArr(long[] arr) {
        List<Long> items = new ArrayList<>(arr.length);

        for(long c : arr) {
            items.add(c);
        }

        return new CloneableImmutableIterator<>(items);
    }

    public static CloneableImmutableIterator<Boolean> fromPrimitiveArr(boolean[] arr) {
        List<Boolean> items = new ArrayList<>(arr.length);

        for(boolean c : arr) {
            items.add(c);
        }

        return new CloneableImmutableIterator<>(items);
    }

    public static CloneableImmutableIterator<Byte> fromPrimitiveArr(byte[] arr) {
        List<Byte> items = new ArrayList<>(arr.length);

        for(byte c : arr) {
            items.add(c);
        }

        return new CloneableImmutableIterator<>(items);
    }

    private CloneableImmutableIterator(List<T> items, int i) {
        this.underlyingData = items;
        this.i = i;
    }

    public boolean hasNext() {
        return this.underlyingData.size() > this.i;
    }

    public T next() {
        return this.underlyingData.get(this.i++);
    }

    public CloneableImmutableIterator<T> clone() {
        return new CloneableImmutableIterator<>(this.underlyingData, this.i);
    }
}
