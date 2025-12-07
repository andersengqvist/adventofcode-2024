package ae.graph.alg;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

public final class ExplodingNode {
    private final String elem;
    private final Collection<ExplodingEdge> neighbours = new ArrayList<>();
    private int timer;

    public ExplodingNode(String elem) {
        this(elem, 1);
    }

    public ExplodingNode(String elem, int timer) {
        this.elem = elem;
        this.timer = timer;
    }

    public void addNeighbour(ExplodingNode neighbour, int weight) {
        neighbours.add(new ExplodingEdge(this, neighbour, new ExplodingWeight(weight)));
    }

    public Collection<ExplodingEdge> neighbours() {
        if (timer <= 0) {
            throw new IllegalStateException("Boom");
        }
        --timer;
        return neighbours;
    }

    public String element() {
        return elem;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final ExplodingNode that = (ExplodingNode) o;
        return Objects.equals(elem, that.elem);
    }

    @Override
    public int hashCode() {
        return Objects.hash(elem);
    }

    @Override
    public String toString() {
        return elem;
    }
}
