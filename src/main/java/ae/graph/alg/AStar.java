package ae.graph.alg;

import ae.graph.Graph;
import ae.graph.Weight;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class AStar<V, E, W extends Weight<W>> {
    private final Graph<V, E, W> graph;

    public AStar(Graph<V, E, W> graph) {
        this.graph = graph;
    }

    public List<E> solve(V from,
                         V to,
                         BiFunction<V, V, W> hFunc) {
        return solve(from, to::equals, v -> hFunc.apply(v, to));
    }

    public List<E> solve(V from,
                         V to,
                         Function<V, W> hFunc) {
        return solve(from, to::equals, hFunc);
    }

    public List<E> solve(V from,
                         Predicate<V> goalCheck,
                         Function<V, W> hFunc) {
        PriorityQueue<Plubb> priorityQueue = new PriorityQueue<>();
        Map<V, W> gScore = new HashMap<>();
        Map<V, E> cameFrom = new HashMap<>();

        priorityQueue.offer(new Plubb(from, hFunc.apply(from)));

        int loops = 0;
        while (!priorityQueue.isEmpty()) {
            ++loops;
            Plubb current = priorityQueue.poll();
            //System.out.println("Inspecting " + current.node);
            if (goalCheck.test(current.node)) {
                //System.out.println("NUmber of times in while loop: " + loops);
                return reconstruct(current.node, cameFrom);
            }

            for (var edge: graph.edgesFrom(current.node)) {
                var neighbour = graph.to(edge);
                if (!neighbour.equals(from)) {
                    //System.out.println("Neighbour " + neighbour);
                    var tentativeGScore = current.node.equals(from) ? graph.weight(edge): gScore.get(current.node).add(graph.weight(edge));
                    var currentGScore = gScore.get(neighbour);
                    if (currentGScore == null || currentGScore.compareTo(tentativeGScore) > 0) {
                        //if (currentGScore == null) {
                        //    System.out.println("It has a g score of " + tentativeGScore);
                        //} else {
                        //    System.out.println("It has a better g score of " + tentativeGScore + " < " + currentGScore);
                        //}
                        // We have found a (shorter) path
                        gScore.put(neighbour, tentativeGScore);
                        cameFrom.put(neighbour, edge);
                        var fScore = tentativeGScore.add(hFunc.apply(neighbour));
                        // TODO - kolla om den finns och i så fall ta uppdatera?
                        priorityQueue.offer(new Plubb(neighbour, fScore));
                        //System.out.println("Queue is now " + priorityQueue);
                    }
                }
            }
        }
        throw new IllegalStateException("Cannot solve");
    }

    private List<E> reconstruct(final V to,
                                final Map<V, E> cameFrom) {
        ArrayList<E> result = new ArrayList<>();
        V current = to;
        while (cameFrom.containsKey(current)) {
            var edge = cameFrom.get(current);
            result.add(edge);
            current = graph.from(edge);
        }
        return result.reversed();
    }

    private class Plubb implements Comparable<Plubb> {
        private final V node;
        private final W f;

        private Plubb(V node, W f) {
            this.node = node;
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
