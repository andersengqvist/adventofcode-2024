package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day22Test {
    private final List<String> lines1 = List.of(
            "1",
            "10",
            "100",
            "2024"
    );

    private final List<String> lines2 = List.of(
            "1",
            "2",
            "3",
            "2024"
    );

    @Test
    public void test0() {
        Assertions.assertEquals(15887950, Day22.nextSecretNumber(123));
        Assertions.assertEquals(16495136, Day22.nextSecretNumber(15887950));
        Assertions.assertEquals(527345, Day22.nextSecretNumber(16495136));
        Assertions.assertEquals(704524, Day22.nextSecretNumber(527345));
        Assertions.assertEquals(1553684, Day22.nextSecretNumber(704524));
        Assertions.assertEquals(12683156, Day22.nextSecretNumber(1553684));
        Assertions.assertEquals(11100544, Day22.nextSecretNumber(12683156));
        Assertions.assertEquals(12249484, Day22.nextSecretNumber(11100544));
        Assertions.assertEquals(7753432, Day22.nextSecretNumber(12249484));
        Assertions.assertEquals(5908254, Day22.nextSecretNumber(7753432));
    }

    @Test
    public void test1() {
        Day22 sut = new Day22();
        Assertions.assertEquals("37327623", sut.part1(lines1));
    }

    /**
     *      123: 3
     * 15887950: 0 (-3)
     * 16495136: 6 (6)
     *   527345: 5 (-1)
     *   704524: 4 (-1)
     *  1553684: 4 (0)
     * 12683156: 6 (2)
     * 11100544: 4 (-2)
     * 12249484: 4 (0)
     *  7753432: 2 (-2)
     */
    @Test
    public void testBuf() {
        Day22.DiffBuffer sut = new Day22.DiffBuffer((byte) 3);
        sut.offer((byte) 0);
        sut.offer((byte) 6);
        sut.offer((byte) 5);
        sut.offer((byte) 4);

        Assertions.assertArrayEquals(new byte[] {-3, 6, -1, -1}, sut.currentAsByteArray());

        sut.offer((byte) 4);
        Assertions.assertArrayEquals(new byte[] {6, -1, -1, 0}, sut.currentAsByteArray());

        sut.offer((byte) 6);
        Assertions.assertArrayEquals(new byte[] {-1, -1, 0, 2}, sut.currentAsByteArray());
    }

    @Test
    public void test2() {
        Day22 sut = new Day22();
        Assertions.assertEquals("23", sut.part2(lines2));
    }

}
