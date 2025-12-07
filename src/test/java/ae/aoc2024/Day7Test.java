package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day7Test {
    private final List<String> lines1 = List.of(
            "190: 10 19",
            "3267: 81 40 27",
            "83: 17 5",
            "156: 15 6",
            "7290: 6 8 6 15",
            "161011: 16 10 13",
            "192: 17 8 14",
            "21037: 9 7 18 13",
            "292: 11 6 16 20",
            ""
    );

    @Test
    public void test1() {
        Day7 sut = new Day7();
        Assertions.assertEquals("3749", sut.part1(lines1));
    }

    @Test
    public void test2() {
        Day7 sut = new Day7();
        Assertions.assertEquals("11387", sut.part2(lines1));
    }

}
