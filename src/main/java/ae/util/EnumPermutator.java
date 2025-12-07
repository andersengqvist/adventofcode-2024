package ae.util;

import java.lang.reflect.Array;
import java.util.Arrays;

public class EnumPermutator<T extends Enum<T>> {
    private final T[] perm;
    private final T[] values;
    private final int[] idxes;

    public EnumPermutator(final Class<T> clazz, int size) {
        this.perm = (T[]) Array.newInstance(clazz, size);
        this.values = clazz.getEnumConstants();
        this.idxes = new int[size];
        Arrays.fill(perm, values[0]);
        Arrays.fill(idxes, 0);
    }

    public T[] getPermutation() {
        return perm;
    }

    public boolean step() {
        return step(0);
    }

    private boolean step(int idx) {
        if (idx < 0 || idx >= perm.length) {
            return false;
        } else if (idxes[idx] == values.length - 1) {
            if (step(idx + 1)) {
                idxes[idx] = 0;
                perm[idx] = values[idxes[idx]];
                return true;
            } else {
                return false;
            }
        } else {
            idxes[idx] = idxes[idx] + 1;
            perm[idx] = values[idxes[idx]];
            return true;
        }
    }
}
