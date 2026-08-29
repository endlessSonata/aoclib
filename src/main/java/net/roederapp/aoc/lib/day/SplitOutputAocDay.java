package net.roederapp.aoc.lib.day;

public abstract class SplitOutputAocDay<OutputDay1, OutputDay2> extends AocDay<OutputDay1, OutputDay2, String> {
    public void runDay() {
        DayRunner.runStandardDay(this, this::runDayPart1OnInput, this::runDayPart2OnInput);
    }
}

