package ae.aoc2024;

import ae.graph.Graph;
import ae.graph.IntWeight;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static ae.util.FileUtil.lines;

public class Day23 implements Day {

    public static void main(String[] args) throws IOException {
        Day23 day = new Day23();
        List<String> lines = lines("day23.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        var lp = buildLanParty(lines);
        var threes = findThrees(lp);
        return "" + threes.stream()
                .filter(set -> set.stream().map(c -> c.name).anyMatch(str -> str.startsWith("t")))
                .count();
    }

    @Override
    public String part2(final List<String> lines) {
        var lp = buildLanParty(lines);
        var connected = findConnected(lp);
        //connected.forEach(System.out::println);
        int maxSize = connected.stream().mapToInt(Set::size).max().orElseThrow();
        var biggest = connected.stream().filter(c -> c.size() == maxSize).findAny().orElseThrow();

        return biggest.stream().map(c -> c.name).sorted().collect(Collectors.joining(","));
    }

    private Collection<Set<Computer>> findThrees(final LanParty lp) {
        Set<Set<Computer>> result = new HashSet<>();
        for (var computer : lp.computers()) {
            List<Cable> edges = computer.edges();
            for (int i=0; i<edges.size()-1; ++i) {
                for (int j=i+1; j<edges.size(); ++j) {
                    Computer c1 = edges.get(i).to();
                    Computer c2 = edges.get(j).to();
                    if (c1.isConnectedWith(c2)) {
                        result.add(Set.of(computer, c1, c2));
                    }
                }
            }
        }
        return result;
    }

    private Collection<Set<Computer>> findConnected(final LanParty lp) {
        Set<Set<Computer>> result = new HashSet<>();
        for (var computer : lp.computers()) {
            var connected = computer.connected();
            for (int i=0; i<connected.size()-1; ++i) {
                Computer c1 = connected.get(i);
                Set<Computer> allCon = new HashSet<>();
                allCon.add(computer);
                allCon.add(c1);
                for (int j=i+1; j<connected.size(); ++j) {
                    Computer c2 = connected.get(j);
                    if (c2.isConnectedWith(allCon)) {
                        allCon.add(c2);
                    }
                }
                if (allCon.size() > 2) {
                    result.add(allCon);
                }
            }
        }
        return result;
    }

    private static LanParty buildLanParty(final List<String> lines) {
        LanParty lp = new LanParty();
        for (var line : lines) {
            String[] cs = line.split("-");
            var c1 = lp.createIfMissing(cs[0].trim());
            var c2 = lp.createIfMissing(cs[1].trim());
            lp.connect(c1, c2);
        }
        return lp;
    }

    private static class LanParty implements Graph<Computer, Cable, IntWeight> {
        private final Map<String, Computer> computers = new HashMap<>();

        public Computer createIfMissing(String name) {
            return computers.computeIfAbsent(name, Computer::new);
        }

        public void connect(final Computer c1, final Computer c2) {
            c1.addEdgeTo(c2);
            c2.addEdgeTo(c1);
        }

        public Collection<Computer> computers() {
            return computers.values();
        }

        @Override
        public Collection<Cable> edgesFrom(final Computer computer) {
            return computer.edges();
        }

        @Override
        public Collection<Cable> edgesTo(final Computer vertex) {
            return null;
        }

        @Override
        public Computer from(final Cable edge) {
            return edge.from();
        }

        @Override
        public Computer to(final Cable edge) {
            return edge.to();
        }

        @Override
        public IntWeight weight(final Cable edge) {
            return IntWeight.UNIT;
        }

    }

    private static class Computer {
        private final String name;
        private final Set<Cable> edges = new HashSet<>();
        private final Set<Computer> neighbours = new HashSet<>();

        private Computer(String name) {
            this.name = Objects.requireNonNull(name);
        }

        public Cable addEdgeTo(Computer other) {
            final var edge = new Cable(this, other);
            if (!edges.add(edge)) {
                throw new IllegalStateException(this + " already has an edge to " + other);
            }
            if (!neighbours.add(other)) {
                throw new IllegalStateException(this + " already has an edge to " + other);
            }
            return edge;
        }

        public List<Cable> edges() {
            return List.copyOf(edges);
        }

        public List<Computer> connected() {
            return new ArrayList<>(neighbours);
        }

        @Override
        public boolean equals(final Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            final Computer computer = (Computer) o;
            return Objects.equals(name, computer.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name);
        }

        @Override
        public String toString() {
            return name;
        }

        public boolean isConnectedWith(final Computer other) {
            return neighbours.contains(other);
        }

        public boolean isConnectedWith(final Collection<Computer> others) {
            return neighbours.containsAll(others);
        }

    }

    private static final class Cable {
        private final Computer from;
        private final Computer to;
        private final String name;

        public Cable(Computer from, Computer to) {
            this.from = from;
            this.to = to;
            this.name = tjupp(from.name, to.name);
        }

        private String tjupp(final String f, final String t) {
            if (f.compareTo(t) < 0) {
                return f + "-" + t;
            } else {
                return t + "-" + f;
            }
        }

        public Cable reverse() {
            return new Cable(to, from);
        }

        public Computer from() {
            return from;
        }

        public Computer to() {
            return to;
        }

        @Override
        public boolean equals(final Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            final Cable that = (Cable) o;
            return Objects.equals(name, that.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name);
        }

        @Override
        public String toString() {
            return name;
        }
    }

}
