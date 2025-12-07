package ae.aoc2024;

import ae.util.WrapAround;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static ae.util.FileUtil.lines;

public class Day14 implements Day {

    public static void main(String[] args) throws IOException {
        Day14 day = new Day14();
        List<String> lines = lines("day14.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        return "" + part1(lines, 101, 103, 100);
    }

    public long part1(final List<String> lines, int sizeX, int sizeY, int times) {
        int halfX = sizeX / 2;
        int halfY = sizeY / 2;
        final Map<Quadrant, List<Robot>> collected = parse(lines).stream()
                .peek(r -> r.move(sizeX, sizeY, times))
                .collect(Collectors.groupingBy(r -> findSquare(r, halfX, halfY)));
        return collected
                .entrySet()
                .stream()
                .mapToLong(e -> e.getKey().isValid() ? e.getValue().size() : 1)
                .reduce(1L, (l1, l2) -> l1 * l2);
    }

    private Quadrant findSquare(final Robot r, final int halfX, final int halfY) {
        return new Quadrant(Integer.compare(r.pX, halfX), Integer.compare(r.pY, halfY));
    }

    private record Quadrant(int x, int y) {
        public Quadrant {
            if (x < -1 || x > 1) {
                throw new IllegalArgumentException("x = " + x);
            }
            if (y < -1 || y > 1) {
                throw new IllegalArgumentException("y = " + y);
            }
        }
        public boolean isValid() {
            return x != 0 && y != 0;
        }
    }

    @Override
    public String part2(final List<String> lines) {
        return "" + part2(lines, 101, 103);
    }

    public long part2(final List<String> lines, int sizeX, int sizeY) {
        List<Robot> robots = parse(lines);
        for (int second = 1; second<sizeX*sizeY; ++second) {
            move(robots, sizeX, sizeY);
            Set<Pos> robotPos = findPos(robots);
            if (isTree(robotPos, sizeX, sizeY)) {
                print(second, robotPos, sizeX, sizeY);
            }
        }
        return 7;
    }

    private boolean isTree(Collection<Pos> robotPos, int sizeX, int sizeY) {
        int hits = 0;
        for (int row=0; row<sizeY; ++row) {
            for (int col=0; col<sizeX; ++col) {
                if (robotPos.contains(new Pos(col, row))) {
                    int lineLen = 0;
                    for (int col2=col+1; col2<sizeX; ++col2) {
                        col = col2;
                        if (robotPos.contains(new Pos(col2, row))) {
                            ++lineLen;
                        } else {
                            break;
                        }
                    }
                    if (lineLen > 5) {
                        ++hits;
                    }
                }
            }
        }
        return hits > 10;
    }

    private void move(Collection<Robot> robots, int sizeX, int sizeY) {
        robots.forEach(r -> r.move(sizeX, sizeY));
    }

    private Set<Pos> findPos(final List<Robot> robots) {
        return robots.stream().map(r -> new Pos(r.pX, r.pY)).collect(Collectors.toSet());
    }

    private List<Robot> parse(final List<String> lines) {
        return lines.stream().map(this::build).toList();
    }

    private static final Pattern RPAT = Pattern.compile("p=(-?\\d+),(-?\\d+) v=(-?\\d+),(-?\\d+)");
    private Robot build(String line) {
        Matcher m = RPAT.matcher(line.trim());
        if (m.find()) {
            return new Robot(
                    Integer.parseInt(m.group(1)),
                    Integer.parseInt(m.group(2)),
                    Integer.parseInt(m.group(3)),
                    Integer.parseInt(m.group(4))
            );
        }
        throw new IllegalArgumentException(line);
    }
    private static class Robot {
        private int pX;
        private int pY;
        private final int vX;
        private final int vY;

        private Robot(int pX, int pY, int vX, int vY) {
            this.pX = pX;
            this.pY = pY;
            this.vX = vX;
            this.vY = vY;
        }

        public void move(final int sizeX,
                          final int sizeY) {
            pX = WrapAround.step(pX, vX, sizeX);
            pY = WrapAround.step(pY, vY, sizeY);
        }

        public void move(final int sizeX,
                          final int sizeY,
                          final int times) {
            pX = WrapAround.stepTimes(pX, vX, sizeX, times);
            pY = WrapAround.stepTimes(pY, vY, sizeY, times);
        }
    }

    private void print(int second, Collection<Pos> robotPos, int x, int y) {
        System.out.println("Second: " + second);
        for (int row=0; row<y; ++row) {
            for (int col=0; col<x; ++col) {
                if (robotPos.contains(new Pos(col, row))) {
                    System.out.print('x');
                } else {
                    System.out.print('.');
                }
            }
            System.out.println();
        }
    }

    private record Pos(int x, int y) {
    }

}
