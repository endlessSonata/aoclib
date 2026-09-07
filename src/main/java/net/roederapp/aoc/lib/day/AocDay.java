package net.roederapp.aoc.lib.day;

public abstract class AocDay<OutputDay1, OutputDay2, Input> implements Comparable<AocDay<?, ?, ?>> {
    public AocDay() {
    }

    public abstract void runDay();

    public abstract OutputDay1 runDayPart1OnInput(Input input);

    public abstract OutputDay2 runDayPart2OnInput(Input input);

    public abstract int dayNumber();

    private String formattedDayNumber() {
        return this.dayNumber() > 9 ? String.valueOf(this.dayNumber()) : "0" + this.dayNumber();
    }

    public String rootInputFile() {
        return "Input" + this.formattedDayNumber();
    }

    public String dayInputFile() {
        return "src/main/resources/" + this.rootInputFile();
    }

    public String dayTestInputFile() {
        return "src/test/resources/Test" + this.rootInputFile();
    }

    public int compareTo(AocDay<?, ?, ?> that) {
        return this.dayNumber() - that.dayNumber();
    }
}
