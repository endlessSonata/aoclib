package net.roederapp.aoc.lib;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class GeneralUtil {
	public static <T> boolean arrContains(T search, T[] arr) {
		for(T i : arr) {
			if (i.equals(search)) {
				return true;
			}
		}

		return false;
	}

	public static char[][] convertTo2dArray(List<String> strings) {
		return strings.stream().map(String::toCharArray).toArray(char[][]::new);
	}

	public static boolean arrContains(char search, char[] arr) {
		for(char i : arr) {
			if (i == search) {
				return true;
			}
		}

		return false;
	}

	public static <T> boolean arraysAreIdentical(T[] a1, T[] a2) {
		if (a1.length != a2.length) {
			return false;
		} else {
			for(int i = 0; i < a1.length; ++i) {
				if (!a1[i].equals(a2[i])) {
					return false;
				}
			}

			return true;
		}
	}

	public static boolean arraysAreIdentical(int[] a1, int[] a2) {
		if (a1.length != a2.length) {
			return false;
		} else {
			for(int i = 0; i < a1.length; ++i) {
				if (a1[i] != a2[i]) {
					return false;
				}
			}

			return true;
		}
	}

	public static <T> List<T> dupe(List<T> in) {
		return new ArrayList<>(in);
	}

	public static <T> Set<T> dupe(Set<T> in){
        return new TreeSet<>(in);
	}
}
