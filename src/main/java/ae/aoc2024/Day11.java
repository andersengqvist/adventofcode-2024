package ae.aoc2024;

import java.io.IOException;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static ae.util.FileUtil.lines;

public class Day11 implements Day {

    public static void main(String[] args) throws IOException {
        Day11 day = new Day11();
        List<String> lines = lines("day11.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        return "" + part(lines.getFirst(), 25);
    }

    @Override
    public String part2(final List<String> lines) {
        return "" + part(lines.getFirst(), 75);
    }

    public long part(final String line, int times) {
        String[] splitted = line.trim().split("\\s+");
        MemoryMap memoryMap = new MemoryMap();
        long result = 0;
        for (final String s : splitted) {
            result += memoryMap.countSplit(s.trim(), times);
        }
        return result;
    }

    private static class MemoryMap {
        private final Map<Key, Long> mm = new HashMap<>();

        private long countSplit(String num, int timesLeft) {
            if (timesLeft == 0) {
                return 1;
            } else {
                Key key = new Key(num, timesLeft);
                if (mm.containsKey(key)) {
                    return mm.get(key);
                }
                if ("0".equals(num)) {
                    long result = countSplit("1", timesLeft - 1);
                    return mem(key, result);
                } else if (num.length() % 2 == 0) {
                    int mid = num.length() / 2;
                    String begin = num.substring(0, mid);
                    while (mid < num.length() - 1 && num.charAt(mid) == '0') {
                        ++mid;
                    }
                    String end = num.substring(mid);

                    long result1 = countSplit(begin, timesLeft - 1);
                    long result2 = countSplit(end, timesLeft - 1);
                    long result = result1 + result2;
                    return mem(key, result);
                } else {
                    String newNum = (new BigInteger(num).multiply(new BigInteger("2024"))).toString();
                    long result = countSplit(newNum, timesLeft - 1);
                    return mem(key, result);
                }
            }
        }

        private long mem(Key key, long result) {
            if (result < 0) {
                throw new IllegalArgumentException(result + " cannot be negative");
            }
            mm.put(key, result);
            return result;
        }
    }

    private record Key(String num, int timesLeft) { }
}
