package ae.aoc2024;

import ae.graph.Graph;
import ae.graph.IntWeight;
import ae.graph.ReversibleWeightedEdge;
import ae.graph.alg.AStar;
import ae.graph.alg.AStarMulti;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

import static ae.util.FileUtil.lines;

public class Day16 implements Day {

    public static void main(String[] args) throws IOException {
        Day16 day = new Day16();
        List<String> lines = lines("day16.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        Maze maze = build(lines);
        var aStar = new AStar<>(maze);
        var solution = aStar.solve(maze.getStartPos(), maze::isFinish, maze::distance);
        //System.out.println(solution);
        return "" + solution.stream().map(ReversibleWeightedEdge::weight).mapToInt(IntWeight::cost).sum();
    }

    @Override
    public String part2(final List<String> lines) {
        Maze maze = build(lines);
        var aStar = new AStarMulti<>(maze);
        var solution = aStar.solve(maze.getStartPos(), maze::isFinish, maze::distance);
        //System.out.println(solution);
        return "" + solution.stream()
                .flatMap(Collection::stream)
                .flatMap(e -> Stream.of(e.from(), e.to()))
                .map(Position::toPoint)
                .distinct()
                .count();
    }

    private enum Direction {
        WEST(0, -1),
        NORTH(-1, 0),
        EAST(0, 1),
        SOUTH(1, 0),
        NONE(0, 0);
        private final int dRow;
        private final int dCol;

        Direction(int dRow, int dCol) {
            this.dRow = dRow;
            this.dCol = dCol;
        }

        public Direction clockwise() {
            return switch (this) {
                case EAST -> SOUTH;
                case SOUTH -> WEST;
                case NORTH -> EAST;
                case WEST -> NORTH;
                case NONE -> throw new IllegalStateException("Cannot turn a NONE direction");
            };
        }

        public Direction counterclockwise() {
            return switch (this) {
                case EAST -> NORTH;
                case SOUTH -> EAST;
                case NORTH -> WEST;
                case WEST -> SOUTH;
                case NONE -> throw new IllegalStateException("Cannot turn a NONE direction");
            };
        }
    }

    private Maze build(List<String> lines) {
        char[][] map = new char[lines.size()][];
        for (int i=0; i<lines.size(); ++i) {
            map[i] = lines.get(i).toCharArray();
        }
        for (int row=0; row<map.length; ++row) {
            for (int col=0; col<map[row].length; ++col) {
                if (map[row][col] == Maze.END) {
                    return new Maze(map, row, col);
                }
            }
        }
        throw new IllegalStateException("No start found");

    }

    private static class Maze implements Graph<Position, ReversibleWeightedEdge<Position, IntWeight>, IntWeight> {
        private static final int TURN_COST = 1000;
        private static final int MOVE_COST = 1;
        private static final char WALL = '#';
        private static final char FLOOR = '.';
        private static final char START = 'S';
        private static final char END = 'E';

        private final char[][] map;
        private final int finishRow;
        private final int finishCol;

        public Maze(char[][] map, int finishRow, int finishCol) {
            this.map = map;
            this.finishRow = finishRow;
            this.finishCol = finishCol;

        }

        @Override
        public Collection<ReversibleWeightedEdge<Position, IntWeight>> edgesFrom(final Position p) {
            List<ReversibleWeightedEdge<Position, IntWeight>> result = new ArrayList<>();
            result.add(new ReversibleWeightedEdge<>(p, new Position(p.row(), p.col(), p.dir().clockwise()), new IntWeight(TURN_COST)));
            result.add(new ReversibleWeightedEdge<>(p, new Position(p.row(), p.col(), p.dir().counterclockwise()), new IntWeight(TURN_COST)));
            int newRow = p.row() + p.dir().dRow;
            int newCol = p.col() + p.dir().dCol;
            if (map[newRow][newCol] == FLOOR || map[newRow][newCol] == END) {
                result.add(new ReversibleWeightedEdge<>(p, new Position(newRow, newCol, p.dir()), new IntWeight(MOVE_COST)));
            }
            return result;
        }

        @Override
        public Collection<ReversibleWeightedEdge<Position, IntWeight>> edgesTo(final Position vertex) {
            return edgesFrom(vertex).stream().map(ReversibleWeightedEdge::reverse).toList();
        }

        @Override
        public Position from(final ReversibleWeightedEdge<Position, IntWeight> edge) {
            return edge.from();
        }

        @Override
        public Position to(final ReversibleWeightedEdge<Position, IntWeight> edge) {
            return edge.to();
        }

        @Override
        public IntWeight weight(final ReversibleWeightedEdge<Position, IntWeight> edge) {
            return edge.weight();
        }

        public Position getStartPos() {
            for (int row=0; row<map.length; ++row) {
                for (int col=0; col<map[row].length; ++col) {
                    if (map[row][col] == START) {
                        return new Position(row, col, Direction.EAST);
                    }
                }
            }
            throw new IllegalStateException("No start found");
        }

        public boolean isFinish(final Position pos) {
            return pos.row() == finishRow && pos.col() == finishCol;
        }

        public IntWeight distance(final Position pos) {
            return new IntWeight(Math.abs(pos.row() - finishRow) + Math.abs(pos.col() - finishCol));
        }
    }

    private record Position(int row, int col, Direction dir) {
        public Point toPoint() {
            return new Point(row, col);
        }
    }

    private record Point(int row, int col) {
    }

}
