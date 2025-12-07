package ae.aoc2024;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class Day23Test {
    private final List<String> lines1 = List.of(
            "kh-tc",
            "qp-kh",
            "de-cg",
            "ka-co",
            "yn-aq",
            "qp-ub",
            "cg-tb",
            "vc-aq",
            "tb-ka",
            "wh-tc",
            "yn-cg",
            "kh-ub",
            "ta-co",
            "de-co",
            "tc-td",
            "tb-wq",
            "wh-td",
            "ta-ka",
            "td-qp",
            "aq-cg",
            "wq-ub",
            "ub-vc",
            "de-ta",
            "wq-aq",
            "wq-vc",
            "wh-yn",
            "ka-de",
            "kh-ta",
            "co-tc",
            "wh-qp",
            "tb-vc",
            "td-yn"
    );

    @Test
    public void test1() {
        Day23 sut = new Day23();
        Assertions.assertEquals("7", sut.part1(lines1));
    }

    @Test
    public void test2() {
        Day23 sut = new Day23();
        Assertions.assertEquals("co,de,ka,ta", sut.part2(lines1));
    }

}
