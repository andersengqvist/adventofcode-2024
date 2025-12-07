package ae.graph;

public record Edge<V>(V from, V to) {

    @Override
    public String toString() {
        return from + "-" + to;
    }
}
