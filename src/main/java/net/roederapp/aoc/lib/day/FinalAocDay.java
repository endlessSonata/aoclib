package net.roederapp.aoc.lib.day;

public abstract class FinalAocDay<Output> extends AocDay<Output, Object, String> {

    public void runDay() {
        DayRunner.runStandardDay(this, this::runDayOnInput);
    }

    public abstract Output runDayOnInput(String var1);

    public Output runDayPart1OnInput(String in) {
        return this.runDayOnInput(in);
    }

    public Object runDayPart2OnInput(String in) {
        throw new RuntimeException("A final AOC day has no 2nd puzzle.");
    }
}
