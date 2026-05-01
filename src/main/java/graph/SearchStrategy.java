package graph;

import java.util.*;

public abstract class SearchStrategy {
    
    // Template method for searching a path from src to dst in the graph
    public Path search(Graph graph, String src, String dst) {
        Set<String> visited = new HashSet<>();
        Map<String, String> parent = new HashMap<>();
        
        parent.put(src, null);
        storeNode(src);
        
        while (hasMoreNodes()) {
            String current = getNextNode();
            
            // Output required for Random Walk testing validation
            System.out.println("visiting " + current); 
            
            if (visited.contains(current)) continue;
            visited.add(current);
            
            if (current.equals(dst)) {
                return reconstructPath(parent, dst);
            }
            
            // Subclasses can determine HOW neighbors are fetched/added
            processNeighbors(graph.getNeighbors(current), current, visited, parent);
        }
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
