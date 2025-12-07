package ae.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ListUtil {

    public static List<List<String>> splitOnEmpty(List<String> list) {
        List<List<String>> result = new ArrayList<>();
        List<String> a = new ArrayList<>();
        for (String s : list) {
            if (s.isEmpty() && !a.isEmpty()) {
                result.add(a);
                a = new ArrayList<>();
            } else {
                a.add(s);
            }
        }
        if (!a.isEmpty()) {
            result.add(a);
        }
        return result;
    }

    public static <R> R head(final List<R> list) {
        return list.getFirst();
    }

    public static <R> List<R> tail(final List<R> list) {
        return list.subList(1, list.size());
    }

    public static <R> List<R> flatten(final List<List<R>> list) {
        return list.stream().flatMap(Collection::stream).toList();
    }
}
