package ae.aoc2024;

import ae.graph.Edge;
import ae.graph.Graph;
import ae.graph.IntWeight;
import ae.graph.alg.AStar;
import ae.util.ListUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static ae.util.FileUtil.lines;

public class Day19 implements Day {

    public static void main(String[] args) throws IOException {
        Day19 day = new Day19();
        List<String> lines = lines("day19.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        return "" + build(lines).stream().filter(this::isSolvable).count();
    }

    private boolean isSolvable(final PatternFinder pf) {
        var aStar = new AStar<>(pf);
        try {
            var solution = aStar.solve(new Node(), pf::isGoal, n -> ZERO);
            System.out.println(pf.target + " is solvable: " + solution);
            return true;
        } catch (IllegalStateException e) {
            System.out.println(pf.target + " is NOT solvable");
            return false;
        }
    }

    @Override
    public String part2(final List<String> lines) {
        List<List<String>> splitted = ListUtil.splitOnEmpty(lines);
        Map<Character, List<String>> patterns = Arrays
                .stream(splitted.getFirst().getFirst().trim().split(","))
                .map(String::trim)
                .collect(Collectors.groupingBy(s -> s.charAt(0)));
        List<String> targets = ListUtil.flatten(ListUtil.tail(splitted));
        long result = 0L;
        Solver solver = new Solver(patterns);
        for (String target : targets) {
            result += solver.solve(target);
        }
        return  "" + result;
    }

    private List<PatternFinder> build(final List<String> lines) {
        List<List<String>> splitted = ListUtil.splitOnEmpty(lines);
        Map<Character, List<String>> patterns = Arrays
                .stream(splitted.getFirst().getFirst().trim().split(","))
                .map(String::trim)
                .collect(Collectors.groupingBy(s -> s.charAt(0)));
        List<String> targets = ListUtil.flatten(ListUtil.tail(splitted));
        return targets.stream().map(target -> new PatternFinder(target, patterns)).toList();
    }

    private static class PatternFinder implements Graph<Node, Edge<Node>, IntWeight> {
        private final String target;
        private final Map<Character, List<String>> patterns;

        private PatternFinder(String target, Map<Character, List<String>> patterns) {
            this.target = target;
            this.patterns = patterns;
        }

        @Override
        public Collection<Edge<Node>> edgesFrom(final Node from) {
            if (from.nextIdx >= target.length()) {
                return List.of();
            }
            List<Edge<Node>> result = new ArrayList<>();
            List<String> ptns = patterns.getOrDefault(target.charAt(from.nextIdx), List.of());
            //System.out.println("Checking node with idx " + from.nextIdx + ", char " + target.charAt(from.nextIdx) + ", possibilities: " + ptns);
            for (String pattern : ptns) {
                if (from.nextIdx + pattern.length() <= target.length()) {
                    boolean match = true;
                    for (int i=0; i<pattern.length(); ++i) {
                        if (target.charAt(from.nextIdx + i) != pattern.charAt(i)) {
                            match = false;
                            break;
                        }
                    }
                    if (match) {
                        var edge = new Edge<>(from, new Node(from.nextIdx + pattern.length()));
                        //System.out.println("For pattern " + pattern + " we create edge " + edge);
                        result.add(edge);
                    }
                }
            }
            return result;
        }

        @Override
        public Collection<Edge<Node>> edgesTo(final Node vertex) {
            throw new IllegalStateException("Not implemented for this map");
        }

        @Override
        public Node from(final Edge<Node> edge) {
            return edge.from();
        }

        @Override
        public Node to(final Edge<Node> edge) {
            return edge.to();
        }

        @Override
        public IntWeight weight(final Edge<Node> edge) {
            return ZERO;
        }

        public boolean isGoal(Node node) {
            return node.nextIdx == target.length();
        }
    }

    private static class Node {
        private final int nextIdx;

        private Node() {
            this.nextIdx = 0;
        }
        private Node(int nextIdx) {
            this.nextIdx = nextIdx;
        }

        @Override
        public boolean equals(final Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            final Node node = (Node) o;
            return nextIdx == node.nextIdx;
        }

        @Override
        public int hashCode() {
            return nextIdx;
        }

        @Override
        public String toString() {
            return "" + nextIdx;
        }
    }

    private static final IntWeight ZERO = new IntWeight(0);

    private static class Solver {
        private final Map<Character, List<String>> patterns;
        private final Map<String, Long> combinations = new HashMap<>();

        private Solver(Map<Character, List<String>> patterns) {
            this.patterns = patterns;
        }

        public long solve(String target) {
            System.out.println("Checking " + target);
            if (target.isEmpty()) {
                System.out.println("It is zero");
                return 1;
            }
            if (combinations.containsKey(target)) {
                System.out.println("It is already computed!");
                return combinations.get(target);
            }
            long result = 0L;
            List<String> ptns = patterns.getOrDefault(target.charAt(0), List.of());
            for (String pattern : ptns) {
                if (pattern.length() <= target.length()) {
                    boolean match = true;
                    for (int i=0; i<pattern.length(); ++i) {
                        if (target.charAt(i) != pattern.charAt(i)) {
                            match = false;
                            break;
                        }
                    }
                    if (match) {
                        System.out.println("Checking " + pattern + " with rest of string " + target.substring(pattern.length()));
                        result += solve(target.substring(pattern.length()));
                    }
                }
            }
            combinations.put(target, result);
            return result;
        }
    }
}
