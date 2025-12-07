package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day12Test {
    private final List<String> lines1 = List.of(
            "AAAA",
            "BBCD",
            "BBCC",
            "EEEC"
    );

    private final List<String> lines2 = List.of(
            "OOOOO",
            "OXOXO",
            "OOOOO",
            "OXOXO",
            "OOOOO"
    );

    private final List<String> lines3 = List.of(
            "RRRRIICCFF",
            "RRRRIICCCF",
            "VVRRRCCFFF",
            "VVRCCCJFFF",
            "VVVVCJJCFE",
            "VVIVCCJJEE",
            "VVIIICJJEE",
            "MIIIIIJJEE",
            "MIIISIJEEE",
            "MMMISSJEEE"
    );

    private final List<String> lines4 = List.of(
            "EEEEE",
            "EXXXX",
            "EEEEE",
            "EXXXX",
            "EEEEE"
    );

    private final List<String> lines5 = List.of(
            "AAAAAA",
            "AAABBA",
            "AAABBA",
            "ABBAAA",
            "ABBAAA",
            "AAAAAA"
    );

    @Test
    public void test1() {
        Day12 sut = new Day12();
        Assertions.assertEquals("140", sut.part1(lines1));
        Assertions.assertEquals("772", sut.part1(lines2));
        Assertions.assertEquals("1930", sut.part1(lines3));
    }

    @Test
    public void test2() {
        Day12 sut = new Day12();
        Assertions.assertEquals("80", sut.part2(lines1));
        Assertions.assertEquals("436", sut.part2(lines2));
        Assertions.assertEquals("236", sut.part2(lines4));
        Assertions.assertEquals("368", sut.part2(lines5));
    }

}
