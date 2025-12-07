package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day9Test {
    private final List<String> lines1 = List.of(
            "12345"
    );
    private final List<String> lines2 = List.of(
            "2333133121414131402"
    );


    @Test
    public void test1() {
        Day9 sut = new Day9();
        Assertions.assertEquals("60", sut.part1(lines1));
        Assertions.assertEquals("1928", sut.part1(lines2));
    }

    @Test
    public void test2() {
        Day9 sut = new Day9();
        Assertions.assertEquals("2858", sut.part2(lines2));
    }

}
