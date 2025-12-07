package ae.aoc2024;

import ae.graph.Edge;
import ae.graph.Graph;
import ae.graph.IntWeight;
import ae.graph.alg.AStar;
import ae.util.ArrayUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static ae.util.FileUtil.lines;

public class Day20 implements Day {

    public static void main(String[] args) throws IOException {
        Day20 day = new Day20();
        List<String> lines = lines("day20.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        return "" + part(lines, 2, 100);
    }

    public long part(final List<String> lines, int picos, int minSaved) {
        var track = buildTrack(lines);
        int[][] path = findPath(track.track, track.start, track.end);
        List<Cheat> cheats = findcheats(path, picos);
        //cheats.forEach(c -> System.out.println(c.move1 + " -> " + c.move2 + " -> " + c.move3 + " saves " + c.saved + " ps"));
        //final Map<Integer, List<Cheat>> banan = cheats.stream().collect(Collectors.groupingBy(c -> c.saved));
        //banan.forEach((saved, list) -> System.out.println("There are " + list.size() + " cheats that save " + saved + " picoseconds"));
        return cheats.stream().filter(c -> c.saved >= minSaved).count();
    }

    @Override
    public String part2(final List<String> lines) {
        return "" + part(lines, 20, 100);
    }

    private Track buildTrack(final List<String> lines) {
        char[][] grid = ArrayUtil.toChar2DArray(lines);
        Point start = null;
        Point end = null;
        LOOP:
        for (int row=0; row<grid.length; ++row) {
            for (int col=0; col<grid[row].length; ++col) {
                if (grid[row][col] == 'S') {
                    start = new Point(row, col);
                } else if (grid[row][col] == 'E') {
                    end = new Point(row, col);
                }
                if (start != null && end != null) {
                    break LOOP;
                }
            }
        }
        if (start == null) {
            throw new NullPointerException("start is null");
        }
        if (end == null) {
            throw new NullPointerException("end is null");
        }
        return new Track(grid, start, end);
    }

    private int[][] findPath(final char[][] grid, final Point start, final Point end) {
        int[][] solution = new int[grid.length][];
        for (int row=0; row<grid.length; ++row) {
            solution[row] = new int[grid[row].length];
            Arrays.fill(solution[row], -1);
        }
        GridGraph graph = new GridGraph(grid);
        var aStar = new AStar<>(graph);
        var path = aStar.solve(start, end, p -> new IntWeight(p.taxiDistance(end)));
        int step = 0;
        solution[start.row()][start.col()] = step++;
        for (var edge : path) {
            solution[edge.to().row()][edge.to().col()] = step++;
        }
        //print(solution);

        return solution;
    }

    private List<Cheat> findcheats(final int[][] path, final int picos) {
        List<Cheat> result = new ArrayList<>();
        for (int row=0; row<path.length; ++row) {
            for (int col=0; col<path[row].length; ++col) {
                if (path[row][col] >= 0) {
                    Point from = new Point(row, col);
                    List<Point> tos = highNeighbours(path, from, picos);
                    for (Point to : tos) {
                        int saved = path[to.row()][to.col()] - path[from.row()][from.col()] - from.taxiDistance(to);
                        if (saved > 0) {
                            Point wall = new Point(row, col);
                            result.add(new Cheat(wall, to, saved));
                        }
                    }
                }
            }
        }
        return result;
    }

    private List<Point> highNeighbours(final int[][] path, final Point from, final int taxiRadius) {
        List<Point> result = new ArrayList<>();
        for (int r=Math.max(from.row()-taxiRadius, 0); r<=Math.min(from.row()+taxiRadius, path.length-1); ++r) {
            int q = Math.abs(from.row() - r);
            for (int c=Math.max(from.col()-taxiRadius+q, 0); c<=Math.min(from.col()+taxiRadius-q, path[r].length-1); ++c) {
                int z = Math.abs(from.col() - c);
                if (q + z > taxiRadius) {
                    throw new IllegalStateException("Check your math!");
                }
                if (from.row() != r || from.col() != c) {
                    addIfPath(result, path, r, c);
                }
            }
        }
        return result;
    }

    private void addIfPath(final List<Point> result, final int[][] path, final int row, final int col) {
        if (row >= 0 && row < path.length && col >= 0 && col < path[row].length && path[row][col] >= 0) {
            result.add(new Point(row, col));
        }
    }

    private void print(final int[][] solution) {
        for (final int[] row : solution) {
            for (final int val : row) {
                if (val < 0) {
                    System.out.print('#');
                } else {
                    System.out.print(val % 10);
                }
            }
            System.out.println();
        }
    }

    private record Point(int row, int col) {
        public int taxiDistance(final Point p) {
            return Math.abs(row - p.row) + Math.abs(col - p.col);
        }
    }

    private record GridGraph(char[][] grid) implements Graph<Point, Edge<Point>, IntWeight> {

        @Override
            public Collection<Edge<Point>> edgesFrom(final Point vertex) {
                List<Edge<Point>> result = new ArrayList<>();
                addEdge(result, vertex, vertex.row() - 1, vertex.col());
                addEdge(result, vertex, vertex.row() + 1, vertex.col());
                addEdge(result, vertex, vertex.row(), vertex.col() - 1);
                addEdge(result, vertex, vertex.row(), vertex.col() + 1);
                if (result.size() > 2) {
                    throw new IllegalStateException("WTF");
                }
                return result;
            }

            private void addEdge(final List<Edge<Point>> result, final Point from, final int row, final int col) {
                if (row >= 0 && row < grid.length && col >= 0 && col < grid[row].length) {
                    char c = grid[row][col];
                    if (c == '.' || c == 'S' || c == 'E') {
                        result.add(new Edge<>(from, new Point(row, col)));
                    }
                }
            }

            @Override
            public Collection<Edge<Point>> edgesTo(final Point vertex) {
                throw new IllegalStateException();
            }

            @Override
            public Point from(final Edge<Point> edge) {
                return edge.from();
            }

            @Override
            public Point to(final Edge<Point> edge) {
                return edge.to();
            }

            @Override
            public IntWeight weight(final Edge<Point> edge) {
                return IntWeight.UNIT;
            }
        }

    private record Track(char[][] track, Point start, Point end) {
    }

    private record Cheat(Point start, Point end, int saved) {
    }
}
