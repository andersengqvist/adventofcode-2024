package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day2Test {
    private final List<String> lines1 = List.of(
            "7 6 4 2 1",
            "1 2 7 8 9",
            "9 7 6 2 1",
            "1 3 2 4 5",
            "8 6 4 4 1",
            "1 3 6 7 9"
    );

    @Test
    public void test1() {
        Day2 sut = new Day2();
        Assertions.assertEquals("2", sut.part1(lines1));
    }

    @Test
    public void test2() {
        Day2 sut = new Day2();
        Assertions.assertEquals("4", sut.part2(lines1));
    }

}
