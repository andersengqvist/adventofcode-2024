package ae.aoc2024;

import ae.util.ListUtil;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import static ae.util.FileUtil.lines;

public class Day15 implements Day {

    public static void main(String[] args) throws IOException {
        Day15 day = new Day15();
        List<String> lines = lines("day15.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        List<List<String>> splitted = ListUtil.splitOnEmpty(lines);
        Warehouse warehouse = build(splitted.getFirst());
        warehouse.print();

        String instructions = splitted
                .subList(1, splitted.size())
                .stream()
                .flatMap(Collection::stream)
                .collect(Collectors.joining());
        System.out.println(instructions);

        for (char dir : instructions.toCharArray()) {
            warehouse.moveRobot(dir);
        }
        warehouse.print();
        return "" + warehouse.gpsSum();
    }

    @Override
    public String part2(final List<String> lines) {
        List<List<String>> splitted = ListUtil.splitOnEmpty(lines);
        Warehouse warehouse = build2(splitted.getFirst());
        warehouse.print();

        String instructions = splitted
                .subList(1, splitted.size())
                .stream()
                .flatMap(Collection::stream)
                .collect(Collectors.joining());
        System.out.println(instructions);

        for (char dir : instructions.toCharArray()) {
            warehouse.moveRobot(dir);
        }
        warehouse.print();
        return "" + warehouse.gpsSum();
    }

    private static Warehouse build(List<String> lines) {
        char[][] plan = new char[lines.size()][];
        int roboRow = -1;
        int roboCol = -1;
        for (int row=0; row<lines.size(); ++row) {
            plan[row] = lines.get(row).toCharArray();
            for (int col=0; col<plan[row].length; ++col) {
                if (plan[row][col] == Warehouse.ROBOT) {
                    roboRow = row;
                    roboCol = col;
                }
            }
        }
        return new Warehouse(plan, roboRow, roboCol);
    }

    private static Warehouse build2(List<String> lines) {
        char[][] plan = new char[lines.size()][];
        int roboRow = -1;
        int roboCol = -1;
        for (int row=0; row<lines.size(); ++row) {
            char[] chars = lines.get(row).toCharArray();
            plan[row] = new char[chars.length * 2];
            // If the tile is #, the new map contains ## instead.
            // If the tile is O, the new map contains [] instead.
            // If the tile is ., the new map contains .. instead.
            // If the tile is @, the new map contains @. instead.
            for (int col=0; col<chars.length; ++col) {
                if (chars[col] == Warehouse.WALL) {
                    plan[row][2*col] = Warehouse.WALL;
                    plan[row][2*col+1] = Warehouse.WALL;
                } else if (chars[col] == Warehouse.BOX) {
                    plan[row][2*col] = Warehouse.BIG_BOX_BEGIN;
                    plan[row][2*col+1] = Warehouse.BIG_BOX_END;
                } else if (chars[col] == Warehouse.FLOOR) {
                    plan[row][2*col] = Warehouse.FLOOR;
                    plan[row][2*col+1] = Warehouse.FLOOR;
                } else if (chars[col] == Warehouse.ROBOT) {
                    plan[row][2*col] = Warehouse.ROBOT;
                    plan[row][2*col+1] = Warehouse.FLOOR;
                    roboRow = row;
                    roboCol = 2*col;
                } else {
                    throw new IllegalArgumentException("Unknown: " + chars[col]);
                }
            }
        }
        return new Warehouse(plan, roboRow, roboCol);
    }

    private enum Direction {
        LEFT('<', 0, -1),
        UP('^', -1, 0),
        RIGHT('>', 0, 1),
        DOWN('v', 1, 0);
        final char dir;
        final int dR;
        final int dC;

        Direction(char dir, int dR, int dC) {
            this.dir = dir;
            this.dR = dR;
            this.dC = dC;
        }

        public static Direction from(char dir) {
            for (Direction d : Direction.values()) {
                if (d.dir == dir) {
                    return d;
                }
            }
            throw new IllegalArgumentException("Unknow nirection " + dir);
        }
    }

    private static final class Warehouse {
        private final char[][] plan;
        private int roboRow;
        private int roboCol;
        private static final char WALL = '#';
        private static final char ROBOT = '@';
        private static final char BOX = 'O';
        private static final char BIG_BOX_BEGIN = '[';
        private static final char BIG_BOX_END = ']';
        private static final char FLOOR = '.';

        private Warehouse(char[][] plan, int roboRow, int roboCol) {
            this.plan = plan;
            this.roboRow = roboRow;
            this.roboCol = roboCol;
        }

        public void moveRobot(char direction) {
            Direction dir = Direction.from(direction);
            if (canMove(this.roboRow, this.roboCol, dir.dR, dir.dC)) {
                move(this.roboRow, this.roboCol, dir.dR, dir.dC);
                this.roboRow += dir.dR;
                this.roboCol += dir.dC;
            }
        }

        private boolean canMove(int row, int col, int rV, int cV) {
            char from = this.plan[row][col];
            if (from != ROBOT && from != BOX && from != BIG_BOX_BEGIN && from != BIG_BOX_END) {
                throw new IllegalArgumentException("Can't move " + from);
            }
            char to = this.plan[row + rV][col + cV];
            if (to == FLOOR) {
                return true;
            } else if (to == BOX) {
                return canMove(row + rV, col + cV, rV, cV);
            } else if (to == BIG_BOX_BEGIN) {
                if (rV != 0) {
                    return canMove(row + rV, col + cV, rV, cV)
                            && canMove(row + rV, col + cV + 1, rV, cV) ;
                } else {
                    return canMove(row + rV, col + cV, rV, cV);
                }
            } else if (to == BIG_BOX_END) {
                if (rV != 0) {
                    return canMove(row + rV, col + cV, rV, cV)
                            && canMove(row + rV, col + cV - 1, rV, cV) ;
                } else {
                    return canMove(row + rV, col + cV, rV, cV);
                }
            } else if (to == WALL) {
                return false;
            } else {
                throw new IllegalArgumentException("WTF is " + to);
            }
        }

        private void move(int row, int col, int rV, int cV) {
            char from = this.plan[row][col];
            if (from != ROBOT && from != BOX && from != BIG_BOX_BEGIN && from != BIG_BOX_END) {
                throw new IllegalArgumentException("Can't move " + from);
            }
            char to = this.plan[row + rV][col + cV];
            if (to == FLOOR) {
                // Just move
            } else if (to == BOX) {
                move(row + rV, col + cV, rV, cV);
            } else if (to == BIG_BOX_BEGIN) {
                move(row + rV, col + cV, rV, cV);
                if (rV != 0) {
                    move(row + rV, col + cV + 1, rV, cV);
                }
            } else if (to == BIG_BOX_END) {
                move(row + rV, col + cV, rV, cV);
                if (rV != 0) {
                    move(row + rV, col + cV - 1, rV, cV);
                }
            } else {
                throw new IllegalArgumentException("Can't move to " + to);
            }
            this.plan[row + rV][col + cV] = from;
            this.plan[row][col] = FLOOR;
        }

        public long gpsSum() {
            long result = 0;
            for (int row=0; row<plan.length; ++row) {
                for (int col=0; col<plan[row].length; ++col) {
                    char thing = this.plan[row][col];
                    if (thing == BOX || thing == BIG_BOX_BEGIN) {
                        result += 100L * row + col;
                    }
                }
            }
            return result;
        }

        public void print() {
            for (char[] row : plan) {
                for (char c : row) {
                    System.out.print(c);
                }
                System.out.println();
            }
        }
    }
}
