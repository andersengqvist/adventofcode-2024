package ae.graph.alg;

import ae.graph.Graph;
import ae.graph.Weight;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.function.Function;
import java.util.function.Predicate;

public class AStarMulti<V, E, W extends Weight<W>> {
    private final Graph<V, E, W> graph;

    public AStarMulti(Graph<V, E, W> graph) {
        this.graph = graph;
    }

    public List<List<E>> solve(V from,
                               Predicate<V> goalCheck,
                               Function<V, W> hFunc) {
        PriorityQueue<Plubb> priorityQueue = new PriorityQueue<>();
        Map<V, W> gScore = new HashMap<>();

        priorityQueue.offer(new Plubb(null, from, null, hFunc.apply(from)));

        List<Plubb> solutions = new ArrayList<>();
        int loops = 0;
        while (!priorityQueue.isEmpty()) {
            ++loops;
            Plubb current = priorityQueue.poll();
            //System.out.println("Inspecting " + current.node);
            if (goalCheck.test(current.node)) {
                if (solutions.isEmpty() || solutions.getFirst().f.compareTo(current.f) >= 0) {
                    //System.out.println("Found solution");
                    solutions.add(current);
                } else {
                    //System.out.println("Found solution that is worse than existing, abort");
                    break;
                }
            }

            for (var edge: graph.edgesFrom(current.node)) {
                var neighbour = graph.to(edge);
                if (!neighbour.equals(from)) {
                    //System.out.println("Neighbour " + neighbour);
                    var tentativeGScore = current.node.equals(from) ? graph.weight(edge): gScore.get(current.node).add(graph.weight(edge));
                    var currentGScore = gScore.get(neighbour);
                    if (currentGScore == null || tentativeGScore.compareTo(currentGScore) <= 0) {
                        // We have found a (shorter) path
                        gScore.put(neighbour, tentativeGScore);

                        var fScore = tentativeGScore.add(hFunc.apply(neighbour));
                        // TODO - kolla om den finns och i så fall ta uppdatera?
                        priorityQueue.offer(new Plubb(current, neighbour, edge, fScore));
                        //System.out.println("Queue is now " + priorityQueue);
                    }
                }
            }
        }
        //System.out.println("NUmber of times in while loop: " + loops);
        return reconstruct(solutions);
    }

    private List<List<E>> reconstruct(List<Plubb> solutions) {
        return solutions.stream().map(this::reconstruct).toList();
    }

    private List<E> reconstruct(Plubb solution) {
        ArrayList<E> result = new ArrayList<>();
        Plubb current = solution;
        while (current.edge != null) {
            result.add(current.edge);
            current = current.prev;
        }
        return result.reversed();
    }

    private class Plubb implements Comparable<Plubb> {
        private final Plubb prev;
        private final V node;
        private final E edge;
        private final W f;

        private Plubb(Plubb prev, V node, E edge, W f) {
            this.prev = prev;
            this.node = node;
            this.edge = edge;
            this.f = f;
        }

        @Override
        public int compareTo(final Plubb o) {
            return this.f.compareTo(o.f);
        }

        @Override
        public String toString() {
            return "{" + node + " " + f + "}";
        }
    }

}
