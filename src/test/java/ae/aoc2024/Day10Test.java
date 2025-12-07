package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day10Test {
    private final List<String> lines1 = List.of(
            "...0...",
            "...1...",
            "...2...",
            "6543456",
            "7.....7",
            "8.....8",
            "9.....9"
    );
    private final List<String> lines2 = List.of(
            "..90..9",
            "...1.98",
            "...2..7",
            "6543456",
            "765.987",
            "876....",
            "987...."
    );

    private final List<String> lines3 = List.of(
            "10..9..",
            "2...8..",
            "3...7..",
            "4567654",
            "...8..3",
            "...9..2",
            ".....01"
    );

    private final List<String> lines4 = List.of(
            "89010123",
            "78121874",
            "87430965",
            "96549874",
            "45678903",
            "32019012",
            "01329801",
            "10456732"
    );

    private final List<String> lines5 = List.of(
            ".....0.",
            "..4321.",
            "..5..2.",
            "..6543.",
            "..7..4.",
            "..8765.",
            "..9...."
    );

    private final List<String> lines6 = List.of(
            "..90..9",
            "...1.98",
            "...2..7",
            "6543456",
            "765.987",
            "876....",
            "987...."
    );

    private final List<String> lines7 = List.of(
            "012345",
            "123456",
            "234567",
            "345678",
            "4.6789",
            "56789."
    );

    @Test
    public void test1() {
        Day10 sut = new Day10();
        Assertions.assertEquals("2", sut.part1(lines1));
        Assertions.assertEquals("4", sut.part1(lines2));
        Assertions.assertEquals("3", sut.part1(lines3));
        Assertions.assertEquals("36", sut.part1(lines4));
    }

    @Test
    public void test2() {
        Day10 sut = new Day10();
        Assertions.assertEquals("81", sut.part2(lines4));
        Assertions.assertEquals("3", sut.part2(lines5));
        Assertions.assertEquals("13", sut.part2(lines6));
        Assertions.assertEquals("227", sut.part2(lines7));
    }

}
