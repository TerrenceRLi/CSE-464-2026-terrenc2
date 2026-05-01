package graph;

import java.util.*;

public class RandomWalkStrategy extends SearchStrategy {
    
    // Only keep track of the single next node
    private String nextNode = null;
    private Random random = new Random();

    @Override
    protected void storeNode(String node) {
        this.nextNode = node;
    }

    @Override
    protected String getNextNode() {
        String nodeToProcess = this.nextNode;
        this.nextNode = null; // Clear it out once grabbed
        return nodeToProcess;
    }

    @Override
    protected boolean hasMoreNodes() {
        return this.nextNode != null;
    }

    @Override
    protected void processNeighbors(List<String> neighbors, String current, Set<String> visited, Map<String, String> parent) {
        if (neighbors == null || neighbors.isEmpty()) {
            return;   // Dead end reached
        }

        // Filter out visited neighbors
        List<String> unvisitedNeighbors = new ArrayList<>();
        for (String neighbor : neighbors) {
            if (!visited.contains(neighbor)) {
                unvisitedNeighbors.add(neighbor);
            }
        }

        // Terminates if visited all 
        if (unvisitedNeighbors.isEmpty()) {
            return; 
        }

        // Select exactly one random unvisited neighbor
        int randomIndex = random.nextInt(unvisitedNeighbors.size());
        String chosenNeighbor = unvisitedNeighbors.get(randomIndex);

        // Record the path and queue up the next step
        parent.put(chosenNeighbor, current);
        storeNode(chosenNeighbor);
    }
}
