package ae.aoc2024;

import ae.graph.Graph;
import ae.graph.IntWeight;
import ae.graph.alg.AStar;
import ae.graph.alg.AStarMulti;

import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static ae.util.FileUtil.lines;

public class Day21 implements Day {
    private static final KeyPad numericKeyPad = buildNumericPad();
    private static final KeyPad directionKeyPad = buildDirectionPad();

    public static void main(String[] args) throws IOException {
        Day21 day = new Day21();
        List<String> lines = lines("day21.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        return "" + part(lines, 3);
    }

    @Override
    public String part2(final List<String> lines) {
        return "" + part(lines, 26);
    }

    public long partTest(List<String> targets, int times) {
        Finder f = new Finder();
        long total = 0;
        for (String target : targets) {
            System.out.println(target + ":");
            String result = target;//f.runNumeric(target);
            System.out.println("    " + result);
            for (int time=0; time<times; ++time) {
                result = f.runDirectional(result);
                System.out.println("    " + result);
            }
            long score = result.length();
            System.out.println(target + " has score " + score);
            total += score;
        }
        return total;
    }

    private BigInteger part(List<String> targets, int times) {
        Finder f = new Finder();
        BigInteger total = BigInteger.ZERO;
        for (String target : targets) {
            String result = f.runNumeric(target);
            BigInteger size = BigInteger.valueOf(f.runDirectional(result, 'A', times - 1));
            BigInteger score = size.multiply(BigInteger.valueOf(Long.parseLong(target.substring(0, target.length() - 1))));
            System.out.println(target + " has length " + size + ", score " + score);
            total = total.add(score);
        }
        return total;
    }

    private static List<String> moves(final KeyPadGraph keyPad) {
        var alg = new AStarMulti<>(keyPad);
        var solutions = alg.solve(keyPad.getStartState(), keyPad::isGoal, keyPad::distLeft);
        return solutions.stream().map(Day21::toDirString).toList();
    }

    private static String move(final KeyPadGraph keyPad) {
        var alg = new AStar<>(keyPad);
        var solution = alg.solve(keyPad.getStartState(), keyPad::isGoal, keyPad::distLeft);
        return toDirString(solution);
    }

    private record KeyPad(char[][] buttons) {

        public Pos getPositionOf(final char c) {
                for (int row = 0; row < buttons.length; ++row) {
                    for (int col = 0; col < buttons[row].length; ++col) {
                        if (buttons[row][col] == c) {
                            return new Pos(row, col);
                        }
                    }
                }
                throw new IllegalStateException("No button valued " + c);
            }

            private char getSymbolOf(final int row, final int col) {
                if (row < 0 || row >= buttons.length || col < 0 || col >= buttons[row].length) {
                    return Character.MIN_VALUE;
                }
                return buttons[row][col];
            }

        }

    private static KeyPad buildNumericPad() {
        final char[][] buttons = new char[4][];
        for (int row=0; row<buttons.length; ++row) {
            buttons[row] = new char[3];
        }
        buttons[0][0] = '7';
        buttons[0][1] = '8';
        buttons[0][2] = '9';
        buttons[1][0] = '4';
        buttons[1][1] = '5';
        buttons[1][2] = '6';
        buttons[2][0] = '1';
        buttons[2][1] = '2';
        buttons[2][2] = '3';
        buttons[3][0] = Character.MIN_VALUE;
        buttons[3][1] = '0';
        buttons[3][2] = 'A';
        return new KeyPad(buttons);
    }

    private static KeyPad buildDirectionPad() {
        final char[][] buttons = new char[2][];
        for (int row=0; row<buttons.length; ++row) {
            buttons[row] = new char[3];
        }
        buttons[0][0] = Character.MIN_VALUE;
        buttons[0][1] = '^';
        buttons[0][2] = 'A';
        buttons[1][0] = '<';
        buttons[1][1] = 'v';
        buttons[1][2] = '>';
        return new KeyPad(buttons);
    }

    private record KeyPadGraph(KeyPad buttons, String target) implements Graph<PadState, Movement, IntWeight> {

        @Override
            public Collection<Movement> edgesFrom(final PadState state) {
                if (state.idx() >= target.length()) {
                    return List.of();
                }
                char s = buttons.getSymbolOf(state.pos().row(), state.pos().col());
                if (s == target.charAt(state.idx())) {
                    return List.of(new Movement(state, new PadState(state.pos(), state.idx() + 1), 'A'));
                } else {
                    List<Movement> result = new ArrayList<>(4);
                    addIfValid(result, state, state.pos().row() - 1, state.pos().col(), '^');
                    addIfValid(result, state, state.pos().row() + 1, state.pos().col(), 'v');
                    addIfValid(result, state, state.pos().row(), state.pos().col() - 1, '<');
                    addIfValid(result, state, state.pos().row(), state.pos().col() + 1, '>');
                    return result;
                }
            }

            private void addIfValid(final List<Movement> result, final PadState from, final int row, final int col, final char symbol) {
                char c = buttons.getSymbolOf(row, col);
                if (c != Character.MIN_VALUE) {
                    result.add(new Movement(from, new PadState(new Pos(row, col), from.idx()), symbol));
                }
            }

            @Override
            public Collection<Movement> edgesTo(final PadState state) {
                throw new IllegalStateException("N/A");
            }

            @Override
            public PadState from(final Movement edge) {
                return edge.from();
            }

            @Override
            public PadState to(final Movement edge) {
                return edge.to();
            }

            @Override
            public IntWeight weight(final Movement edge) {
                return IntWeight.UNIT;
            }

            public PadState getStartState() {
                return new PadState(buttons.getPositionOf('A'), 0);
            }

            public boolean isGoal(final PadState state) {
                if (state.idx > target.length()) {
                    throw new IllegalStateException("We went too far!");
                }
                return state.idx == target.length();
            }

            public IntWeight distLeft(final PadState state) {
                int result = 0;
                Pos currPos = state.pos();
                for (int i = state.idx(); i < target.length(); ++i) {
                    Pos targetPos = buttons.getPositionOf(target.charAt(i));
                    result += currPos.dist(targetPos); // Moving to correct button
                    result += 1; // The press
                    currPos = targetPos;
                }
                return new IntWeight(result);
            }
        }

    private record Pos(int row, int col) {
        public int dist(final Pos other) {
            return Math.abs(this.row - other.row) + Math.abs(this.col - other.col);
        }
    }

    private record PadState(Pos pos, int idx) {
    }

    private record Movement(PadState from, PadState to, char symbol) {
    }

    private static class Finder {
        private final Map<Apa, String> numericMap = new HashMap<>();
        private final Map<Apa, String> directionMap = new HashMap<>();
        private final Map<Banan, Long> cache = new HashMap<>();

        public Finder() {
            numericMap.put(new Apa('2', '9'), "^^>A");
        }

        public String runNumeric(String input) {
            return run(numericMap, numericKeyPad, input, 'A');
        }

        public String runDirectional(String input) {
            return run(directionMap, directionKeyPad, input, 'A');
        }

        public long runDirectional(final String input, final char startChar, final int times) {
            if (times < 0) {
                throw new IllegalArgumentException("!!!");
            } else if (times == 0) {
                return input.length();
            } else {
                long result = 0;
                char fromChar = startChar;
                for (char toChar : input.toCharArray()) {
                    Banan key = new Banan(fromChar, toChar, times);
                    if (!cache.containsKey(key)) {
                        String res = run(directionMap, directionKeyPad, Character.toString(toChar), fromChar);
                        long value = runDirectional(res, 'A', key.times() - 1);
                        cache.put(key, value);
                    }
                    fromChar = toChar;
                    result += cache.get(key);
                }
                return result;
            }
        }

        public String run(final Map<Apa, String> map, final KeyPad keyPad, final String input, final char startChar) {
            final StringBuilder sb = new StringBuilder();
            char fromChar = startChar;
            for (char toChar : input.toCharArray()) {
                Pos from = keyPad.getPositionOf(fromChar);
                sb.append(map.computeIfAbsent(new Apa(fromChar, toChar), k -> findIt(from, keyPad, Character.toString(toChar))));
                fromChar = toChar;
            }
            return sb.toString();
        }

        private String findIt(final Pos start, final KeyPad keyPad, final String target) {
            var keyPadGraph = new KeyPadGraph(keyPad, target);
            var alg = new AStarMulti<>(keyPadGraph);
            var solutions = alg.solve(new PadState(start, 0), keyPadGraph::isGoal, keyPadGraph::distLeft);
            if (solutions.isEmpty()) {
                throw new IllegalStateException("No solution found");
            } else if (solutions.size() == 1) {
                return toDirString(solutions.getFirst());
            } else {
                return findShortest(solutions.stream().map(Day21::toDirString).toList());
            }
        }

        private String findShortest(final List<String> movements) {
            Map<String, List<String>> mm = new HashMap<>();
            for (var movement : movements) {
                List<String> result = moves(new KeyPadGraph(directionKeyPad, movement));
                mm.put(movement, result);
            }
            int minSize = mm.values().stream().flatMap(Collection::stream).mapToInt(String::length).min().orElseThrow();

            Map<String, Integer> m2 = new HashMap<>();
            for (var e : mm.entrySet()) {
                final List<String> results = e.getValue();
                if (!results.isEmpty() && results.getFirst().length() == minSize) {
                    for (String mov2 : results) {
                        final String movement = e.getKey();
                        String result2 = move(new KeyPadGraph(directionKeyPad, mov2));
                        m2.merge(movement, result2.length(), Math::min);
                    }
                }
            }

            int minSize2 = m2.values().stream().mapToInt(Integer::intValue).min().orElseThrow();
            for (var e : m2.entrySet()) {
                final Integer result = e.getValue();
                if (result == minSize2) {
                    return e.getKey();
                }
            }
            throw new IllegalStateException("No min found");
        }

    }

    private record Apa(char from, char to) {
    }

    private record Banan(char from, char to, int times) {
    }
    private static String toDirString(final List<Movement> movements) {
        final StringBuilder sb = new StringBuilder(movements.size());
        for (var m : movements) {
            sb.append(m.symbol());
        }
        return sb.toString();
    }

}
