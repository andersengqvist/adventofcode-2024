package ae.aoc2024;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static ae.util.FileUtil.lines;

public class Day22 implements Day {

    public static void main(String[] args) throws IOException {
        Day22 day = new Day22();
        List<String> lines = lines("day22.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        return "" + lines.stream().mapToLong(Long::parseLong).map(Day22::twoK).sum();
    }

    private static long twoK(long secretNumber) {
        for (int i=0; i<2000; ++i) {
            secretNumber = nextSecretNumber(secretNumber);
        }
        return secretNumber;
    }

    @Override
    public String part2(final List<String> lines) {
        var maps = lines.stream().mapToLong(Long::parseLong).mapToObj(Day22::twoK2).toList();
        return "" + findBest(maps);
    }

    private static Map<Integer, Integer> twoK2(long secretNumber) {
        Map<Integer, Integer> theMap = new HashMap<>();
        Day22.DiffBuffer sut = new Day22.DiffBuffer((byte) (secretNumber % 10));
        int i = 0;
        for (; i<3; ++i) {
            secretNumber = nextSecretNumber(secretNumber);
            sut.offer((byte) (secretNumber % 10));
        }
        for (; i<2000; ++i) {
            secretNumber = nextSecretNumber(secretNumber);
            int price = (int) (secretNumber % 10);
            sut.offer((byte) price);
            theMap.putIfAbsent(sut.currentBuffer(), price);
        }
        return theMap;
    }

    private long findBest(final List<Map<Integer, Integer>> maps) {
        Set<Integer> allSeqs = maps.stream().map(Map::keySet).flatMap(Collection::stream).collect(Collectors.toSet());

        return allSeqs
                .stream()
                .mapToLong(seq -> maps.stream().mapToLong(m -> m.getOrDefault(seq, 0)).sum())
                .max().orElseThrow();
    }

    public static long nextSecretNumber(long secretNumber) {
        secretNumber = ((secretNumber * 64) ^ secretNumber)  % 16777216;
        secretNumber = ((secretNumber / 32) ^ secretNumber)  % 16777216;
        secretNumber = ((secretNumber * 2048) ^ secretNumber)  % 16777216;
        return secretNumber;
    }

    public static class DiffBuffer {
        private int buffer = 0;
        private byte prev;

        public DiffBuffer(byte init) {
            prev = init;
        }

        public void offer(byte b) {
            buffer = (buffer << 8) | (0xff  & (b - prev));
            prev = b;
        }

        public int currentBuffer() {
            return buffer;
        }

        public byte[] currentAsByteArray() {
            byte[] buf = new byte[4];
            buf[0] = (byte) (0xff & (buffer >> 24));
            buf[1] = (byte) (0xff & (buffer >> 16));
            buf[2] = (byte) (0xff & (buffer >> 8));
            buf[3] = (byte) (0xff & buffer);
            return buf;
        }
        public String currentAsString() {
            byte[] buf = currentAsByteArray();
            return buf[0] + "," + buf[1] + "," + buf[2] + "," + buf[3];
        }
    }
}
