package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day21Test {
    private final List<String> lines1 = List.of(
            "029A",
            "980A",
            "179A",
            "456A",
            "379A"
    );

    @Test
    public void test1() {
        Day21 sut = new Day21();
        Assertions.assertEquals("126384", sut.part1(lines1));
    }

    // A -> < : 4, 10
    // < -> > : 3
    // > -> A : 2, 5
    @Test
    public void test112() {
        Day21 sut = new Day21();
        Assertions.assertEquals("1", sut.partTest(List.of("<",">","A", "<>A"), 4));
    }

    @Test
    public void test2() {
        Day21 sut = new Day21();
        Assertions.assertEquals("154115708116294", sut.part2(lines1));
    }

}
