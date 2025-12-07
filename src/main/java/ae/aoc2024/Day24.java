package ae.aoc2024;

import ae.util.ListUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static ae.util.FileUtil.lines;

public class Day24 implements Day {

    public static void main(String[] args) throws IOException {
        Day24 day = new Day24();
        List<String> lines = lines("day25.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        LocksAndKeys lak = build(lines);
        //System.out.println(lak);
        return "" + lak.countFits();
    }

    @Override
    public String part2(final List<String> lines) {
        return "";
    }

    private LocksAndKeys build(final List<String> lines) {
        List<Key> keys = new ArrayList<>();
        List<Lock> locks = new ArrayList<>();
        for (List<String> schematics : ListUtil.splitOnEmpty(lines)) {
            if (isLock(schematics)) {
                locks.add(buildLock(schematics));
            } else {
                keys.add(buildKey(schematics));
            }

        }
        return new LocksAndKeys(keys, locks);
    }

    private Key buildKey(final List<String> schematics) {
        return new Key(doIt(schematics), schematics.size() - 2);
    }

    private Lock buildLock(final List<String> schematics) {
        return new Lock(doIt(schematics), schematics.size() - 2);
    }

    private int[] doIt(final List<String> schematics) {
        final int[] sizes = new int[schematics.getFirst().toCharArray().length];
        Arrays.fill(sizes, 0);
        for (int row=1; row< schematics.size()-1; ++row) {
            char[] chars = schematics.get(row).toCharArray();
            for (int col=0; col<chars.length; ++col) {
                if (chars[col] == '#') {
                    sizes[col]++;
                }
            }
        }
        return sizes;
    }

    /**
     * The locks are schematics that have the top row filled (#) and the bottom row empty (.);
     * the keys have the top row empty and the bottom row filled.
     */
    private boolean isLock(final List<String> schematics) {
        return schematics.getFirst().startsWith("#");
    }

    private record LocksAndKeys(List<Key> keys, List<Lock> locks) {
        public long countFits() {
            long result = 0;
            for (Lock lock : locks) {
                for (Key key : keys) {
                    if (key.fits(lock)) {
                        ++result;
                    }
                }
            }
            return result;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("-- Keys--").append(System.lineSeparator());
            for (Key key : keys) {
                sb.append(key).append(System.lineSeparator());
            }
            sb.append("-- Locks--").append(System.lineSeparator());
            for (Lock lock : locks) {
                sb.append(lock).append(System.lineSeparator());
            }
            return sb.toString();
        }
    }

    public static class Key {
        private final int[] heights;
        private final int height;
        private Key(int[] heights, int height) {
            this.heights = heights;
            this.height = height;
        }
        public boolean fits(final Lock lock) {
            if (this.height != lock.height) {
                throw new IllegalArgumentException("!");
            }
            for (int i=0; i<heights.length; ++i) {
                if (this.heights[i] + lock.heights[i] > height) {
                    return false;
                }
            }
            return true;
        }

        @Override
        public String toString() {
            return Arrays.toString(heights);
        }
    }

    public static class Lock {
        private final int[] heights;
        private final int height;
        private Lock(int[] heights, int height) {
            this.heights = heights;
            this.height = height;
        }

        @Override
        public String toString() {
            return Arrays.toString(heights);
        }
    }


}
