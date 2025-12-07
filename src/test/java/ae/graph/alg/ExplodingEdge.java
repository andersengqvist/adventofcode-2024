package ae.graph.alg;

public final class ExplodingEdge {
    private final ExplodingNode from;
    private final ExplodingNode to;
    private final ExplodingWeight weight;

    public ExplodingEdge(ExplodingNode from, ExplodingNode to, ExplodingWeight weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    public ExplodingNode from() {
        return from;
    }

    public ExplodingNode to() {
        return to;
    }

    public ExplodingWeight weight() {
        return weight;
    }

    @Override
    public String toString() {
        return from + "-" + weight + "-" + to;
    }

    public ExplodingEdge reverse() {
        return new ExplodingEdge(to, from, weight);
    }
}
