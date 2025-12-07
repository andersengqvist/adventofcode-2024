package ae.aoc2024;

import ae.util.MyMath;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static ae.aoc2024.Day17.Computer.Status.ABORT;
import static ae.aoc2024.Day17.Computer.Status.CONTINUE;
import static ae.aoc2024.Day17.Computer.Status.FINISHED;
import static ae.util.FileUtil.lines;

public class Day17 implements Day {

    public static void main(String[] args) throws IOException {
        Day17 day = new Day17();
        List<String> lines = lines("day17.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        Computer c = build(lines);
        c.runProgram();
        return c.output();
    }

    @Override
    public String part2(final List<String> lines) {
        Computer c = build(lines);

        // 190615638936497 is too high
        // 190615597431823

        // 5
        // 53 57
        // 532
        // -5322- 5325
        // -53220 53251- 53256
        // 532201 532514- 532564 532566
        // 5322010 5325143-
        // 2,4,1,2,7,5,0,3,1,7,4,1,5,5,3,0
        //c.correctProgram(05325640L, 1L, new int[] {7,4,1,5,5,3,0});
        c.correctProgram(05325640000000000L, 05325670000000000L);

        return "";
    }

    public Computer build(List<String> lines) {
        int a = Integer.parseInt(lines.get(0).substring(12).trim());
        int b = Integer.parseInt(lines.get(1).substring(12).trim());
        int c = Integer.parseInt(lines.get(2).substring(12).trim());
        String[] p = lines.get(4).substring(9).trim().split(",");
        int[] program = new int[p.length];
        for (int i=0; i<p.length; ++i) {
            program[i] = Integer.parseInt(p[i]);
        }
        return new Computer(program, a, b, c);
    }

    public static class Computer {
        private final int[] program;
        private long registerA;
        private long registerB;
        private long registerC;
        private int pointer = 0;
        private final List<Integer> output = new ArrayList<>();

        public Computer(int[] program, int registerA, int registerB, int registerC) {
            this.program = program;
            this.registerA = registerA;
            this.registerB = registerB;
            this.registerC = registerC;
        }

        public void correctProgram() {
            long regA = 0;
            while (regA <= 05325645134236017L) {
                if (runProgramCheck(regA, program)) {
                    System.out.println("Reg A: " + strVar(regA) + " -> " + output());
                    break;
                }
                regA += 1;
            }
        }

        public void correctProgram(final long from, final long to) {
            long regA = from;
            while (regA <= to) {
                if (runProgramCheck(regA, program)) {
                    System.out.println("Reg A: " + strVar(regA) + " -> " + output());
                    break;
                }
                regA += 1;
            }
        }

        public void correctProgram(final int[] expected) {
            //final long rAA = 0;//registerA;
            //long prevA = -1;
            long regA = 0;
            while (regA <= 1024L*1024L*8L) {
                if (runProgramCheck(regA, expected)) {
                    //System.out.println("Found it!");
                    System.out.println("Reg A: " + strVar(regA) + " -> " + output());
                }
                    //if (output.size() > 7) {
                        //System.out.println("Checking "+ Long.toOctalString(regA));
                        //System.out.println(output());
                        //if (prevA > 0) {
                            //System.out.println("Diff " + Long.toOctalString(regA - prevA));
                        //}
                        //prevA = regA;
                    //}
                regA += 1;//65536L;

            }
        }

        public void correctProgram(final long start, final long adder, final int[] expected) {
            //Set<Long> correct = new HashSet<>();
            //final long rAA = 0;//registerA;
            //long prevA = -1;
            long regA = start;
            long idx = 0;
            while (idx < 8L) {
                System.out.println("Checking: " + strVar(regA));
                if (runProgramCheck(regA, expected)) {
                    //System.out.println("Found it!");
                    System.out.println("Reg A: " + strVar(regA) + " -> " + output());
                    //correct.add(regA % 1000L);
                }
                regA += adder;//65536L;
                ++idx;
            }
            //for (Long c : correct) {
            //    System.out.println("Reg A: " + strVar(c));
            //}
        }

        private boolean runProgramCheck(final long regA, final int[] expected) {
            registerA = regA;
            registerB = 0;
            registerC = 0;
            pointer = 0;
            output.clear();
            while (pointer < program.length) {
                runInstruction();
                Status status = check(expected);
                if (status == ABORT) {
                    return false;
                } else if (status == FINISHED) {
                    return true;
                }
            }
            return false;
        }

        public enum Status {
            ABORT, CONTINUE, FINISHED;
        }
        private Status check(final int[] expected) {
            for (int i=0; i<output.size() && i<expected.length; ++i) {
                if (output.get(i) != expected[i]) {
                    return ABORT;
                }
            }
            if (output.size() < expected.length) {
                return CONTINUE;
            } else if (output.size() == expected.length) {
                return FINISHED;
            } else {
                throw new IndexOutOfBoundsException("WTF");
            }
        }

        public void runProgram() {
            while (pointer < program.length) {
                runInstruction();
            }
        }

        private void runInstruction() {
            int instruction = program[pointer];
            int operand = program[pointer + 1];
            switch (instruction) {
                case 0 -> adv(operand);
                case 1 -> bxl(operand);
                case 2 -> bst(operand);
                case 3 -> jnz(operand);
                case 4 -> bxc(operand);
                case 5 -> out(operand);
                case 6 -> bdv(operand);
                case 7 -> cdv(operand);
                default -> throw new IllegalStateException("Unknown " + instruction);
            };
        }

        public void print() {
            System.out.println("Register A: " + registerA + ", oct: " + Long.toOctalString(registerA) + ", bin" + Long.toBinaryString(registerA));
            System.out.println("Register B: " + registerB + ", oct: " + Long.toOctalString(registerB) + ", bin" + Long.toBinaryString(registerB));
            System.out.println("Register C: " + registerC + ", oct: " + Long.toOctalString(registerC) + ", bin" + Long.toBinaryString(registerC));
            System.out.println();
            System.out.println("Out: " + output);
        }

        /**
         * The adv instruction (opcode 0) performs division.
         * The numerator is the value in the A register.
         * The denominator is found by raising 2 to the power of the instruction's combo operand.
         * (So, an operand of 2 would divide A by 4 (2^2);
         * an operand of 5 would divide A by 2^B.)
         * The result of the division operation is truncated to an integer and then written to the A register.
         */
        public void adv(int operand) {
            //System.out.print("A = A / 2^" + strCombo(operand) + " = ");
            //System.out.print(registerA + " / " + MyMath.pow(2, combo(operand)) + " = ");
            registerA = registerA / MyMath.pow(2, combo(operand));
            //printVar(registerA);
            pointer += 2;
        }

        private void printVar(long var) {
            System.out.println("Dec: " + var + ", oct: " + Long.toOctalString(var) + ", bin" + Long.toBinaryString(var));
        }

        private String strVar(long var) {
            return "Dec: " + var + ", oct: " + Long.toOctalString(var) + ", bin: " + Long.toBinaryString(var);
        }

        /**
         * The bxl instruction (opcode 1) calculates the bitwise XOR of register B and the instruction's literal operand,
         * then stores the result in register B.
         */
        public void bxl(int operand) {
            //System.out.print("B = B XOR " + operand + " = ");
            //System.out.print(Long.toBinaryString(registerB) + " XOR " + Long.toBinaryString(operand) + " = ");
            registerB = registerB ^ operand;
            //printVar(registerB);
            pointer += 2;
        }

        /**
         * The bst instruction (opcode 2) calculates the value of its combo operand modulo 8
         * (thereby keeping only its lowest 3 bits), then writes that value to the B register.
         */
        public void bst(int operand) {
            //System.out.print("B = " + strCombo(operand) + " % 8 = ");
            registerB = combo(operand) % 8;
            //printVar(registerB);
            pointer += 2;
        }

        /**
         * The jnz instruction (opcode 3) does nothing if the A register is 0.
         * However, if the A register is not zero
         * , it jumps by setting the instruction pointer to the value of its literal operand;
         * if this instruction jumps, the instruction pointer is not increased by 2 after this instruction.
         */
        public void jnz(int operand) {
            if (registerA != 0) {
                //System.out.println("Jump " + operand);
                pointer = operand;
            } else {
                pointer += 2;
            }
        }

        /**
         * The bxc instruction (opcode 4) calculates the bitwise XOR of register B and register C,
         * then stores the result in register B.
         * (For legacy reasons, this instruction reads an operand but ignores it.)
         */
        public void bxc(int operand) {
            //System.out.print("B = B XOR C = ");
            //System.out.print(Long.toBinaryString(registerB) + " XOR " + Long.toBinaryString(registerC) + " = ");
            registerB = registerB ^ registerC;
            //printVar(registerB);
            pointer += 2;
        }

        /**
         * The out instruction (opcode 5) calculates the value of its combo operand modulo 8,
         * then outputs that value. (If a program outputs multiple values, they are separated by commas.)
         */
        public void out(int operand) {
            //System.out.println("OUT " + strCombo(operand) + " % 8 = " + (combo(operand) % 8L));
            output.add((int) (combo(operand) % 8L));
            pointer += 2;
        }

        /**
         * The bdv instruction (opcode 6) works exactly like the adv instruction
         * except that the result is stored in the B register.
         * (The numerator is still read from the A register.)
         */
        public void bdv(int operand) {
            //System.out.print("B = A / 2^" + strCombo(operand) + " = ");
            //System.out.print(registerA + " / " + MyMath.pow(2, combo(operand)) + " = ");
            registerB = registerA / (MyMath.pow(2L, combo(operand)));
            //printVar(registerB);
            pointer += 2;
        }

        /**
         * The cdv instruction (opcode 7) works exactly like the adv instruction except that the result is stored in the C register. (The numerator is still read from the A register.)
         */
        public void cdv(int operand) {
            //System.out.print("C = A / 2^" + strCombo(operand) + " = ");
            //System.out.print(registerA + " / " + MyMath.pow(2, combo(operand)) + " = ");
            registerC = registerA / (MyMath.pow(2L, combo(operand)));
            //printVar(registerC);
            pointer += 2;
        }

        /**
         * Combo operands 0 through 3 represent literal values 0 through 3.
         * Combo operand 4 represents the value of register A.
         * Combo operand 5 represents the value of register B.
         * Combo operand 6 represents the value of register C.
         * Combo operand 7 is reserved and will not appear in valid programs.
         */
        private long combo(final int operand) {
            return switch (operand) {
                case 0, 1, 2, 3 -> operand;
                case 4 -> registerA;
                case 5 -> registerB;
                case 6 -> registerC;
                default -> throw new IllegalStateException("Combo operand " + operand);
            };
        }

        private String strCombo(final int operand) {
            return switch (operand) {
                case 0, 1, 2, 3 -> "" + operand;
                case 4 -> "A";
                case 5 -> "B";
                case 6 -> "C";
                default -> throw new IllegalStateException("Combo operand " + operand);
            };
        }

        public String output() {
            return output.stream().map(i -> Integer.toString(i)).collect(Collectors.joining(","));
        }
    }
}
