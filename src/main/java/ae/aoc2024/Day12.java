package ae.aoc2024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static ae.util.FileUtil.lines;

public class Day12 implements Day {

    public static void main(String[] args) throws IOException {
        Day12 day = new Day12();
        List<String> lines = lines("day12.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        List<Region> regions = build(lines);
        return "" + regions.stream().mapToLong(r -> ((long) r.area()) * r.perimeter()).sum();
    }

    @Override
    public String part2(final List<String> lines) {
        List<Region> regions = build(lines);
        //for (Region r : regions) {
        //    System.out.println("Region " + r.symbol + " has area " + r.area() + " and sides " + r.sides());
        //}
        return "" + regions.stream().mapToLong(r -> ((long) r.area()) * r.sides()).sum();
    }

    private void print(Region region) {
        System.out.printf("Region %s, area: %s, perimeter: %s%n", region.symbol, region.area(), region.perimeter());
    }

    private List<Region> build(List<String> lines) {
        Map<Character, List<Region>> plotMap = new HashMap<>();
        for (int row=0; row<lines.size(); ++row) {
            char[] line = lines.get(row).toCharArray();
            for (int col=0; col<line.length; ++col) {
                char symbol = line[col];
                List<Region> regions = plotMap.computeIfAbsent(symbol, c -> new ArrayList<>());
                add(regions, symbol, new Plot(row, col));
            }
        }
        List<Region> result = new ArrayList<>();
        for (List<Region> regions : plotMap.values()) {
            result.addAll(merge(regions));
        }
        return result;
    }

    private void add(List<Region> regions, char symbol, Plot plot) {
        boolean found = false;
        for (Region region : regions) {
            if (region.isNeighbour(plot)) {
                region.add(plot);
                found = true;
                break;
            }
        }
        if (!found) {
            //System.out.println("No region found for " + symbol + " at " + plot + ", creating new");
            Region region = new Region(symbol);
            region.add(plot);
            regions.add(region);
        }
    }

    private List<Region> merge(List<Region> regions) {
        boolean cont = true;
        while (cont) {
            cont = false;
            OUTER:
            for (int i=0; i<regions.size(); ++i) {
                for (int j=i+1; j<regions.size(); ++j) {
                    Region r1 = regions.get(i);
                    Region r2 = regions.get(j);
                    if (r1.canMerge(r2)) {
                        r1.merge(r2);
                        regions.remove(j);
                        cont = true;
                        break OUTER;
                    }
                }
            }
        }

        return regions;
    }

    private static class Region {
        private final Set<Plot> plots = new HashSet<>();
        private final Set<Plot> neighbours = new HashSet<>();
        private final char symbol;

        private Region(char symbol) {
            this.symbol = symbol;
        }

        public void add(Plot plot) {
            plots.add(plot);
            neighbours.remove(plot);
            for (Plot n : plot.neighbours()) {
                if (!plots.contains(n)) {
                    neighbours.add(n);
                }
            }
        }

        public boolean canMerge(Region other) {
            for (Plot plot : plots) {
                if (other.neighbours.contains(plot)) {
                    return true;
                }
            }
            return false;
        }

        public void merge(Region other) {
            for (Plot p : other.plots) {
                add(p);
            }
        }

        public boolean isNeighbour(Plot plot) {
            if (plots.isEmpty()) {
                return true; // Not really true, but well...
            }
            return neighbours.contains(plot);
        }

        public int area() {
            return plots.size();
        }

        public int perimeter() {
            int result = 0;
            for (Plot p : plots) {
                for (Plot n : p.neighbours()) {
                    if (neighbours.contains(n)) {
                        ++result;
                    }
                }
            }
            return result;
        }

        public int sides() {
            Set<Side> northSides = new HashSet<>();
            Set<Side> southSides = new HashSet<>();
            Set<Side> westSides = new HashSet<>();
            Set<Side> eastSides = new HashSet<>();
            for (Plot p : plots) {
                addSide(northSides, p.row()-1, p.col(), Direction.NORTH);
                addSide(southSides, p.row()+1, p.col(), Direction.SOUTH);
                addSide(westSides, p.row(), p.col()-1, Direction.WEST);
                addSide(eastSides, p.row(), p.col()+1, Direction.EAST);
            }
            return countSides(northSides)
                    + countSides(southSides)
                    + countSides(westSides)
                    + countSides(eastSides);
        }

        private int countSides(final Set<Side> sides) {
            ArrayList<Side> s = new ArrayList<>(sides);
            boolean cont = true;
            while (cont) {
                cont = false;
                OUTER:
                for (int i = 0; i < s.size(); ++i) {
                    for (int j = i + 1; j < s.size(); ++j) {
                        Side r1 = s.get(i);
                        Side r2 = s.get(j);
                        if (r1.canMerge(r2)) {
                            s.set(i, r1.merge(r2));
                            s.remove(j);
                            cont = true;
                            break OUTER;
                        }
                    }
                }
            }

            return s.size();
        }

        private void addSide(final Collection<Side> sides, final int row, final int col, final Direction direction) {
            if (!plots.contains(new Plot(row, col))) {
                Side side = new Side(row, col, 1, direction);
                //System.out.println("Adding side " + side);
                sides.add(side);
            }
        }
    }

    enum Direction {
        NORTH, SOUTH, EAST, WEST;
    }

    private record Side(int row, int col, int length, Direction direction) {
        public boolean canMerge(Side other) {
            if (direction != other.direction) {
                return false;
            }
            if (direction == Direction.SOUTH || direction == Direction.NORTH) {
                if (this.row != other.row) {
                    return false;
                }
                return this.col + this.length == other.col ||other.col + other.length == this.col;
            } else {
                if (this.col != other.col) {
                    return false;
                }
                return this.row + this.length == other.row || other.row + other.length == this.row;
            }
        }
        public Side merge(Side other) {
            if (direction == Direction.SOUTH || direction == Direction.NORTH) {
                Side result = new Side(this.row, Math.min(this.col, other.col), this.length + other.length, this.direction);
                //System.out.println("Merging " + this + " with " + other + " into " + result);
                return result;
            } else {
                Side result = new Side(Math.min(this.row, other.row), this.col, this.length + other.length, this.direction);
                //System.out.println("Merging " + this + " with " + other + " into " + result);
                return result;
            }
        }
    }

    private record Plot(int row, int col) {
        public Plot[] neighbours() {
            return new Plot[] {
                    new Plot(row-1, col),
                    new Plot(row+1, col),
                    new Plot(row, col-1),
                    new Plot(row, col+1)
            };
        }
    }

}
