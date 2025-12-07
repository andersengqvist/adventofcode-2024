package ae.graph;

import java.util.Collection;

public interface Graph<V, E, W extends Weight<W>> {

    Collection<E> edgesFrom(V vertex);

    Collection<E> edgesTo(V vertex);

    V from(E edge);

    V to(E edge);

    W weight(E edge);
}
