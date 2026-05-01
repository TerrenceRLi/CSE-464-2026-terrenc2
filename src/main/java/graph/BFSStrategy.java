package graph;

import java.util.*;

// Implements breadth-first search strategy for pathfinding in a graph
public class BFSStrategy extends SearchStrategy {
    // Uses a queue to maintain the order of nodes to visit for BFS
    private Queue<String> queue = new LinkedList<>();

    @Override
    protected void storeNode(String node) {
        queue.add(node);
    }

    @Override
    protected String getNextNode() {
        return queue.remove();
    }

    @Override
    protected boolean hasMoreNodes() {
        return !queue.isEmpty();
    }

    // Add neighbors to the queue if they haven't been visited or aren't already in the queue
    @Override
    protected void processNeighbors(List<String> neighbors, String current, Set<String> visited, Map<String, String> parent) {
        for (String next : neighbors) {
            if (!visited.contains(next) && !queue.contains(next)) {
                parent.put(next, current);
                storeNode(next);
            }
        }
    }
}
