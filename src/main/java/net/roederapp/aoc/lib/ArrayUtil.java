package net.roederapp.aoc.lib;

import java.util.List;

public class ArrayUtil {

    public static void reverse(long[] a) {
        for(int i = 0; i < a.length / 2; ++i) {
            long temp = a[i];
            a[i] = a[a.length - i - 1];
            a[a.length - i - 1] = temp;
        }

    }

    public static void reverse(int[] a) {
        for(int i = 0; i < a.length / 2; ++i) {
            int temp = a[i];
            a[i] = a[a.length - i - 1];
            a[a.length - i - 1] = temp;
        }

    }

    public static <T> void reverse(T[] a) {
        for(int i = 0; i < a.length / 2; ++i) {
            T temp = (T)a[i];
            a[i] = a[a.length - i - 1];
            a[a.length - i - 1] = temp;
        }

    }

    public static int[][] rotate(int[][] i) {
        int[][] o = new int[i[0].length][i.length];

        for(int y = 0; y < i.length; ++y) {
            for(int x = 0; x < i[0].length; ++x) {
                o[x][i.length - y - 1] = i[y][x];
            }
        }

        return o;
    }

    public static char[][] rotate(char[][] i) {
        char[][] o = new char[i[0].length][i.length];

        for(int y = 0; y < i.length; ++y) {
            for(int x = 0; x < i[0].length; ++x) {
                o[x][i.length - y - 1] = i[y][x];
            }
        }

        return o;
    }

    public static char[][] charArrayFromLines(List<String> lines) {
        char[][] chars = new char[lines.size()][];

        for(int i = 0; i < lines.size(); ++i) {
            chars[i] = ((String)lines.get(i)).toCharArray();
        }

        return chars;
    }
}
