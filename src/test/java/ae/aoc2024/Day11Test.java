package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day11Test {

    @Test
    public void test1() {
        Day11 sut = new Day11();
        String line1 = "0 1 10 99 999";
        Assertions.assertEquals(7L, sut.part(line1, 1));
        String line2 = "125 17";
        Assertions.assertEquals(22L, sut.part(line2, 6));
        Assertions.assertEquals(55312L, sut.part(line2, 25));
    }

}
