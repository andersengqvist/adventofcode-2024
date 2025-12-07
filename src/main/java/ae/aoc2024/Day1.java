package ae.aoc2024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static ae.util.FileUtil.lines;

public class Day1 implements Day {

    public static void main(String[] args) throws IOException {
        Day1 day = new Day1();
        List<String> lines = lines("day1.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        ArrayList<Long> l1 = new ArrayList<>(lines.size());
        ArrayList<Long> l2 = new ArrayList<>(lines.size());
        mupp(lines, l1, l2);

        long result = 0;
        for (int i=0; i<l1.size(); ++i) {
            result += Math.abs(l1.get(i) - l2.get(i));
        }
        return "" + result;
    }

    @Override
    public String part2(final List<String> lines) {
        ArrayList<Long> l1 = new ArrayList<>(lines.size());
        Map<Long, Long> l2 = new HashMap<>(lines.size());
        mupp(lines, l1, l2);

        long result = 0;
        for (int i=0; i<l1.size(); ++i) {
            long apa = l1.get(i);
            result += apa * l2.getOrDefault(apa, 0L);
        }
        return "" + result;
    }

    private void mupp(final List<String> lines, final ArrayList<Long> l1, final ArrayList<Long> l2) {
        for(String line : lines) {
            String[] arr = line.split("\\s+");
            if (arr.length == 2) {
                l1.add(Long.parseLong(arr[0].trim()));
                l2.add(Long.parseLong(arr[1].trim()));
            }
        }
        Collections.sort(l1);
        Collections.sort(l2);
    }

    private void mupp(final List<String> lines, final ArrayList<Long> l1, final Map<Long, Long> l2) {
        for(String line : lines) {
            String[] arr = line.split("\\s+");
            if (arr.length == 2) {
                l1.add(Long.parseLong(arr[0].trim()));
                l2.compute(Long.parseLong(arr[1].trim()), (k, v) -> v != null ? v + 1L : 1L);
            }
        }
    }

}
