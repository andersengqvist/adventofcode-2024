package ae.graph.alg;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AStarMultiTest {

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

        var a = new AStarMulti<>(graph);
        var result = a.solve(nodeA, this::goalTest, this::estimate);
        assertEquals(1, result.size());
        assertSolution(result, "A-1-B,B-1-C,C-1-D");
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

        var a = new AStarMulti<>(graph);
        var result = a.solve(nodeA, this::goalTest, this::estimate);
        assertEquals(1, result.size());
        assertSolution(result, "A-2-C,C-1-B,B-2-D");
    }

    @Test
    void testIt3() {
        ExplodingGraph graph = new ExplodingGraph();

        var nodeA = graph.addVertex("A", 1);
        var nodeB = graph.addVertex("B", 1);
        var nodeC = graph.addVertex("C", 1);
        var nodeD = graph.addVertex("D", 3);

        graph.addEdge(nodeA, nodeB, 2);
        graph.addEdge(nodeA, nodeC, 3);
        graph.addEdge(nodeA, nodeD, 6);
        graph.addEdge(nodeB, nodeD, 3);
        graph.addEdge(nodeC, nodeD, 2);

        var a = new AStarMulti<>(graph);
        var result = a.solve(nodeA, this::goalTest, this::estimate);
        assertEquals(2, result.size());
        assertSolution(result, "A-2-B,B-3-D");
        assertSolution(result, "A-3-C,C-2-D");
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


    private void assertSolution(final List<List<ExplodingEdge>> result, final String expected) {
        for (var solution : result) {
            String apa = solution.stream().map(ExplodingEdge::toString).collect(Collectors.joining(","));
            System.out.println(apa);
            if (expected.equals(apa)) {
                return;
            }
        }
        Assertions.fail("Couldn't find " + expected);
    }


}
