package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day17Test {
    private final List<String> lines1 = List.of(
            "Register A: 729",
            "Register B: 0",
            "Register C: 0",
            "",
            "Program: 0,1,5,4,3,0"
    );

    // If register A contains 10, the program 5,0,5,1,5,4 would output 0,1,2.

    private final List<String> lines2 = List.of(
            "Register A: 10",
            "Register B: 0",
            "Register C: 0",
            "",
            "Program: 5,0,5,1,5,4"
    );
//If register A contains 2024, the program 0,1,5,4,3,0 would output 4,2,5,6,7,7,7,7,3,1,0 and leave 0 in register A.

    private final List<String> lines3 = List.of(
            "Register A: 2024",
            "Register B: 0",
            "Register C: 0",
            "",
            "Program: 0,1,5,4,3,0"
    );

    @Test
    public void test1() {
        Day17 sut = new Day17();
        Assertions.assertEquals("4,6,3,5,6,3,5,2,1,0", sut.part1(lines1));
        Assertions.assertEquals("0,1,2", sut.part1(lines2));
        Assertions.assertEquals("4,2,5,6,7,7,7,7,3,1,0", sut.part1(lines3));
    }

    @Test
    public void test2() {
        Day17 sut = new Day17();
        Assertions.assertEquals("", sut.part2(lines1));
    }

}
