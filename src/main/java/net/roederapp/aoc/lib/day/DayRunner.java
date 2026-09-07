package net.roederapp.aoc.lib.day;

import com.google.common.reflect.ClassPath;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.roederapp.aoc.lib.ResourceHelper;

public class DayRunner {
    private static final String PACKAGE_BASE = "net.roederapp.aoc.year";

    public static void runFromMain(int year, String[] args) {
        runDays(year, Arrays.stream(args).map(Integer::parseInt).toArray((x$0) -> new Integer[x$0]));
    }

    @SafeVarargs
    static <Output> void runStandardDay(AocDay<?, ?, String> day, Function<String, Output>... runDayMethod) {
        System.out.println("Day: " + day.dayNumber());
        Optional<String> inFileOpt = ResourceHelper.listFileResources().stream().filter((y) -> !y.contains("Test")).filter((x) -> x.endsWith(day.rootInputFile())).findFirst();

        String userDir = System.getProperty("user.dir");
        if (inFileOpt.isPresent()) {
            String file = inFileOpt.get().equals(day.rootInputFile()) ? userDir + "/" + inFileOpt.get() : inFileOpt.get();
            Arrays.stream(runDayMethod).forEach((x) -> System.out.println(x.apply(file)));
        } else {
            System.err.println("File not found: " + userDir + "/" + day.rootInputFile());
        }

    }

    public static void runDays(int year, Integer... days) {
        List<AocDay<?, ?, ?>> aocDays;
        try {
            aocDays = getDayInstancesForYear(PACKAGE_BASE + year);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException();
        }

        Collections.sort(aocDays);
        if (days.length == 0) {
            aocDays.forEach(AocDay::runDay);
        } else {
            Stream<Integer> dayStream = Arrays.stream(days).map((x) -> x - 1);
            Objects.requireNonNull(aocDays);
            dayStream.map(aocDays::get).forEach(AocDay::runDay);
        }

    }

    private static List<AocDay<?, ?, ?>> getDayInstancesForYear(String packageName) throws IOException {
        Stream<Class<?>> dayStream = ClassPath.from(ClassLoader.getSystemClassLoader()).getAllClasses().stream().filter((clazz) -> clazz.getPackageName().equalsIgnoreCase(packageName)).map(ClassPath.ClassInfo::load);
        return dayStream.filter(AocDay.class::isAssignableFrom).map((x) -> {
            try {
                return (AocDay<?, ?, ?>) x.getConstructors()[0].newInstance();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }).filter(Objects::nonNull).collect(Collectors.toList());
    }
}
