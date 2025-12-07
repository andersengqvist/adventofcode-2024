package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day8Test {
    private final List<String> lines0 = List.of(
            "..........",
            "..........",
            "..........",
            "....a.....",
            "..........",
            "..........",
            "..........",
            "..........",
            "..........",
            ".........."
    );

    private final List<String> lines1 = List.of(
            "..........",
            "..........",
            "..........",
            "....a.....",
            "..........",
            ".....a....",
            "..........",
            "..........",
            "..........",
            ".........."
    );

    private final List<String> lines2 = List.of(
            "..........",
            "..........",
            "..........",
            "....a.....",
            "........a.",
            ".....a....",
            "..........",
            "..........",
            "..........",
            ".........."
    );

    private final List<String> lines3 = List.of(
            "..........",
            "..........",
            "..........",
            "....a.....",
            "........a.",
            ".....a....",
            "..........",
            "......A...",
            "..........",
            ".........."
    );

    private final List<String> lines4 = List.of(
            "............",
            "........0...",
            ".....0......",
            ".......0....",
            "....0.......",
            "......A.....",
            "............",
            "............",
            "........A...",
            ".........A..",
            "............",
            "............"
    );

    private final List<String> lines5 = List.of(
            "T.........",
            "...T......",
            ".T........",
            "..........",
            "..........",
            "..........",
            "..........",
            "..........",
            "..........",
            ".........."

    );

    @Test
    public void test1() {
        Day8 sut = new Day8();
        Assertions.assertEquals("0", sut.part1(lines0));
        Assertions.assertEquals("2", sut.part1(lines1));
        Assertions.assertEquals("4", sut.part1(lines2));
        Assertions.assertEquals("4", sut.part1(lines3));
        Assertions.assertEquals("14", sut.part1(lines4));
    }

    @Test
    public void test2() {
        Day8 sut = new Day8();
        Assertions.assertEquals("0", sut.part2(lines0));
        Assertions.assertEquals("34", sut.part2(lines4));
        Assertions.assertEquals("9", sut.part2(lines5));
    }

}
