package ae.graph;


public final class IntWeight implements Weight<IntWeight> {
    private final int cost;
    public static final IntWeight UNIT = new IntWeight(1);

    public IntWeight(int cost) {
        this.cost = cost;
        if (this.cost < 0) {
            throw new IllegalArgumentException("Cost must be positive");
        }
    }

    public int cost() {
        return cost;
    }

    @Override
    public IntWeight add(final IntWeight other) {
        return new IntWeight(this.cost + other.cost);
    }

    @Override
    public int compareTo(final IntWeight other) {
        return Integer.compare(this.cost, other.cost);
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        final IntWeight that = (IntWeight) o;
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
