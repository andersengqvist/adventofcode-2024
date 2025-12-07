package ae.graph;

import java.util.Objects;

public final class WeightedEdge<V, W extends Weight<W>> {
    private final V from;
    private final V to;
    private final W weight;

    public WeightedEdge(V from, V to, W weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    public V from() {
        return from;
    }

    public V to() {
        return to;
    }

    public W weight() {
        return weight;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final WeightedEdge<?, ?> that = (WeightedEdge<?, ?>) o;
        return Objects.equals(from, that.from) && Objects.equals(to, that.to) && Objects.equals(weight, that.weight);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to, weight);
    }

    @Override
    public String toString() {
        return from + "-" + weight + "-" + to;
    }
}
