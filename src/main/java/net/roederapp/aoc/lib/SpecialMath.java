package net.roederapp.aoc.lib;

import org.apache.commons.lang3.tuple.Pair;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class SpecialMath {
	public static int gcd(int... in) {
		for(int i : in) {
			if(i == 0) {
				return 0;
			}
		}
		Map<Integer, Integer> factors = factors(in[0]);
		for(int i = 1; i < in.length; i++) {
			Map<Integer, Integer> newFactors = new TreeMap<Integer, Integer>();
			for(Entry<Integer, Integer> j : factors(in[i]).entrySet()) {
				if(factors.containsKey(j.getKey())) {
					newFactors.put(j.getKey(), Math.min(j.getValue(), factors.get(j.getKey())));
				}
			}
			factors = newFactors;
		}
		int o = 1;
		for(Entry<Integer, Integer> i : factors.entrySet()) {
			for(int j = 0; j < i.getValue(); j++) {
				o *= i.getKey();
			}
		}
		return o;
	}
	public static Map<Integer, Integer> factors(int i){
		Map<Integer, Integer> o = new TreeMap<Integer, Integer>();
		if(i == 1 || i == 0) {
			o.put(i, 1);
			return o;
		}
		int bi = i;
		int max = (int) Math.sqrt(i);
		for(int f = 2; f <= max; f++) {
			if(i % f == 0) {
				MapUtil.incrementMap(f, o);
				i /= f;
				f--;
			}
		}
		if(i == bi) {
			MapUtil.incrementMap(i, o);
			i = 1;
		}
		return o;
	}

	public static Set<Integer> distinctFactors(int i) {
		Set<Integer> o = new HashSet<>();
		if (i != 1 && i != 0) {
			int max = i / 2;

			for(int f = 2; f <= max; ++f) {
				if (i % f == 0) {
					o.add(f);
				}
			}

			return o;
		} else {
			o.add(1);
			return o;
		}
	}

	public static byte[] hash(String i, String algo) {
		MessageDigest md;
		try {
			md = MessageDigest.getInstance(algo.toUpperCase());
		} catch (NoSuchAlgorithmException e) {
			return null;
		}
		return md.digest(i.getBytes());
	}

	private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();

	public static String bytesToHex(byte[] bytes) {
	    char[] hexChars = new char[bytes.length * 2];
	    for (int j = 0; j < bytes.length; j++) {
	        int v = bytes[j] & 0xFF;
	        hexChars[j * 2] = HEX_ARRAY[v >>> 4];
	        hexChars[j * 2 + 1] = HEX_ARRAY[v & 0x0F];
	    }
	    return new String(hexChars);
	}

	private static int streamSolve(Stream<Integer> integerStream, int initialValue, BiConsumer<Integer, AtomicInteger> action) {
		AtomicInteger output = new AtomicInteger(initialValue);
		integerStream.forEach((x) -> action.accept(x, output));
		return output.intValue();
	}

	private static long streamSolveLong(Stream<Long> integerStream, long initialValue, BiConsumer<Long, AtomicLong> action) {
		AtomicLong output = new AtomicLong(initialValue);
		integerStream.forEach((x) -> action.accept(x, output));
		return output.longValue();
	}

	public static Stream<List<Boolean>> combinateBooleans(byte listLength) {
		if (listLength > 63) {
			throw new RuntimeException("Not enough bits");
		} else {
			return LongStream.range(0L, 1L << listLength).parallel().mapToObj((x) -> {
				List<Boolean> permutation = new ArrayList<>(listLength);

				for(byte i = 0; i < listLength; ++i) {
					permutation.add((x & 1L << i) != 0L);
				}

				return permutation;
			});
		}
	}

	public static List<Boolean> booleanListOf(boolean value, int length) {
		return IntStream.range(0, length).mapToObj((x) -> value).collect(Collectors.toCollection(ArrayList::new));
	}

	public static <T> List<T> appendAtListStart(T element, List<T> list) {
		ArrayList<T> result = new ArrayList<>();
		result.add(element);
		result.addAll(list);
		return result;
	}

	public static Stream<List<Boolean>> combinateBooleans(byte listLength, byte trueCount) {
		if (trueCount >= 0 && trueCount <= listLength) {
			if (listLength == trueCount) {
				return Stream.of(booleanListOf(true, listLength));
			} else if (trueCount == 0) {
				return Stream.of(booleanListOf(false, listLength));
			} else if (trueCount == 1) {
				return IntStream.range(0, listLength).parallel().mapToObj((truePosition) -> {
					List<Boolean> result = booleanListOf(false, listLength);
					result.set(truePosition, true);
					return result;
				});
			} else {
				List<List<Boolean>> result = combinateBooleans((byte)(listLength - 1), (byte)(trueCount - 1)).map((x) -> appendAtListStart(true, x)).collect(Collectors.toCollection(ArrayList::new));
				result.addAll(combinateBooleans((byte)(listLength - 1), trueCount).map((x) -> appendAtListStart(false, x)).collect(Collectors.toCollection(ArrayList::new)));
				return result.parallelStream();
			}
		} else {
			throw new RuntimeException("Bad Input");
		}
	}

	public static Pair<Long, Long> solveSystemOf2Equations(long a1, long b1, long c1, long a2, long b2, long c2) {
		long denominator = determinant(a1, b1, a2, b2);
		if (denominator == 0L) {
			return null;
		} else {
			long x = determinant(c1, b1, c2, b2) / denominator;
			long y = determinant(a1, c1, a2, c2) / denominator;
			return a1 * x + b1 * y == c1 && a2 * x + b2 * y == c2 ? Pair.of(x, y) : null;
		}
	}

	public static long determinant(long a, long b, long c, long d) {
		return a * d - c * b;
	}

	public static int factorial(int x) {
		assert x >= 0;
		if(x == 0 || x == 1) return 1;
		return x * factorial(x - 1);
	}

	public static int sumStream(Stream<Integer> integerStream) {
		return streamSolve(integerStream, 0, (x, sum) -> sum.addAndGet(x));
	}

	public static int productStream(Stream<Integer> integerStream) {
		return streamSolve(integerStream, 1, (x, product) -> product.set(product.get() * x));
	}

	public static int maxStream(Stream<Integer> integerStream) {
		return streamSolve(integerStream, Integer.MIN_VALUE, (x, max) -> max.set(x > max.get() ? x : max.get()));
	}

	public static int minStream(Stream<Integer> integerStream) {
		return streamSolve(integerStream, Integer.MAX_VALUE, (x, max) -> max.set(x < max.get() ? x : max.get()));
	}

	public static long sumStreamLong(Stream<Long> longStream) {
		return streamSolveLong(longStream, 0L, (x, sum) -> sum.addAndGet(x));
	}

	public static long productStreamLong(Stream<Long> longStream) {
		return streamSolveLong(longStream, 1L, (x, product) -> product.set(product.get() * x));
	}

	public static long maxStreamLong(Stream<Long> longStream) {
		return streamSolveLong(longStream, Long.MIN_VALUE, (x, max) -> max.set(x > max.get() ? x : max.get()));
	}

	public static long minStreamLong(Stream<Long> longStream) {
		return streamSolveLong(longStream, Long.MAX_VALUE, (x, max) -> max.set(x < max.get() ? x : max.get()));
	}
}
