package ae.aoc2024;

import ae.util.EnumPermutator;

import java.io.IOException;
import java.math.BigInteger;
import java.util.List;
import java.util.stream.Stream;

import static ae.util.ArrayUtil.toBigIntArray;
import static ae.util.FileUtil.lines;

public class Day7 implements Day {

    public static void main(String[] args) throws IOException {
        Day7 day = new Day7();
        List<String> lines = lines("day7.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        return "" + fromLines1(lines)
                .filter(Equation1::isValid)
                .map(Equation1::getResult)
                .reduce(BigInteger.ZERO, BigInteger::add);
    }

    @Override
    public String part2(final List<String> lines) {
        return "" + fromLines2(lines)
                .filter(Equation2::isValid)
                .map(Equation2::getResult)
                .reduce(BigInteger.ZERO, BigInteger::add);
    }

    private Stream<Equation1> fromLines1(List<String> lines) {
        return lines.stream().map(String::trim).filter(l -> !l.isEmpty()).map(this::fromLine1);
    }

    private Equation1 fromLine1(String line) {
        String[] s1 = line.split(":");
        BigInteger result = new BigInteger(s1[0].trim());
        BigInteger[] numbers = toBigIntArray(s1[1], "\\s+");
        return new Equation1(result, numbers);
    }

    private Stream<Equation2> fromLines2(List<String> lines) {
        return lines.stream().map(String::trim).filter(l -> !l.isEmpty()).map(this::fromLine2);
    }

    private Equation2 fromLine2(String line) {
        String[] s1 = line.split(":");
        BigInteger result = new BigInteger(s1[0].trim());
        BigInteger[] numbers = toBigIntArray(s1[1], "\\s+");
        return new Equation2(result, numbers);
    }

    private static class Equation1 {
        private final BigInteger result;
        private final BigInteger[] numbers;

        private Equation1(BigInteger result, BigInteger[] numbers) {
            this.result = result;
            this.numbers = numbers;
        }

        public boolean isValid() {
            EnumPermutator<Operator1> ep = new EnumPermutator<>(Operator1.class, numbers.length - 1);
            do {
                Operator[] operators = ep.getPermutation();
                if (isValid(operators)) {
                    return true;
                }
            } while (ep.step());
            return false;
        }

        private boolean isValid(Operator[] operators) {
            BigInteger res = numbers[0];
            for (int i=0; i< operators.length; ++i) {
                res = operators[i].apply(res, numbers[i + 1]);
            }
            return result.equals(res);
        }

        public BigInteger getResult() {
            return this.result;
        }

        @Override
        public String toString() {
            StringBuilder b = new StringBuilder();
            b.append(this.result).append(": ");
            for (BigInteger i : this.numbers) {
                b.append(i).append(" ");
            }
            return b.toString();
        }

    }

    public interface Operator {
        public char getSymbol();
        public BigInteger apply(final BigInteger l1, final BigInteger l2);
    }

    public enum Operator1 implements Operator {
        PLUS('+'),
        MULT('*');
        private final char symbol;

        Operator1(char symbol) {
            this.symbol = symbol;
        }

        @Override
        public char getSymbol() {
            return symbol;
        }

        @Override
        public BigInteger apply(final BigInteger l1, final BigInteger l2) {
            return switch (this) {
                case PLUS -> l1.add(l2);
                case MULT -> l1.multiply(l2);
            };
        }
    }

    private static class Equation2 {
        private final BigInteger result;
        private final BigInteger[] numbers;

        private Equation2(BigInteger result, BigInteger[] numbers) {
            this.result = result;
            this.numbers = numbers;
        }

        public boolean isValid() {
            EnumPermutator<Operator2> ep = new EnumPermutator<>(Operator2.class, numbers.length - 1);
            do {
                Operator[] operators = ep.getPermutation();
                if (isValid(operators)) {
                    return true;
                }
            } while (ep.step());
            return false;
        }

        private boolean isValid(Operator[] operators) {
            BigInteger res = numbers[0];
            for (int i=0; i< operators.length; ++i) {
                res = operators[i].apply(res, numbers[i + 1]);
            }
            return result.equals(res);
        }

        public BigInteger getResult() {
            return this.result;
        }

        @Override
        public String toString() {
            StringBuilder b = new StringBuilder();
            b.append(this.result).append(": ");
            for (BigInteger i : this.numbers) {
                b.append(i).append(" ");
            }
            return b.toString();
        }

    }

    public enum Operator2 implements Operator {
        PLUS('+'),
        MULT('*'),
        CONC('|');
        private final char symbol;

        Operator2(char symbol) {
            this.symbol = symbol;
        }

        @Override
        public char getSymbol() {
            return symbol;
        }

        @Override
        public BigInteger apply(final BigInteger l1, final BigInteger l2) {
            return switch (this) {
                case PLUS -> l1.add(l2);
                case MULT -> l1.multiply(l2);
                case CONC -> new BigInteger(l1.toString() + l2.toString());
            };
        }
    }

}
