package ae.aoc2024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static ae.util.FileUtil.lines;

public class Day4 implements Day {

    public static void main(String[] args) throws IOException {
        Day4 day = new Day4();
        List<String> lines = lines("day4.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }
    @Override
    public String part1(final List<String> lines) {
        char[][] grid = toGrid(lines);
        List<GridFinder> lists = new ArrayList<>();
        lists.add(new GridFinder(grid, 0, 1));
        lists.add(new GridFinder(grid, 1, 1));
        lists.add(new GridFinder(grid, 1, 0));
        lists.add(new GridFinder(grid, 1, -1));
        lists.add(new GridFinder(grid, 0, -1));
        lists.add(new GridFinder(grid, -1, -1));
        lists.add(new GridFinder(grid, -1, 0));
        lists.add(new GridFinder(grid, -1, 1));
        char[] needle = new char[] { 'X', 'M', 'A', 'S' };
        long result = lists.stream().mapToLong(g -> g.findOccurences(needle)).sum();

        return "" + result;
    }

    @Override
    public String part2(final List<String> lines) {
        char[][] grid = toGrid(lines);
        XMasFinder f = new XMasFinder(grid);
        return "" + f.findOccurences();
    }

    private char[][] toGrid(final List<String> lines) {
        char[][] result = new char[lines.size()][];
        for (int i=0; i< lines.size(); ++i) {
            result[i] = lines.get(i).toCharArray();
        }
        return result;
    }

    private static class GridFinder {
        private final char[][] grid;
        private final int rowMult;
        private final int colMult;

        public GridFinder(char[][] grid, int rowMult, int colMult) {
            this.grid = grid;
            this.rowMult = rowMult;
            this.colMult = colMult;
        }

        public long findOccurences(final char[] needle) {
            long result = 0;
            for (int row=0; row<grid.length; ++row) {
                for (int col=0; col<grid[row].length; ++col) {
                    result += find(row, col, needle);
                }
            }
            return result;
        }

        private long find(final int row, final int col, final char[] needle) {
            for (int i=0; i<needle.length; ++i) {
                if (get(row + (i * rowMult), col + (i * colMult)) != needle[i]) {
                    return 0;
                }
            }
            return 1;
        }

        private char get(int row, int col) {
            if (row < 0 || col < 0 || row >= grid.length || col >= grid[row].length) {
                return '.';
            }
            return grid[row][col];
        }
    }

    private static class XMasFinder {
        private final char[][] grid;

        private XMasFinder(char[][] grid) {
            this.grid = grid;
        }

        public long findOccurences() {
            long result = 0;
            for (int row=0; row<grid.length; ++row) {
                for (int col=0; col<grid[row].length; ++col) {
                    result += find(row, col);
                }
            }
            return result;
        }

        private long find(final int row, final int col) {
            final char c1 = get(row, col);
            final char c2 = get(row + 1, col + 1);
            final char c3 = get(row + 2, col + 2);
            if ((c1 == 'M' && c2== 'A' && c3 == 'S') || (c1 == 'S' && c2== 'A' && c3 == 'M')) {
                return find2(row + 2, col);
            }
            return 0;
        }

        private long find2(final int row, final int col) {
            final char c1 = get(row, col);
            final char c2 = get(row - 1, col + 1);
            final char c3 = get(row - 2, col + 2);
            if ((c1 == 'M' && c2== 'A' && c3 == 'S') || (c1 == 'S' && c2== 'A' && c3 == 'M')) {
                return 1;
            }
            return 0;
        }

        private char get(int row, int col) {
            if (row < 0 || col < 0 || row >= grid.length || col >= grid[row].length) {
                return '.';
            }
            return grid[row][col];
        }
    }
}
