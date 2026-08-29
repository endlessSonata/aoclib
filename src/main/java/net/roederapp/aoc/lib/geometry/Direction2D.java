package net.roederapp.aoc.lib.geometry;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum Direction2D {
    UP(-1L, 0L, '^'),
    RIGHT(0L, 1L, '>'),
    DOWN(1L, 0L, 'v'),
    LEFT(0L, -1L, '<');

    private static final Map<Character, Direction2D> SYMBOL_MAP = Arrays.stream(values()).collect(Collectors.toMap((x) -> x.symbol, (x) -> x));
    public final long dy;
    public final long dx;
    public final BigInteger biDy;
    public final BigInteger biDx;
    public final char symbol;

    Direction2D(long dy, long dx, char symbol) {
        this.dy = dy;
        this.dx = dx;
        this.symbol = symbol;
        this.biDy = new BigInteger(Long.toString(dy));
        this.biDx = new BigInteger(Long.toString(dx));
    }

    public Direction2D rotate90() {
        return values()[(this.ordinal() + 1) % 4];
    }

    public Direction2D flip() {
        return values()[(this.ordinal() + 2) % 4];
    }

    public static Direction2D fromSymbol(char c) {
        return SYMBOL_MAP.get(c);
    }
}
