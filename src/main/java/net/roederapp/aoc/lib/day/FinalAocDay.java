package net.roederapp.aoc.lib.day;

public abstract class FinalAocDay<Output> extends AocDay<Output, Object, String> {

    public void runDay() {
        DayRunner.runStandardDay(this, this::runDayOnInput);
    }

    public abstract Output runDayOnInput(String input);

    public Output runDayPart1OnInput(String input) {
        return this.runDayOnInput(input);
    }

    public Object runDayPart2OnInput(String input) {
        throw new RuntimeException("A final AOC day has no 2nd puzzle.");
    }
}
