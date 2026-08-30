package net.roederapp.aoc.lib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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

	public static <T> Stream<List<T>> permutationsOf(Set<T> of) {
		if(of.isEmpty()) {
			return Stream.of();
		} else if(of.size() == 1) {
			return Stream.of(List.of(of.stream().findFirst().get()));
		} else if(of.size() == 2) {
			TwoSet<T> pair = new TwoSet<>(of);
			return Stream.of(List.of(pair.item1, pair.item2), List.of(pair.item2, pair.item1));
		}

		return of.parallelStream()
				.flatMap(x -> {
					Set<T> ofMinus = of.stream().filter(y -> !x.equals(y)).collect(Collectors.toSet());
					return permutationsOf(ofMinus)
							.map(y -> {
								List<T> nextLayer = new ArrayList<>(y.size() + 1);
								nextLayer.add(x);
								nextLayer.addAll(y);
								return nextLayer;
							});
				});
	}

	public static <T> Stream<Map<T, Integer>> combinationsOf(List<T> of) {
		if(of.isEmpty()) {
			return Stream.of(Map.of());
		} else if(of.size() == 1) {
			return Stream.of(
					Map.of(),
					Map.of(of.stream().findFirst().get(), 1)
			);
		} else if(of.size() == 2) {
			TwoSet<T> pair = new TwoSet<>(of);
			if(pair.bothElementsAreEqual()) {
				return Stream.of(
						Map.of(),
						Map.of(pair.item1, 1),
						Map.of(pair.item1, 2)
				);
			}

			return Stream.of(
					Map.of(),
					Map.of(pair.item1, 1),
					Map.of(pair.item2, 1),
					Map.of(pair.item1, 1, pair.item2, 1)
			);
		}

		return SpecialMath.combinateBooleans((byte) of.size())
				.map(x -> {
					Map<T, Integer> combination = new HashMap<>();
					for(int i = 0; i < x.size(); i++) {
						if(x.get(i)) {
							combination.putIfAbsent(of.get(i), 0);
							combination.compute(of.get(i), (k, v) -> v + 1);
						}
					}
					return combination;
				});
	}
}
