package ae.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class EnumPermutatorTest {

    public enum Single {
        ONE("1");
        private final String s;
        Single(String s) {
            this.s = s;
        }
        @Override
        public String toString() {
            return s;
        }
    }

    public enum Triple {
        ZERO("0"),
        ONE("1"),
        TWO("2");
        private final String s;
        Triple(String s) {
            this.s = s;
        }
        @Override
        public String toString() {
            return s;
        }
    }

    @Test
    public void testSingleValueEnum() {
        EnumPermutator<Single> ep = new EnumPermutator<>(Single.class, 3);
        print(ep.getPermutation());
        assertFalse(ep.step());
    }

    @Test
    public void testTripleValueEnum() {
        int permutations = 0;
        EnumPermutator<Triple> ep = new EnumPermutator<>(Triple.class, 4);
        do {
            print(ep.getPermutation());
            ++permutations;
        } while (ep.step());
        assertEquals(3 * 3 * 3 * 3, permutations);
        //print(ep.getPermutation());
        //Assertions.assertFalse(ep.step());
    }


    @Test
    public void testTripleValueEnum2() {
        int permutations = 0;
        EnumPermutator<Triple> ep = new EnumPermutator<>(Triple.class, 8);
        do {
            //print(ep.getPermutation());
            ++permutations;
        } while (ep.step());
        assertEquals(3 * 3 * 3 * 3 * 3 * 3 * 3 * 3, permutations);
        //print(ep.getPermutation());
        //Assertions.assertFalse(ep.step());
    }


    private void print(final Enum<?>[] singles) {
        for (Enum<?> s : singles) {
            System.out.print(s);
        }
        System.out.println();
    }
}
