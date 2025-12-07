package ae.graph;

import java.util.Objects;

public final class ReversibleEdge<V> {
    private final V from;
    private final V to;

    public ReversibleEdge(V from, V to) {
        this.from = from;
        this.to = to;
    }

    public ReversibleEdge<V> reverse() {
        return new ReversibleEdge<>(to, from);
    }

    public V from() {
        return from;
    }

    public V to() {
        return to;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final ReversibleEdge<?> that = (ReversibleEdge<?>) o;
        return Objects.equals(from, that.from) && Objects.equals(to, that.to);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to);
    }

    @Override
    public String toString() {
        return from + "-" + to;
    }
}
