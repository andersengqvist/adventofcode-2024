package ae.aoc2024;

import java.io.IOException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static ae.util.FileUtil.lines;

public class Day3 implements Day {

    private static final Pattern PATTERN = Pattern.compile("mul\\((\\d{1,3}),(\\d{1,3})\\)");

    public static void main(String[] args) throws IOException {
        Day3 day = new Day3();
        List<String> lines = lines("day3.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }
    @Override
    public String part1(final List<String> lines) {
        long result = 0;
        for (String line : lines) {
            result += calcMul(line);
        }
        return "" + result;
    }

    @Override
    public String part2(final List<String> lines) {
        return "" + calcDo(String.join("", lines));
    }

    private long calcMul(String line) {
        long result = 0;
        Matcher m = PATTERN.matcher(line);
        while (m.find()) {
            result += Long.parseLong(m.group(1)) * Long.parseLong(m.group(2));
        }
        return result;
    }

    private long calcDo(String line) {
        StringBuilder doLine = new StringBuilder();
        int doIndex = 0;
        while (doIndex >= 0 && doIndex < line.length()) {
            int dontIndex = line.indexOf("don't()", doIndex);
            if (dontIndex < 0) {
                // We are at the end of the line
                doLine.append(line, doIndex, line.length());
                doIndex = line.length();
            } else {
                doLine.append(line, doIndex, dontIndex);
                doIndex = line.indexOf("do()", dontIndex);
            }
        }
        return calcMul(doLine.toString());
    }

}
