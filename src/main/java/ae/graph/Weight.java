package ae.graph;

public interface Weight<W extends Weight<?>> extends Comparable<W> {
     W add(W other);
}
