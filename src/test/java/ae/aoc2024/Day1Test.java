package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day1Test {

    @Test
    public void test1() {
        List<String> lines1 = List.of(
                "3   4",
                "4   3",
                "2   5",
                "1   3",
                "3   9",
                "3   3"
        );

        Day1 sut = new Day1();
        Assertions.assertEquals("11", sut.part1(lines1));
    }

    @Test
    public void test2() {
        List<String> lines1 = List.of(
                "3   4",
                "4   3",
                "2   5",
                "1   3",
                "3   9",
                "3   3"
        );

        Day1 sut = new Day1();
        Assertions.assertEquals("31", sut.part2(lines1));
    }
}
