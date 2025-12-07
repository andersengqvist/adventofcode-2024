package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day25Test {
    private final List<String> lines1 = List.of(
            "#####",
            ".####",
            ".####",
            ".####",
            ".#.#.",
            ".#...",
            ".....",
            "",
            "#####",
            "##.##",
            ".#.##",
            "...##",
            "...#.",
            "...#.",
            ".....",
            "",
            ".....",
            "#....",
            "#....",
            "#...#",
            "#.#.#",
            "#.###",
            "#####",
            "",
            ".....",
            ".....",
            "#.#..",
            "###..",
            "###.#",
            "###.#",
            "#####",
            "",
            ".....",
            ".....",
            ".....",
            "#....",
            "#.#..",
            "#.#.#",
            "#####"
    );

    @Test
    public void test1() {
        Day24 sut = new Day24();
        Assertions.assertEquals("3", sut.part1(lines1));
    }

    @Test
    public void test2() {
        Day24 sut = new Day24();
        Assertions.assertEquals("", sut.part2(lines1));
    }

}
