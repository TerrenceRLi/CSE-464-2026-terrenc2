package graph;

import java.util.*;

// Implements depth-first search strategy for pathfinding in a graph
public class DFSStrategy extends SearchStrategy {
    // Uses a stack to maintain the order of nodes to visit for DFS
    private Stack<String> stack = new Stack<>();

    @Override
    protected void storeNode(String node) {
        stack.push(node);
    }

    @Override
    protected String getNextNode() {
        return stack.pop();
    }

    @Override
    protected boolean hasMoreNodes() {
        return !stack.isEmpty();
    }

    @Override
    protected void processNeighbors(List<String> neighbors, String current, Set<String> visited, Map<String, String> parent) {
        // Create a copy of the list so we don't accidentally mutate the original graph data
        List<String> reversedNeighbors = new ArrayList<>(neighbors);
        
        // Reverse the list so that when popped from the stack, they are processed in the correct alphabetical order
        Collections.reverse(reversedNeighbors); 

        for (String next : reversedNeighbors) {
            // Only add unvisited nodes
            if (!visited.contains(next)) {
                parent.put(next, current);
                storeNode(next);
            }
        }
    }
}
