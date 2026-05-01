package graph;

import java.util.*;

public abstract class SearchStrategy {
    
    // Template method for searching a path from src to dst in the graph
    public Path search(Graph graph, String src, String dst) {

        // Universal visited set to prevent infinite loop
        Set<String> visited = new HashSet<>();
        // Universal parent map to track the previous node
        Map<String, String> parent = new HashMap<>();

        // Source node always has no parent node
        parent.put(src, null);

        // Store the node to each algorithm's list preparing to process
        storeNode(src);

        // Track if each algorithm finishes scanning their nodes
        while (hasMoreNodes()) {
            // Take next node to process on the list based on each algorithm
            String current = getNextNode();
            
            // Output for Random Walk testing validation
            System.out.println("visiting " + current); 

            // Make sure all algorithms don't revisit same nodes
            if (visited.contains(current)) continue;
            visited.add(current);

            // Make sure all algorithms stops and returns the path if the destination node is found
            if (current.equals(dst)) return reconstructPath(parent, dst);
            
            // Process the neighbors with orders depending on the algorithms
            processNeighbors(graph.getNeighbors(current), current, visited, parent);
        }

        // All algorithms return null if destination is not found
        return null;
    }

    // Abstract methods to be implemented by subclasses for different search strategies
    protected abstract void storeNode(String node);
    protected abstract String getNextNode();
    protected abstract boolean hasMoreNodes();
    protected abstract void processNeighbors(List<String> neighbors, String current, Set<String> visited, Map<String, String> parent);

    // Helper method to reconstruct the path from src to dst using the parent map
    private Path reconstructPath(Map<String, String> parent, String dstLabel) {
        List<Node> pathNodes = new ArrayList<>();
        String at = dstLabel;
        while (at != null) {
            pathNodes.add(new Node(at));
            at = parent.get(at);
        }
        Collections.reverse(pathNodes);
        return new Path(pathNodes);
    }
}
