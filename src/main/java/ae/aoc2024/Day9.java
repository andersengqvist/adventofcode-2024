package ae.aoc2024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static ae.util.FileUtil.lines;

public class Day9 implements Day {

    public static void main(String[] args) throws IOException {
        Day9 day = new Day9();
        List<String> lines = lines("day9.txt");
        System.out.println("Part 1: " + day.part1(lines));
        System.out.println("Part 2: " + day.part2(lines));
    }

    @Override
    public String part1(final List<String> lines) {
        int[] memory = buildMemory(lines.getFirst().trim());
        moveMemory(memory);
        return "" + checksum(memory);
    }

    @Override
    public String part2(final List<String> lines) {
        int[] memory = buildMemory(lines.getFirst().trim());
        moveMemory2(memory);
        return "" + checksum(memory);
    }

    private long checksum(final int[] memory) {
        long sum = 0;
        for (int i=0; i<memory.length; ++i) {
            if (memory[i] >= 0) {
                sum += (long) i * memory[i];
            }
        }
        return sum;
    }

    private void moveMemory(final int[] memory) {
        int beginIdx = 0;
        int endIdx = moveEndIdxToNextValid(memory, memory.length - 1);
        while (beginIdx < endIdx) {
            if (memory[beginIdx] < 0) {
                memory[beginIdx] = memory[endIdx];
                memory[endIdx] = -1;
                endIdx = moveEndIdxToNextValid(memory, endIdx);
            }
            ++beginIdx;
        }
        print(memory);
    }

    private int moveEndIdxToNextValid(final int[] memory, final int endIdx) {
        int newIdx = endIdx;
        while (memory[newIdx] < 0) {
            --newIdx;
        }
        return newIdx;
    }

    private void moveMemory2(final int[] memory) {
        int endIdx = findEnd(memory, memory.length);
        while (endIdx >= 0) {
            int beginIdx = findBegin(memory, endIdx);
            if (beginIdx >= 0) {
                int size = endIdx - beginIdx + 1;
                int firstFreeIdx = findFirstFree(memory, size, beginIdx - size + 1);
                if (firstFreeIdx >= 0) {
                    for (int i = 0; i < size; ++i) {
                        if (memory[firstFreeIdx + i] >= 0) {
                            throw new IllegalStateException("Trying to move to non free index: " + firstFreeIdx + i);
                        }
                        memory[firstFreeIdx + i] = memory[beginIdx + i];
                        memory[beginIdx + i] = -1;
                    }
                }
            }
            endIdx = findEnd(memory, beginIdx);
        }
        print(memory);
    }

    private int findFirstFree(final int[] memory, final int size, int upTo) {
        int i = 0;
        DOOO:
        while (i <= upTo) {
            if (memory[i] >= 0) {
                ++i;
            } else {
                for (int numFound = 1; numFound < size; ++numFound) {
                    if (memory[i+numFound] >= 0) {
                        i += numFound;
                        continue DOOO;
                    }
                }
                return i;
            }
        }
        return -1;
    }

    private int findBegin(final int[] memory, final int end) {
        int result = end;
        while (result > 0 && memory[result - 1] == memory[end]) {
            --result;
        }
        return result;
    }

    private int findEnd(final int[] memory, final int after) {
        int result = after - 1;
        while (result >= 0 && memory[result] < 0) {
            --result;
        }
        return result;
    }

    private static int[] buildMemory(String s) {
        int[] denseFormat = toInt(s.toCharArray());
        int charIdx = 0;
        print(denseFormat);
        int id = 0;
        int[] memory = new int[countSize(denseFormat)];
        int memIdx = 0;
        while (charIdx < denseFormat.length) {
            int fileLength = denseFormat[charIdx];
            for (int i=0; i<fileLength; ++i) {
                memory[memIdx++] = id;
            }
            if (charIdx + 1 < denseFormat.length) {
                int freeSpace = denseFormat[charIdx + 1];
                for (int i = 0; i < freeSpace; ++i) {
                    memory[memIdx++] = -1;
                }
            }
            ++id;
            charIdx += 2;
        }
        print(memory);
        return memory;
    }

    private static void print(final int[] intArray) {
/*
        for (int i : intArray) {
            if (i<0) {
                System.out.print('.');
            } else {
                System.out.print(i);
            }
        }
        System.out.println();
 */
    }

    private static int countSize(final int[] denseFormat) {
        int result = 0;
        for (int i : denseFormat) {
            result += i;
        }
        return result;
    }

    private static int[] toInt(final char[] charArray) {
        int[] result = new int[charArray.length];
        for (int i=0; i<charArray.length; ++i) {
            result[i] = Character.getNumericValue(charArray[i]);
        }
        return result;
    }
}
