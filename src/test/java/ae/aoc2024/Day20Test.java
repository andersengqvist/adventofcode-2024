package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day20Test {
    private final List<String> lines1 = List.of(
            "###############",
            "#...#...#.....#",
            "#.#.#.#.#.###.#",
            "#S#...#.#.#...#",
            "#######.#.#.###",
            "#######.#.#...#",
            "#######.#.###.#",
            "###..E#...#...#",
            "###.#######.###",
            "#...###...#...#",
            "#.#####.#.###.#",
            "#.#...#.#.#...#",
            "#.#.#.#.#.#.###",
            "#...#...#...###",
            "###############"
    );

    @Test
    public void test1() {
        Day20 sut = new Day20();
        Assertions.assertEquals(5L, sut.part(lines1, 2, 20));
    }

    @Test
    public void test2() {
        Day20 sut = new Day20();
        Assertions.assertEquals(285, sut.part(lines1, 20, 50));
    }

}
