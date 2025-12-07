package ae.util;

import java.math.BigInteger;
import java.util.List;

public class ArrayUtil {

    public static long[] toLongArray(String input, String regex) {
        return toLongArray(input.trim().split(regex));
    }

    public static long[] toLongArray(String[] input) {
        long[] result = new long[input.length];
        for (int i=0; i<input.length; ++i) {
            result[i] = Long.parseLong(input[i].trim());
        }
        return result;
    }

    public static BigInteger[] toBigIntArray(String input, String regex) {
        return toBigIntArray(input.trim().split(regex));
    }

    public static BigInteger[] toBigIntArray(String[] input) {
        BigInteger[] result = new BigInteger[input.length];
        for (int i=0; i<input.length; ++i) {
            result[i] = new BigInteger(input[i].trim());
        }
        return result;
    }

    public static char[][] toChar2DArray(final List<String> lines) {
        char[][] result = new char[lines.size()][];
        for (int i=0; i<lines.size(); ++i) {
            result[i] = lines.get(i).toCharArray();
        }
        return result;
    }
}
