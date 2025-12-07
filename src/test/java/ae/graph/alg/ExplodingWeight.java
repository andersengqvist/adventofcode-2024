package ae.graph.alg;

import ae.graph.Weight;


public final class ExplodingWeight implements Weight<ExplodingWeight> {
    private final int cost;

    public ExplodingWeight(int cost) {
        this.cost = cost;
        if (this.cost < 0) {
            throw new IllegalArgumentException("Cost must be positive");
        }
    }

    public int cost() {
        return cost;
    }

    @Override
    public ExplodingWeight add(final ExplodingWeight other) {
        return new ExplodingWeight(this.cost + other.cost);
    }

    @Override
    public int compareTo(final ExplodingWeight other) {
        return Integer.compare(this.cost, other.cost);
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final ExplodingWeight that = (ExplodingWeight) o;
        return cost == that.cost;
    }

    @Override
    public int hashCode() {
        return cost;
    }

    @Override
    public String toString() {
        return "" + cost;
    }
}
