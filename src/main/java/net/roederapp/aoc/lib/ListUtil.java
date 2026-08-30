package net.roederapp.aoc.lib;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ListUtil {

    public static <T> Integer findFirstLocation(List<T> list, T of) {
        return findFirstLocationAfterIndex(list, of, -1);
    }

    public static <T> Integer findFirstLocationAfterIndex(List<T> list, T of, int after) {
        if (list == null) {
            return null;
        } else if (after >= list.size()) {
            return null;
        } else {
            for(int i = after + 1; i < list.size(); ++i) {
                if (list.get(i).equals(of)) {
                    return i;
                }
            }

            return null;
        }
    }

    public static <T> T findMatching(List<T> list, Function<T, Boolean> predicate) {
        for(T t : list) {
            if (predicate.apply(t)) {
                return t;
            }
        }

        return null;
    }

    public static List<String> rotateLines(List<String> lines) {
        char[][] chars = ArrayUtil.rotate(ArrayUtil.charArrayFromLines(lines));
        return Arrays.stream(chars).map(String::new).toList();
    }

    public static List<String> diagonalLines(List<String> lines) {
        int newLineCount = lines.size() * 2 - 1;
        List<String> diagonals = new ArrayList<>(newLineCount);

        for(int i = 0; i < newLineCount; ++i) {
            StringBuilder sb = new StringBuilder();
            int charIndex = i;

            for(int lineIndex = 0; lineIndex < lines.size(); ++lineIndex) {
                String line = lines.get(lineIndex);
                if (line.length() > charIndex && charIndex >= 0) {
                    sb.append(line.charAt(charIndex));
                    --charIndex;
                } else {
                    --charIndex;
                }
            }

            diagonals.add(sb.toString());
        }

        return diagonals;
    }
}
