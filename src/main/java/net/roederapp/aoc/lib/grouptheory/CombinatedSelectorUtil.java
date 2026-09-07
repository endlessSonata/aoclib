package net.roederapp.aoc.lib.grouptheory;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class CombinatedSelectorUtil {

    public static <T> List<T> selectElementsFrom(List<T> elements, long selected) {
        List<T> out = new ArrayList<>();
        for(byte i = 0; i < elements.size(); i++) {
            if(((selected >> i) & 0x01) == 0x01) {
                out.add(elements.get(i));
            }
        }
        return out;
    }

    public static Stream<Long> selectableCombinationsOf(byte bitSize, byte maxBitsTrue, boolean parallel) {
        assert bitSize >= maxBitsTrue;
        assert bitSize <= 63;
        assert bitSize > 0;

        return iterateRecurse((byte) (maxBitsTrue - 1), bitSize, parallel, new byte[0])
            .map(b -> {
                long out = 0L;
                for (byte c : b) {
                    out += 1L << c;
                }
                return out;
            });
    }

    public static Stream<Long> selectableCombinationsOf(byte bitSize, byte startSize, byte endSize, boolean parallel, Predicate<Long> filter) {
        List<Stream<Long>> streams = new ArrayList<>(bitSize + 1);
        for(byte i = startSize; i <= endSize; i++) {
            streams.add(selectableCombinationsOf(bitSize, i, parallel));
        }

        Stream<Stream<Long>> outStream = parallel ? streams.parallelStream() : streams.stream();

        return outStream.flatMap(x -> x.filter(filter));
    }

    private static Stream<byte[]> iterateRecurse(byte layersRemaining, byte bitSize, boolean parallel, byte... previousVals) {
        byte i = previousVals.length == 0 ? 0 : (byte) (previousVals[previousVals.length - 1] + 1);
        byte layerMaxSize = (byte) (bitSize - layersRemaining);

        List<byte[]> output = new ArrayList<>(layerMaxSize - i);
        for(byte c = i; c < layerMaxSize; c++) {
            byte[] v = new byte[previousVals.length + 1];
            System.arraycopy(previousVals, 0, v, 0, previousVals.length);
            v[previousVals.length] = c;
            output.add(v);
        }

        Stream<byte[]> outStream = parallel ? output.parallelStream() : output.stream();

        if(layersRemaining == 0) {
            return outStream;
        }

        return outStream.flatMap(v -> iterateRecurse((byte) (layersRemaining - 1), bitSize, parallel, v));
    }
}
