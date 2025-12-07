package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day13Test {
    private final List<String> lines1 = List.of(
            "Button A: X+94, Y+34",
            "Button B: X+22, Y+67",
            "Prize: X=8400, Y=5400",
            "",
            "Button A: X+26, Y+66",
            "Button B: X+67, Y+21",
            "Prize: X=12748, Y=12176",
            "",
            "Button A: X+17, Y+86",
            "Button B: X+84, Y+37",
            "Prize: X=7870, Y=6450",
            "",
            "Button A: X+69, Y+23",
            "Button B: X+27, Y+71",
            "Prize: X=18641, Y=10279"
    );

    private final List<String> lines2 = List.of(
            "Button A: X+1, Y+2",
            "Button B: X+2, Y+4",
            "Prize: X=10, Y=20",
            "",
            "Button A: X+5, Y+10",
            "Button B: X+1, Y+2",
            "Prize: X=10, Y=20"
    );
    private final List<String> lines3 = List.of(
            "Button A: X+1, Y+0",
            "Button B: X+2, Y+0",
            "Prize: X=10, Y=0",
            "",
            "Button A: X+0, Y+10",
            "Button B: X+0, Y+2",
            "Prize: X=0, Y=20"
    );
    private final List<String> lines4 = List.of(
            "Button A: X+2, Y+3",
            "Button B: X+1, Y+1",
            "Prize: X=8, Y=12",
            "",
            "Button A: X+1, Y+1",
            "Button B: X+2, Y+3",
            "Prize: X=8, Y=12"
    );
    private final List<String> lines5 = List.of(
            "Button A: X+98, Y+77",
            "Button B: X+20, Y+50",
            "Prize: X=6014, Y=6131"
    );

    @Test
    public void test1() {
        Day13 sut = new Day13();
        Assertions.assertEquals("480", sut.part1(lines1));
        Assertions.assertEquals("11", sut.part1(lines2));
        Assertions.assertEquals("11", sut.part1(lines3));
        Assertions.assertEquals("16", sut.part1(lines4));
    }

    @Test
    public void test2() {
        Day13 sut = new Day13();
        Assertions.assertEquals("0", sut.part2(lines5));
    }

}
