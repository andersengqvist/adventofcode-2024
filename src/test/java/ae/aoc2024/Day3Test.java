package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day3Test {
    private final List<String> lines1 = List.of(
            "xmul(2,4)%&mul[3,7]!@^do_not_mul(5,5)+mul(32,64]then(mul(11,8)mul(8,5))",
            "Sequences like mul(4*, mul(6,9!, ?(12,34), or mul ( 2 , 4 ) do nothing",
            "mul(1, 3)mul (2,5)"
    );

    private final List<String> lines2 = List.of(
            "xmul(2,4)&mul[3,7]!^don't()_mul(5,5)+mul(32,64](mul(11,8)undo()?mul(8,5))",
            "Sequences like mul(4*, mul(6,9!, ?(12,34), or mul ( 2 , 4 ) do nothing",
            "mul(1, 3)mul (2,5)",
            "don't()mul(1,3)mul(2,5)",
            "mul(1,4)don't()mul(1,3)mul(2,5)"
    );

    @Test
    public void test1() {
        Day3 sut = new Day3();
        Assertions.assertEquals("161", sut.part1(lines1));
    }

    @Test
    public void test2() {
        Day3 sut = new Day3();
        Assertions.assertEquals("48", sut.part2(lines2));
    }

}
