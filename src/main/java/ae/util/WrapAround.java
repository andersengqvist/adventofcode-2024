package ae.util;

import java.math.BigInteger;

public class WrapAround {

    public static int step(int pos, int velocity, int size) {
        return (((pos + velocity) % size) + size) % size;
    }

    public static long step(long pos, long velocity, long size) {
        return (((pos + velocity) % size) + size) % size;
    }

    public static int stepTimes(int pos, int velocity, int size, int times) {
        int newPos = pos;
        for (int i=0; i<times; ++i) {
            newPos = step(newPos, velocity, size);
        }
        return newPos;
    }

    public static long stepTimes(long pos, long velocity, long size, long times) {
        return (((pos + velocity * times) % size) + size) % size;
    }

    public static BigInteger stepTimes(BigInteger pos, BigInteger velocity, BigInteger size, BigInteger times) {
        BigInteger distMoved = velocity.multiply(times);
        BigInteger newPos = pos.add(distMoved);
        return newPos.mod(size);
    }

}
