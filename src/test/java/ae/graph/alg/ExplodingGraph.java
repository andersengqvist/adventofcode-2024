package ae.graph.alg;

import ae.graph.Graph;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExplodingGraph implements Graph<ExplodingNode, ExplodingEdge, ExplodingWeight> {
    private final List<ExplodingNode> vertices = new ArrayList<>();

    public ExplodingNode addVertex(String elem, int timer) {
        ExplodingNode v = new ExplodingNode(elem, timer);
        vertices.add(v);
        return v;
    }

    public void addEdge(final ExplodingNode n1, final ExplodingNode n2, final int w) {
        n1.addNeighbour(n2, w);
        n2.addNeighbour(n1, w);
    }

    @Override
    public Collection<ExplodingEdge> edgesFrom(final ExplodingNode vertex) {
        return vertex.neighbours();
    }

    @Override
    public Collection<ExplodingEdge> edgesTo(final ExplodingNode vertex) {
        return vertex.neighbours().stream().map(ExplodingEdge::reverse).toList();
    }

    @Override
    public ExplodingNode from(final ExplodingEdge edge) {
        return edge.from();
    }

    @Override
    public ExplodingNode to(final ExplodingEdge edge) {
        return edge.to();
    }

    @Override
    public ExplodingWeight weight(final ExplodingEdge edge) {
        return edge.weight();
    }
}
