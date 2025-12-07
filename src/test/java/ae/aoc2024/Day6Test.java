package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day6Test {
    private final List<String> lines1 = List.of(
            "....#.....",
            ".........#",
            "..........",
            "..#.......",
            ".......#..",
            "..........",
            ".#..^.....",
            "........#.",
            "#.........",
            "......#..."
    );

    @Test
    public void test1() {
        Day6 sut = new Day6();
        Assertions.assertEquals("41", sut.part1(lines1));
    }

    @Test
    public void test2() {
        Day6 sut = new Day6();
        Assertions.assertEquals("6", sut.part2(lines1));
    }

}
