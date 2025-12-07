package ae.aoc2024;

import ae.graph.Graph;
import ae.graph.Weight;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import static ae.util.FileUtil.lines;

public class Day10 implements Day {

    public static void main(String[] args) throws IOException {
        Day10 day = new Day10();
        List<String> lines = lines("day10.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        TopMap map = parse(lines);
        Set<Trail> trails = new HashSet<>();
        for (TopMap.Pos pos : map.nodes()) {
            if (pos.height() == 0) {
                List<TopMap.Pos> steps = new ArrayList<>();
                steps.add(pos);
                trails.addAll(explore(map, steps));
            }
        }
        return "" + trails.size();
    }

    @Override
    public String part2(final List<String> lines) {
        TopMap map = parse(lines);
        List<Trail> trails = new ArrayList<>();
        for (TopMap.Pos pos : map.nodes()) {
            if (pos.height() == 0) {
                List<TopMap.Pos> steps = new ArrayList<>();
                steps.add(pos);
                trails.addAll(explore(map, steps));
            }
        }
        return "" + trails.size();
    }

    private Collection<Trail> explore(TopMap map, final List<TopMap.Pos> steps) {
       TopMap.Pos lastStep = steps.getLast();
       if (lastStep.height() == 9) {
           return List.of(new Trail(steps));
       } else {
           Collection<TopMap.Step> nextSteps = map.edgesFrom(lastStep);
           if (nextSteps.isEmpty()) {
               return List.of();
           } else if (nextSteps.size() == 1) {
               steps.add(nextSteps.iterator().next().to);
               return explore(map, steps);
           } else {
               List<Trail> result = new ArrayList<>();
               for (TopMap.Step nextStep : nextSteps) {
                   List<TopMap.Pos> copy = new ArrayList<>(steps);
                   copy.add(nextStep.to);
                   result.addAll(explore(map, copy));
               }
               return result;
           }
       }
    }

    private static class Trail {
        private final List<TopMap.Pos> steps;

        private Trail(List<TopMap.Pos> steps) {
            this.steps = steps;
        }

        @Override
        public boolean equals(final Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            final Trail trail = (Trail) o;
            return Objects.equals(steps.getFirst(), trail.steps.getFirst())
                    && Objects.equals(steps.getLast(), trail.steps.getLast());
        }

        @Override
        public int hashCode() {
            return Objects.hash(steps.getFirst(), steps.getLast());
        }
    }

    private TopMap parse(final List<String> lines) {
        int[][] ints = new int[lines.size()][];
        for (int row = 0; row<lines.size(); ++row) {
            char[] line = lines.get(row).toCharArray();
            ints[row] = new int[line.length];
            for (int col = 0; col < line.length; ++col) {
                if (Character.isDigit(line[col])) {
                    ints[row][col] = Character.getNumericValue(line[col]);
                } else {
                    ints[row][col] = -1;
                }
            }
        }
        return new TopMap(ints);
    }

    private static final class TopMap implements Graph<TopMap.Pos, TopMap.Step, We> {
        private final int[][] ints;

        private TopMap(int[][] ints) {
            this.ints = ints;
        }

        private int valueAt(int row, int col) {
            if (row >= 0 && row < ints.length && col >= 0 && col < ints[row].length) {
                return ints[row][col];
            }
            return -1;
        }

        public PosIterable nodes() {
            return new PosIterable();
        }

        @Override
        public Collection<Step> edgesFrom(final Pos vertex) {
            int target = vertex.height() + 1;
            List<Step> next = new ArrayList<>();
            if (valueAt(vertex.row-1, vertex.col) == target) {
                next.add(new Step(vertex, new Pos(vertex.row-1, vertex.col)));
            }
            if (valueAt(vertex.row+1, vertex.col) == target) {
                next.add(new Step(vertex, new Pos(vertex.row+1, vertex.col)));
            }
            if (valueAt(vertex.row, vertex.col-1) == target) {
                next.add(new Step(vertex, new Pos(vertex.row, vertex.col-1)));
            }
            if (valueAt(vertex.row, vertex.col+1) == target) {
                next.add(new Step(vertex, new Pos(vertex.row, vertex.col+1)));
            }
            return next;
        }

        @Override
        public Collection<Step> edgesTo(final Pos vertex) {
            throw new IllegalStateException("Not implemented");
        }

        @Override
        public Pos from(final Step edge) {
            return edge.from;
        }

        @Override
        public Pos to(final Step edge) {
            return edge.to;
        }

        @Override
        public We weight(final Step edge) {
            return WEIGH;
        }

        private class PosIterable implements Iterable<Pos> {
            @Override
            public PosIterator iterator() {
                return new PosIterator();
            }
        }

        class PosIterator implements Iterator<Pos> {
            private int row;
            private int col;

            @Override
            public boolean hasNext() {
                return row < ints.length;
            }

            @Override
            public Pos next() {
                Pos result = new Pos(row, col);
                ++col;
                if (col >= ints[row].length) {
                    ++row;
                    col = 0;
                }
                return result;
            }
        }

        private final class Pos {
            private final int row;
            private final int col;

            private Pos(int row, int col) {
                this.row = row;
                this.col = col;
            }

            private int height() {
                return ints[row][col];
            }

            @Override
            public boolean equals(final Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                final Pos pos = (Pos) o;
                return row == pos.row && col == pos.col;
            }

            @Override
            public int hashCode() {
                return Objects.hash(row, col);
            }
        }

        private final class Step {
            private final Pos from;
            private final Pos to;

            private Step(Pos from, Pos to) {
                this.from = from;
                this.to = to;
            }
        }
    }
    private static final We WEIGH = new We();

    private static final class We implements Weight<We> {
        @Override
        public int compareTo(final We o) {
            return 0;
        }

        @Override
        public We add(final We other) {
            return null;
        }
    }

}
