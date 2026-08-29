package net.roederapp.aoc.lib;

import java.util.ArrayList;
import java.util.List;

public class StringUtil {
    public static boolean isDigit(char i) {
        return i >= '0' && i <= '9';
    }

    public static List<String> splitEveryNthChar(String input, int n) {
        List<String> strings = new ArrayList<>(input.length() / n);

        for(int i = 0; i < input.length(); i += n) {
            strings.add(input.substring(i, Math.min(i + n, input.length())));
        }

        return strings;
    }
}
