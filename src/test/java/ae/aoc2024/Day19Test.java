package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day19Test {
    private final List<String> lines1 = List.of(
            "r, wr, b, g, bwu, rb, gb, br",
            "",
            "brwrr",
            "bggr",
            "gbbr",
            "rrbgbr",
            "ubwu",
            "bwurrg",
            "brgr",
            "bbrgwb"
    );

    @Test
    public void test1() {
        Day19 sut = new Day19();
        Assertions.assertEquals("6", sut.part1(lines1));
    }

    /**
     * a ab b bc c cd d
     *-
     * - abc -
     * a-b-c
     * ab-c
     * a-bc
     * - abcd -
     * a-b-c-d
     * ab-c-d
     * a-bc-d
     * a-b-cd
     * ab-cd
     *-
     * wtf!
     */
    @Test
    public void test2() {
        Day19 sut = new Day19();
        Assertions.assertEquals("16", sut.part2(lines1));
    }

}
