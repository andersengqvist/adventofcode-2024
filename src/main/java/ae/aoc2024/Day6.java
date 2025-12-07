package ae.aoc2024;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static ae.util.FileUtil.lines;

public class Day6 implements Day {

    public static void main(String[] args) throws IOException {
        Day6 day = new Day6();
        List<String> lines = lines("day6.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        char[][] room = buildRoom(lines);
        Guard guard = Guard.init(room);
        //printRoom(newRoom);
        while (guard.moveStep()) {
            //printRoom(newRoom);
        }
        //printRoom(newRoom);
        return "" + guard.countVisited();
    }

    @Override
    public String part2(final List<String> lines) {
        char[][] room = buildRoom(lines);
        long result = 0;
        for (int row=0; row<room.length; ++row) {
            for (int col=0; col<room[row].length; ++col) {
                if (room[row][col] == '.') {
                    char[][] newRoom = buildRoom(lines);
                    newRoom[row][col] = 'O';
                    if (isLoop(newRoom)) {
                        //printRoom(newRoom);
                        ++result;
                    }
                }
            }
        }
        return "" + result;
    }

    private boolean isLoop(final char[][] room) {
        Guard guard = Guard.init(room);
        while (guard.moveStep()) {
        }
        return guard.isInLoop();
    }

    private char[][] buildRoom(final List<String> lines) {
        char[][] result = new char[lines.size()][];
        for (int i=0; i< lines.size(); ++i) {
            result[i] = lines.get(i).toCharArray();
        }
        return result;
    }

    enum Direction {
        UP(-1, 0, '^'),
        RIGHT(0, 1, '>'),
        DOWN(1, 0, '⌄'),
        LEFT(0, -1, '<');
        private final int rowStep;
        private final int colStep;
        private final char symbol;

        Direction(int rowStep, int colStep, char symbol) {
            this.rowStep = rowStep;
            this.colStep = colStep;
            this.symbol = symbol;
        }

        public static Direction fromChar(final char c) {
            for (Direction dir : Direction.values()) {
                if (dir.symbol == c) {
                    return dir;
                }
            }
            return null;
        }

        public Direction rotate() {
            return switch (this) {
                case UP -> RIGHT;
                case RIGHT -> DOWN;
                case DOWN -> LEFT;
                case LEFT -> UP;
            };
        }
    }

    private record VisitedPosition(Direction dir, int row, int col) {}

    private static class Guard {
        private final char[][] room;
        private Direction dir;
        private int row;
        private int col;
        private final Set<VisitedPosition> visitedPositions = new HashSet<>();
        private boolean inLoop = false;

        public Guard(final char[][] room, final Direction dir, final int row, final int col) {
            this.room = room;
            this.dir = dir;
            this.row = row;
            this.col = col;
        }

        public static Guard init(final char[][] room) {
            for (int row=0; row<room.length; ++row) {
                for (int col=0; col<room[row].length; ++col) {
                    Direction dir = Direction.fromChar(room[row][col]);
                    if (dir != null) {
                        return new Guard(room, dir, row, col);
                    }
                }
            }
            throw new IllegalArgumentException("buuu");
        }

        public boolean moveStep() {
            if (inLoop) {
                return false;
            }
            room[row][col] = 'X';

            boolean visited = !visitedPositions.add(new VisitedPosition(dir, row, col));
            if (visited) {
                inLoop = true;
                return false;
            }

            int nextRow = row + dir.rowStep;
            int nextCol = col + dir.colStep;
            char nextChar = charAt(nextRow, nextCol);
            if (nextChar == '#' || nextChar == 'O') {
                dir = dir.rotate();
            } else {
                row = nextRow;
                col = nextCol;
            }

            if (nextChar == '0') {
                return false;
            }
            room[row][col] = dir.symbol;

            return true;
        }

        private char charAt(int row, int col) {
            if (isOutside(row, col)) {
                return '0';
            }
            return room[row][col];
        }

        private boolean isOutside(int row, int col) {
            return row < 0 || col < 0 || row >= room.length || col >= room[row].length;
        }

        public long countVisited() {
            long result = 0;
            for (int row=0; row<room.length; ++row) {
                for (int col=0; col<room[row].length; ++col) {
                    if (room[row][col] == 'X') {
                        ++result;
                    }
                }
            }
            return result;
        }

        public boolean isInLoop() {
            return inLoop;
        }
    }

    public void printRoom(char[][] room) {
        for (int row=0; row<room.length; ++row) {
            for (int col=0; col<room[row].length; ++col) {
                System.out.print(room[row][col]);
            }
            System.out.println();
        }
        System.out.println();
    }

}
