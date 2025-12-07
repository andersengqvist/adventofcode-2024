package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day18Test {
    private final List<String> lines1 = List.of(
            "5,4",
            "4,2",
            "4,5",
            "3,0",
            "2,1",
            "6,3",
            "2,4",
            "1,5",
            "0,6",
            "3,3",
            "2,6",
            "5,1",
            "1,2",
            "5,5",
            "2,5",
            "6,5",
            "1,4",
            "0,4",
            "6,4",
            "1,1",
            "6,1",
            "1,0",
            "0,5",
            "1,6",
            "2,0"
    );

    @Test
    public void test1() {
        Day18 sut = new Day18();
        Assertions.assertEquals("22", sut.part1(lines1, 6, 12));
    }

    @Test
    public void test2() {
        Day18 sut = new Day18();
        Assertions.assertEquals("6,1", sut.part2(lines1, 6));
    }

}
