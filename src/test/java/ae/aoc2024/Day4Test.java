package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day4Test {
    private final List<String> lines1 = List.of(
            "..X...",
            ".SAMX.",
            ".A..A.",
            "XMAS.S",
            ".X...."
    );

    private final List<String> lines2 = List.of(
            "MMMSXXMASM",
            "MSAMXMSMSA",
            "AMXSXMAAMM",
            "MSAMASMSMX",
            "XMASAMXAMM",
            "XXAMMXXAMA",
            "SMSMSASXSS",
            "SAXAMASAAA",
            "MAMMMXMMMM",
            "MXMXAXMASX"
    );

    private final List<String> lines3 = List.of(
            "M.S",
            ".A.",
            "M.S"
    );

    private final List<String> lines4 = List.of(
            ".M.S......" ,
            "..A..MSMS." ,
            ".M.S.MAA.." ,
            "..A.ASMSM." ,
            ".M.S.M...." ,
            ".........." ,
            "S.S.S.S.S." ,
            ".A.A.A.A.." ,
            "M.M.M.M.M." ,
            ".........."
    );


    @Test
    public void test1() {
        Day4 sut = new Day4();
        Assertions.assertEquals("4", sut.part1(lines1));
        Assertions.assertEquals("18", sut.part1(lines2));
    }

    @Test
    public void test2() {
        Day4 sut = new Day4();
        Assertions.assertEquals("1", sut.part2(lines3));
        Assertions.assertEquals("9", sut.part2(lines4));
    }

}
