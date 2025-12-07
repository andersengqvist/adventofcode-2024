package ae.util;

public class MyMath {

    public static int pow(int base, int times) {
        int result = 1;
        for (int i=0; i<times; ++i) {
            result *= base;
        }
        return result;
    }

    public static long pow(long base, long times) {
        long result = 1;
        for (long i=0; i<times; ++i) {
            result *= base;
        }
        return result;
    }
}
