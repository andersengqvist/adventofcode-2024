package ae.aoc2024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static ae.util.FileUtil.lines;

public class Day8 implements Day {

    public static void main(String[] args) throws IOException {
        Day8 day = new Day8();
        List<String> lines = lines("day8.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        CityMap map = build(lines, false);
        //map.print();
        return "" + map.antinodes.size();
    }

    @Override
    public String part2(final List<String> lines) {
        CityMap map = build(lines, true);
        //map.print();
        return "" + map.antinodes.size();
    }

    private static CityMap build(final List<String> lines, boolean resonantHarmonics) {
        CityMap cityMap = new CityMap(resonantHarmonics, lines.size(), lines.getFirst().length());
        for (int row = 0; row < lines.size(); ++row) {
            char[] cols = lines.get(row).toCharArray();
            for (int col = 0; col < cols.length; ++col) {
                char c = cols[col];
                if (c != '.') {
                    cityMap.add(new Antenna(new Pos(row, col), new Freq(c)));
                }
            }
        }
        return cityMap;
    }

    private static final class CityMap {
        private final Map<Pos, Antenna> posAntennaMap = new HashMap<>();
        private final Map<Freq, List<Antenna>> freqAntennasMap = new HashMap<>();
        private final Set<Pos> antinodes = new HashSet<>();
        private final boolean resonantHarmonics;
        private final int rows;
        private final int cols;

        private CityMap(boolean resonantHarmonics, int rows, int cols) {
            this.resonantHarmonics = resonantHarmonics;
            this.rows = rows;
            this.cols = cols;
        }

        public void add(Antenna antenna) {
            posAntennaMap.put(antenna.pos, antenna);
            List<Antenna> antennas = freqAntennasMap.get(antenna.freq);
            if (antennas != null) {
                if (this.resonantHarmonics) {
                    computeAntinodes2(antenna, antennas);
                } else {
                    computeAntinodes(antenna, antennas);
                }
            }
            freqAntennasMap.computeIfAbsent(antenna.freq, k -> new ArrayList<>()).add(antenna);
        }

        private void computeAntinodes(final Antenna antenna, final List<Antenna> antennas) {
            for (Antenna other : antennas) {
                Vec distance = Vec.from(antenna.pos, other.pos);
                addantinode(other.pos.plus(distance));
                addantinode(antenna.pos.minus(distance));
            }
        }

        private void computeAntinodes2(final Antenna antenna, final List<Antenna> antennas) {
            antinodes.add(antenna.pos);
            for (Antenna other : antennas) {
                antinodes.add(other.pos);
                Vec distance = Vec.from(antenna.pos, other.pos);
                Pos pp = other.pos.plus(distance);
                while (addantinode(pp)) {
                    pp = pp.plus(distance);
                }
                Pos pm = antenna.pos.minus(distance);
                while (addantinode(pm)) {
                    pm = pm.minus(distance);
                }
            }
        }

        private boolean addantinode(final Pos pos) {
            if (pos.row() >= 0 && pos.col() >= 0 && pos.row() < rows && pos.col() < cols) {
                antinodes.add(pos);
                return true;
            } else {
                return false;
            }
        }

        public void print() {
            for (int row = 0; row < rows; ++row) {
                for (int col = 0; col < cols; ++col) {
                    Pos pos = new Pos(row, col);
                    if (posAntennaMap.containsKey(pos)) {
                        System.out.print(posAntennaMap.get(pos).freq.symbol());
                    } else if (antinodes.contains(pos)) {
                        System.out.print('#');
                    } else {
                        System.out.print('.');
                    }
                }
                System.out.println();
            }
        }
    }

    private record Pos(int row, int col) {
        public Pos plus(final Vec v) {
            return new Pos(row + v.r(), col + v.c());
        }
        public Pos minus(final Vec v) {
            return new Pos(row - v.r(), col - v.c());
        }
    }

    private record Vec(int r, int c) {

        public static Vec from(final Pos p1, final Pos p2) {
                return new Vec(p2.row() - p1.row(), p2.col() - p1.col());
            }
        }
    private record Freq(char symbol) {
    }

    private static final class Antenna {
        private final Pos pos;
        private final Freq freq;
        private Antenna(Pos pos, Freq freq) {
            this.pos = pos;
            this.freq = freq;
        }
    }
}
