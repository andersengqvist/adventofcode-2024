package ae.graph.alg;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AStarTest {

    @Test
    void testIt1() {
        ExplodingGraph graph = new ExplodingGraph();

        var nodeA = graph.addVertex("A", 1);
        var nodeB = graph.addVertex("B", 1);
        var nodeC = graph.addVertex("C", 1);
        var nodeD = graph.addVertex("D", 1);

        graph.addEdge(nodeA, nodeB, 1);
        graph.addEdge(nodeB, nodeC, 1);
        graph.addEdge(nodeC, nodeD, 1);

        AStar<ExplodingNode, ExplodingEdge, ExplodingWeight> a = new AStar<>(graph);
        var result = a.solve(nodeA, this::goalTest, this::estimate);
        assertEquals(3, result.size());
        assertEdge(result.get(0), "A", "B", 1);
        assertEdge(result.get(1), "B", "C", 1);
        assertEdge(result.get(2), "C", "D", 1);
    }

    @Test
    void testIt2() {
        ExplodingGraph graph = new ExplodingGraph();

        var nodeA = graph.addVertex("A", 1);
        var nodeB = graph.addVertex("B", 1);
        var nodeC = graph.addVertex("C", 1);
        var nodeD = graph.addVertex("D", 1);

        graph.addEdge(nodeA, nodeB, 5);
        graph.addEdge(nodeA, nodeC, 2);
        graph.addEdge(nodeB, nodeC, 1);
        graph.addEdge(nodeB, nodeD, 2);
        graph.addEdge(nodeC, nodeD, 4);

        AStar<ExplodingNode, ExplodingEdge, ExplodingWeight> a = new AStar<>(graph);
        var result = a.solve(nodeA, this::goalTest, this::estimate);
        assertEquals(3, result.size());
        assertEdge(result.get(0), "A", "C", 2);
        assertEdge(result.get(1), "C", "B", 1);
        assertEdge(result.get(2), "B", "D", 2);
    }

    private boolean goalTest(ExplodingNode explodingNode) {
        return "D".equals(explodingNode.element());
    }

    private ExplodingWeight estimate(ExplodingNode from) {
        return switch (from.element()) {
            case "D" -> new ExplodingWeight(0);
            case "C" -> new ExplodingWeight(1);
            case "B" -> new ExplodingWeight(2);
            case "A" -> new ExplodingWeight(3);
            default -> throw new IllegalArgumentException("iii");
        };
    }

    private void assertEdge(final ExplodingEdge edge,
                            final String from, final String to, final int weight) {
        assertEquals(from, edge.from().element());
        assertEquals(to, edge.to().element());
        assertEquals(weight, edge.weight().cost());
    }


}
