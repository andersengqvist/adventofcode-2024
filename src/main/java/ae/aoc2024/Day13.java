package ae.aoc2024;

import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static ae.util.FileUtil.lines;

public class Day13 implements Day {

    public static void main(String[] args) throws IOException {
        Day13 day = new Day13();
        List<String> lines = lines("day13.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        return "" + parse(lines, BigInteger.ZERO).stream()
                .mapToLong(ClawMachine::solve)
                //.peek(r -> System.out.println("Result " + r))
                .sum();
    }

    @Override
    public String part2(final List<String> lines) {
        return "" + parse(lines, new BigInteger("10000000000000")).stream().mapToLong(ClawMachine::solve).sum();
    }

    private static final Pattern PPAT = Pattern.compile("Prize: X=(\\d+), Y=(\\d+)");
    private List<ClawMachine> parse(final List<String> lines, BigInteger addTarget) {
        List<ClawMachine> machines = new ArrayList<>();
        int i = 0;
        while (i < lines.size() - 2) {
            Button bA = parseButton(lines.get(i++));
            Button bB = parseButton(lines.get(i++));
            String l = lines.get(i++);
            Matcher m = PPAT.matcher(l);
            if (m.find()) {
                machines.add(
                        new ClawMachine(bA, bB,
                                new BigInteger(m.group(1)).add(addTarget),
                                new BigInteger(m.group(2)).add(addTarget)));
                i++;
            } else {
                throw new IllegalArgumentException("Failed to parse " + l);
            }
        }
        return machines;
    }

    private static final Pattern BPAT = Pattern.compile("Button .: X\\+(\\d+), Y\\+(\\d+)");
    private Button parseButton(final String line) {
        Matcher m = BPAT.matcher(line);
        if (m.find()) {
            return new Button(new BigInteger(m.group(1)), new BigInteger(m.group(2)));
        }
        throw new IllegalArgumentException(line);
    }

    private record Button(BigInteger x, BigInteger y) {
    }

    private static class ClawMachine {
        private final Button buttonA;
        private final Button buttonB;
        private final BigInteger targetX;
        private final BigInteger targetY;

        private ClawMachine(Button buttonA, Button buttonB, BigInteger targetX, BigInteger targetY) {
            this.buttonA = buttonA;
            this.buttonB = buttonB;
            this.targetX = targetX;
            this.targetY = targetY;
        }

        public long solve() {
            //System.out.println("--------------------------------------------------------");
            final Equation e11 = new Equation(buttonA.x(), buttonB.x(), targetX);
            final Equation e12 = new Equation(buttonA.y(), buttonB.y(), targetY);

            //System.out.println(e11);
            //System.out.println(e12);

            final Equation e21 = e11.multiply(buttonA.y());
            final Equation e22 = e12.multiply(buttonA.x());

            //System.out.println("---");
            //System.out.println(e21);
            //System.out.println(e22);

            final Equation e3;
            if (e21.array[1].compareTo(e22.array[1]) > 0) {
                e3 = e21.subtract(e22);
            } else {
                e3 = e22.subtract(e21);
            }

            //System.out.println("---");
            //System.out.println(e3);

            if (e3.array[1].equals(BigInteger.ZERO)) {
                // Many solutions
                long numApress = tryPress(buttonA);
                long numBpress = tryPress(buttonB);
                //System.out.println("A press " + numApress + " OR B press " + numBpress);
                return Math.min(numApress*3L, numBpress);
            } if (e3.array[2].equals(BigInteger.ZERO)) {
                //BigInteger numApress = BigInteger.ZERO;
                //Equation e4 = e11.setVar(0, numApress);

                long numApress = tryPress(buttonA);
                if (numApress == Long.MAX_VALUE) {
                    return 0;
                } else {
                    return numApress * 3L;
                }
                /*
                System.out.println("---");
                System.out.println(e4);
                if (e4.array[2].mod(e4.array[1]).equals(BigInteger.ZERO)) {
                    BigInteger numBpress = e4.array[2].divide(e4.array[1]);
                    System.out.println("A press " + numApress + ", B press " + numBpress);
                    return numApress.longValue() * 3L + numBpress.longValue();
                } else {
                    throw new IllegalArgumentException("WTF!");
                }
                */
            } else if (e3.array[2].mod(e3.array[1]).equals(BigInteger.ZERO)) {
                // We have one solution, hurray!
                BigInteger numBpress = e3.array[2].divide(e3.array[1]);
                Equation e4 = e11.setVar(1, numBpress);
                //System.out.println("B press " + numBpress);
                //System.out.println("---");
                //System.out.println(e4);
                if (e4.array[2].mod(e4.array[0]).equals(BigInteger.ZERO)) {
                    BigInteger numApress = e4.array[2].divide(e4.array[0]);
                    //System.out.println("A press " + numApress + ", B press " + numBpress);
                    return numApress.longValue() * 3L + numBpress.longValue();
                } else {
                    //System.out.println("Button A" + buttonA);
                    //System.out.println("Button B" + buttonB);
                    //System.out.println(targetX + ", " + targetY);
                    // Integer number of b press, but float number of A press
                    return 0;
                }

            } else {
                // no solution
                return 0;
            }
        }

        private long tryPress(final Button button) {
            NumClicks numPressX = findClicks(this.targetX, button.x());
            NumClicks numPressY = findClicks(this.targetY, button.y());
            NumClicks numClicks = numPressX.merge(numPressY);

            //System.out.println("press " + numClicks);
            if (numClicks instanceof Exactly) {
                return ((Exactly) numClicks).numClicks;
            } else {
                return Long.MAX_VALUE;
            }
        }

        private NumClicks findClicks(BigInteger target, BigInteger incrementor) {
            if (incrementor.equals(BigInteger.ZERO)) {
                if (target.equals(BigInteger.ZERO)) {
                    return Any.INSTANCE;
                } else {
                    return None.INSTANCE;
                }
            } else if (target.mod(incrementor).equals(BigInteger.ZERO)) {
                return new Exactly(target.divide(incrementor).longValue());
            } else {
                throw new IllegalArgumentException("WTF");
            }
        }
    }

    private abstract static class NumClicks {
        public abstract NumClicks merge(NumClicks other);
    }

    private static final class None extends NumClicks {
        public static final None INSTANCE = new None();
        @Override
        public NumClicks merge(final NumClicks other) {
            return this;
        }
        @Override
        public String toString() {
            return "None";
        }
    }

    private static final class Exactly extends NumClicks {
        private final long numClicks;

        private Exactly(long numClicks) {
            this.numClicks = numClicks;
        }

        @Override
        public NumClicks merge(final NumClicks other) {
            if (other instanceof None) {
                return other;
            } else if (other instanceof Any) {
                return this;
            } else {
                if (this.numClicks == ((Exactly) other).numClicks) {
                    return this;
                } else {
                    return None.INSTANCE;
                }
            }
        }
        @Override
        public String toString() {
            return "Exactly " + this.numClicks;
        }
    }

    private static final class Any extends NumClicks {
        public static final Any INSTANCE = new Any();
        @Override
        public NumClicks merge(final NumClicks other) {
            return other;
        }
        @Override
        public String toString() {
            return "Any";
        }
    }

    private static class Equation {
        private final BigInteger[] array;

        public Equation(BigInteger... array) {
            this.array = array;
        }

        public Equation subtract(Equation other) {
            // Does only work if the same set values!
            BigInteger[] newArray = new BigInteger[array.length];
            for (int i=0; i<array.length; ++i) {
                newArray[i] = array[i].subtract(other.array[i]);
            }
            return new Equation(newArray);
        }

        public Equation multiply(BigInteger other) {
            BigInteger[] newArray = new BigInteger[array.length];
            for (int i=0; i<array.length; ++i) {
                newArray[i] = array[i].multiply(other);
            }
            return new Equation(newArray);
        }

        public Equation setVar(int index, BigInteger val) {
            BigInteger[] newArray = new BigInteger[array.length];
            System.arraycopy(array, 0, newArray, 0, array.length);

            BigInteger solved = array[index].multiply(val);
            newArray[index] = BigInteger.ZERO;
            newArray[newArray.length-1] = array[array.length-1].subtract(solved);

            return new Equation(newArray);
        }

        @Override
        public String toString() {
            StringBuilder b = new StringBuilder();
            for (int i=0; i<array.length; ++i) {
                if (i == array.length - 1) {
                    b.append(" = ").append(array[i]);
                } else {
                    if (array[i].equals(BigInteger.ZERO)) {
                        b.append(BigInteger.ZERO).append(" + ");
                    } else {
                        b.append(array[i]).append("X").append(i).append(" + ");
                    }
                }
            };
            return b.toString();
        }
    }

    /*
    private long play(ClawMachine m) {
        System.out.println("Press A until we are there");
        while (m.isUnderTarget()) {
            m.pressA();
        }
        boolean cont = true;
        while (cont) {
            cont = false;
            while (!m.isUnderTarget() && m.hasPressedA()) {
                System.out.println("Depress A until we are under");
                m.depressA();
                cont = true;
            }
            while (m.isUnderTarget()) {
                System.out.println("Press B until we are there");
                m.pressB();
                cont = true;
            }
        }
        return m.minCost();
    }

    private static class Button {
        private final long x;
        private final long y;
        private long numPress;
        private Button(long x, long y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class ClawMachine {
        private final Button buttonA;
        private final Button buttonB;
        private final long targetX;
        private final long targetY;
        private long currX = 0;
        private long currY = 0;
        private long tokenCost;
        private final Set<WinningMove> winningMoves = new HashSet<>();

        private ClawMachine(Button buttonA, Button buttonB, long targetX, long targetY) {
            this.buttonA = buttonA;
            this.buttonB = buttonB;
            this.targetX = targetX;
            this.targetY = targetY;
        }

        public boolean isUnderTarget() {
            return currX < targetX && currY < targetY;
        }
        public boolean hasPressedA() {
            return buttonA.numPress > 0;
        }
        public boolean hasPressedB() {
            return buttonB.numPress > 0;
        }
        public void pressA() {
            press(buttonA);
            tokenCost += 3;
            checkWin();
        }

        public void pressB() {
            press(buttonB);
            tokenCost += 1;
            checkWin();
        }

        private void press(Button button) {
            currX += button.x;
            currY += button.y;
            button.numPress++;
        }

        public void depressA() {
            depress(buttonA);
            tokenCost -= 3;
            checkWin();
        }

        public void depressB() {
            depress(buttonB);
            tokenCost -= 1;
            checkWin();
        }

        private void depress(Button button) {
            currX -= button.x;
            currY -= button.y;
            button.numPress--;
        }

        private void checkWin() {
            if (currX == targetX && currY == targetY) {
                winningMoves.add(new WinningMove(buttonA.numPress, buttonB.numPress, tokenCost));
            }
        }

         private long minCost() {
             long result = winningMoves.stream().mapToLong(w -> w.tokenCost).min().orElse(0);
             System.out.println("Min cost: " + result);
             return result;
         }
    }
*/
    private record WinningMove(long numAPress, long numBPress, long tokenCost) {
    }
}
