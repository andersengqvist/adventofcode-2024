package ae.aoc2024;

import ae.graph.Graph;
import ae.graph.IntWeight;
import ae.graph.ReversibleWeightedEdge;
import ae.graph.alg.AStar;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static ae.util.FileUtil.lines;

public class Day18 implements Day {

    public static void main(String[] args) throws IOException {
        Day18 day = new Day18();
        List<String> lines = lines("day18.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        return part1(lines, 70, 1024);
    }

    public String part1(final List<String> lines, final int endInc, final int numCorrupted) {
        final List<Point> corrupted = build(lines);
        MemorySpace ms = new MemorySpace(endInc);
        for (int i=0; i<numCorrupted; ++i) {
            ms.addCorrupt(corrupted.get(i));
        }
        ms.print();
        var aStar = new AStar<>(ms);
        var solution = aStar.solve(new Point(0, 0), ms::isEnd, ms::cost);
        System.out.println();
        ms.print(solution);
        return "" + solution.size();
    }

    @Override
    public String part2(final List<String> lines) {
        return part2(lines, 70);
    }

    public String part2(final List<String> lines, final int endInc) {
        final List<Point> corrupted = build(lines);
        int solved = -1;
        int failed = corrupted.size();
        while (failed > solved) {
            final int half = (failed + solved) / 2;
            System.out.println("Checking " + half);
            if (half == solved) {
                throw new IllegalStateException("half == solved");
            }
            if (half == failed) {
                throw new IllegalStateException("half == failed");
            }
            MemorySpace ms = new MemorySpace(endInc);
            for (int i = 0; i < half; ++i) {
                ms.addCorrupt(corrupted.get(i));
            }

            var aStar = new AStar<>(ms);
            try {
                aStar.solve(new Point(0, 0), ms::isEnd, ms::cost);
                System.out.println("Solved");
                solved = half;
            } catch (IllegalStateException e) {
                System.out.println("No Solution");
                failed = half;
            }
            if (failed == solved + 1) {
                return corrupted.get(failed - 1).toString();
            }
        }
        return "-";
    }

    private List<Point> build(final List<String> lines) {
        return lines.stream().map(this::build).toList();
    }

    private Point build(final String line) {
        String[] split = line.split(",");
        return new Point(Integer.parseInt(split[0].trim()), Integer.parseInt(split[1].trim()));
    }

    private static class MemorySpace implements Graph<Point, ReversibleWeightedEdge<Point, IntWeight>, IntWeight> {
        private final int endInc;
        private final Set<Point> corrupted = new HashSet<>();

        private MemorySpace(int endInc) {
            this.endInc = endInc;
        }

        void addCorrupt(Point corrupt) {
            this.corrupted.add(corrupt);
        }

        @Override
        public Collection<ReversibleWeightedEdge<Point, IntWeight>> edgesFrom(final Point vertex) {
            List<ReversibleWeightedEdge<Point, IntWeight>> result = new ArrayList<>();
            addIfValid(result, vertex, vertex.x()+1, vertex.y());
            addIfValid(result, vertex, vertex.x()-1, vertex.y());
            addIfValid(result, vertex, vertex.x(), vertex.y()+1);
            addIfValid(result, vertex, vertex.x(), vertex.y()-1);
            return result;
        }
        private final IntWeight UNIT = new IntWeight(1);
        private void addIfValid(final List<ReversibleWeightedEdge<Point, IntWeight>> result,
                                final Point from, final int x, final int y) {
            if (x >= 0 && x <=this.endInc && y >= 0 && y <= this.endInc) {
                var point = new Point(x, y);
                if (!this.corrupted.contains(point)) {
                    result.add(new ReversibleWeightedEdge<>(from, point, UNIT));
                }
            }
        }

        @Override
        public Collection<ReversibleWeightedEdge<Point, IntWeight>> edgesTo(final Point vertex) {
            return edgesFrom(vertex).stream().map(ReversibleWeightedEdge::reverse).toList();
        }

        @Override
        public Point from(final ReversibleWeightedEdge<Point, IntWeight> edge) {
            return edge.from();
        }

        @Override
        public Point to(final ReversibleWeightedEdge<Point, IntWeight> edge) {
            return edge.to();
        }

        @Override
        public IntWeight weight(final ReversibleWeightedEdge<Point, IntWeight> edge) {
            return edge.weight();
        }

        public void print() {
            print(new HashSet<>());
        }

        public void print(Set<Point> solution) {
            for (int y=0; y<=endInc; ++y) {
                for (int x=0; x<=endInc; ++x) {
                    Point p = new Point(x, y);
                    if (corrupted.contains(p)) {
                        System.out.print('#');
                    } else if (solution.contains(p)) {
                        System.out.print('O');
                    } else {
                        System.out.print('.');
                    }
                }
                System.out.println();
            }
        }

        public void print(final List<ReversibleWeightedEdge<Point, IntWeight>> solution) {
            Set<Point> sol = solution.stream()
                    .flatMap(s -> Stream.of(s.from(), s.to()))
                    .collect(Collectors.toSet());
            print(sol);
        }

        public boolean isEnd(final Point p) {
            return p.x() == endInc && p.y() == endInc;
        }

        public IntWeight cost(final Point p) {
            return new IntWeight(Math.abs(endInc - p.x()) + Math.abs(endInc - p.y()));
        }

    }

    private record Point(int x, int y) {
        @Override
        public String toString() {
            return x + "," + y;
        }
    }
}
