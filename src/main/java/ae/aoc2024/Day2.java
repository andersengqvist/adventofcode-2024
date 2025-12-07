package ae.aoc2024;

import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Stream;

import static ae.util.FileUtil.lines;

public class Day2 implements Day {
    public static void main(String[] args) throws IOException {
        Day2 day = new Day2();
        List<String> lines = lines("day2.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }
    @Override
    public String part1(final List<String> lines) {
        return "" + lines.stream()
                .map(line -> toReport(line, Report1::new))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .filter(Report::isSafe)
                .count();
    }

    @Override
    public String part2(final List<String> lines) {
        return "" + lines.stream()
                .map(line -> toReport(line, Report2::new))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .filter(Report::isSafe)
                .count();
    }

    private Optional<Report> toReport(final String line, Function<List<Long>, ? extends Report> reportGenerator) {
        if (StringUtils.isNotBlank(line)) {
            List<Long> levels = Stream.of(line.split("\\s+"))
                    .map(String::trim)
                    .filter(StringUtils::isNotBlank)
                    .map(Long::parseLong)
                    .toList();
            if (!levels.isEmpty()) {
                return Optional.of(reportGenerator.apply(levels));
            }
        }
        return Optional.empty();
    }

    private interface Report {
        boolean isSafe();
    }

    private record Report1(List<Long> levels) implements Report{
        @Override
        public boolean isSafe() {
            MyStuff m = new InitCondition();
            for (Long level : levels) {
                m = m.inspect(level);
            }
            //System.out.println();
            return m.isValid();
        }
    }

    private record Report2(List<Long> levels) implements Report{
        @Override
        public boolean isSafe() {
            //System.out.println("-------------------");
            for (int i=levels().size(); i>=0; --i) {
                MyStuff m = new InitCondition();
                for (int j=0; j<levels().size(); ++j) {
                    if (j != i) {
                        m = m.inspect(levels.get(j));
                    }
                }
                //System.out.println();
                if (m.isValid()) {
                    //System.out.println("Returning true");
                    return true;
                }
            }
            //System.out.println("Returning false");
            return false;
        }
    }

    private static abstract class MyStuff {
        public abstract MyStuff inspect(final long level);
        public abstract boolean isValid();
    }

    private static class InitCondition extends MyStuff {
        @Override
        public MyStuff inspect(final long m) {
            //System.out.println("Begin " + m);
            return new Valid(m);
        }
        @Override
        public boolean isValid() {
            return false;
        }
    }

    private static class Valid extends MyStuff {
        private long lastValue;
        private long diff;

        private Valid(long initValue) {
            this.lastValue = initValue;
            this.diff = 0;
        }
        @Override
        public MyStuff inspect(final long m) {
            long newDiff = m - lastValue;
            //System.out.print("Next " + m + ", diff " + newDiff);
            if ((diff >= 0 && newDiff > 0 && newDiff < 4) || (diff <= 0 && newDiff < 0 && newDiff > -4)) {
                //System.out.println(", valid");
                lastValue = m;
                diff = newDiff;
                return this;
            } else {
                //System.out.println(", invalid");
                return new Invalid();
            }
        }
        @Override
        public boolean isValid() {
            return true;
        }
    }

    private static class Invalid extends MyStuff {
        @Override
        public MyStuff inspect(final long m) {
            return this;
        }
        @Override
        public boolean isValid() {
            return false;
        }
    }

}
