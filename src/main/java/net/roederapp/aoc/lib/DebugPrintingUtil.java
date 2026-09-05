package net.roederapp.aoc.lib;

import net.roederapp.aoc.lib.geometry.Area2D;
import net.roederapp.aoc.lib.geometry.Point;

import java.util.Map;
import java.util.Set;

public class DebugPrintingUtil {

    public static void printGrid(char[][] grid) {
        for(char[] line : grid) {
            System.out.println(line);
        }
    }

    public static void printGrid(Area2D inBounds, char background, Map<Set<Point>, Character> drawSets, Map<Point, Character> drawPoints) {
        printGrid(drawGrid(inBounds, background, drawSets, drawPoints));
    }

    public static char[][] drawGrid(Area2D inBounds, char background, Map<Set<Point>, Character> drawSets, Map<Point, Character> drawPoints) {
        char[][] grid = new char[inBounds.height().intValue()][inBounds.width().intValue()];

        for(Point p : inBounds) {
            grid[(int)p.y][(int)p.x] = background;
        }

        for(Map.Entry<Set<Point>, Character> entry : drawSets.entrySet()) {
            for(Point p : entry.getKey()) {
                grid[(int)p.y][(int)p.x] = entry.getValue();
            }
        }

        for(Map.Entry<Point, Character> entry : drawPoints.entrySet()) {
            grid[(int)(entry.getKey()).y][(int)(entry.getKey()).x] = entry.getValue();
        }

        return grid;
    }
}
