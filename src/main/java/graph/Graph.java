package graph;

import java.util.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Graph {

    // use hashsets to make sure no duplicate nodes/edges
    private Set<String> nodes = new HashSet<>();
    private Set<Edge> edges = new HashSet<>();

    // public getters
    public Set<String> getNodes() {return nodes;}
    public Set<Edge> getEdges() {return edges;}
    
    // Phase 1 Feature 2: add one Node
    public void addNode(String label) {
        // no need for duplicate checks since nodes is a hashset
        nodes.add(label);
    }

    // Phase 1 Feature 2: add one or more Nodes
    public void addNodes(String[] labels) {
        // no need for duplicate checks since nodes is a hashset
        for (String label : labels) {
            nodes.add(label);
        }
    }

    // Phase 1 Feature 3: add edge
    public void addEdge(String srcLabel, String dstLabel) {

        // no need for duplicate checks since nodes is a hashset
        nodes.add(srcLabel);
        nodes.add(dstLabel);

        Edge edge = new Edge(srcLabel, dstLabel);
        // no need for duplicate checks since edges is a hashset
        edges.add(edge);
    }

    // Phase 1 Feature 1: output
    public String toString() {

        // use stringbuilder append instead of string operations for efficiency
        StringBuilder sb = new StringBuilder();
        
        sb.append("Nodes: ").append(nodes.size()).append("\n");              // Nodes: NODES_SIZE

        for (String node : nodes) {
            sb.append(node).append("\n");                                    // NODEA
        }                                                                    // ...

        sb.append("\nEdges: ").append(edges.size()).append("\n");            // Edges: EDGES_SIZE

        for (Edge e : edges) {
            sb.append(e.src).append(" -> ").append(e.dst).append("\n");      // NODEA -> NODE B
        }                                                                    // ...

        return sb.toString();
    }

    // Phase 1 Feature 1: output graph (toString) to file
    public void outputGraph(String filepath) throws IOException {
        String content = this.toString();
        // write to file
        Files.write(Paths.get(filepath), content.getBytes());
    }

    // Phase 2: remove node
    public void removeNode(String label) {
        if (!nodes.contains(label)) {
            throw new IllegalArgumentException("Node does not exist: " + label);
        }
        // remove the node
        nodes.remove(label);
        // remove all edges connected to this node
        edges.removeIf(e -> e.src.equals(label) || e.dst.equals(label));
    }

    // Phase 2: remove nodes
    public void removeNodes(String[] labels) {
        for (String label : labels) {
            removeNode(label);
        }
    }

    // Phase 2: remove edge
    public void removeEdge(String srcLabel, String dstLabel) {
        Edge edge = new Edge(srcLabel, dstLabel);
        if (!edges.contains(edge)) {
            throw new IllegalArgumentException("Edge does not exist: " + srcLabel + " -> " + dstLabel);
        }
        
        edges.remove(edge);
    }

    // Phase 2: unified search method
    // Phase 3: refine signature to take src and dst as strings
    public Path GraphSearch(String src, String dst, Algorithm algo) {
        // Return null if source or destination is null
        if (src == null || dst == null) return null;

        String srcLabel = src;
        String dstLabel = dst;

        // Return null if either node is not in the graph
        if (!nodes.contains(srcLabel) || !nodes.contains(dstLabel)) return null;

        // Special case: source == destination
        if (srcLabel.equals(dstLabel)) {
            if (!nodes.contains(srcLabel)) return null;

            List<Node> single = new ArrayList<>();
            single.add(new Node(srcLabel));
            return new Path(single);
        }

        // Set to track visited nodes
        Set<String> visited = new HashSet<>();
        // Map to track the parent of each node for path reconstruction
        Map<String, String> parent = new HashMap<>();
        // source has no parent
        parent.put(srcLabel, null);

        // Breath First Search
        if (algo == Algorithm.BFS) {
            // Start BFS from the source node
            Queue<String> queue = new LinkedList<>();
            // Start BFS from the source node
            queue.add(srcLabel);
            
            // BFS loop
            while (!queue.isEmpty()) {
                String current = queue.remove();    // get next node from queue

                // Stop if reached the destination
                if (current.equals(dstLabel)) break;

                // Visit all unvisited neighbors
                for (String next : getNeighbors(current)) {
                    if (!visited.contains(next)) {
                        visited.add(next);          // mark as visited
                        parent.put(next, current);  // record the path
                        queue.add(next);            // add neighbor to queue
                    }
                }
            }
            
        // Depth First Algorithm
        } else if (algo == Algorithm.DFS) {
            // Stack for DFS traversal
            Stack<String> stack = new Stack<>();
            // Start DFS from the source node
            stack.push(srcLabel);

            // DFS loop
            while (!stack.isEmpty()) {
                String current = stack.pop();        // get next node from stack

                // Skip if already visited
                if (visited.contains(current)) continue;
                
                visited.add(current);                // mark as visited

                // Stop if reached the destination
                if (current.equals(dstLabel)) break;

                // Visit all unvisited neighbors (add to stack)
                List<String> reversedNeighbors = getNeighbors(current);
                Collections.reverse(reversedNeighbors);     // preserve order for stack pushing
                for (String next : reversedNeighbors) {
                    if (!visited.contains(next)) {
                        parent.put(next, current);    // record the path
                        stack.push(next);             // add neighbor to stack
                    }
                }
            }
        }

        // Return null if destination never reached
        if (!visited.contains(dstLabel)) return null;

        // Build and return the final Path
        return reconstructPath(parent, dstLabel);
    }

    // Helper: get neighbors of a node
    private List<String> getNeighbors(String srcLabel) {
        List<String> neighbors = new ArrayList<>();
        for (Edge e : edges) {
            if (e.src.equals(srcLabel)) neighbors.add(e.dst);
        }
        Collections.sort(neighbors);
        return neighbors;
    }

    // Helper: Reconstruct path from destination to source using the parent map
    private Path reconstructPath(Map<String, String> parent, String dstLabel) {
        List<Node> pathNodes = new ArrayList<>();
        String at = dstLabel;
        
        while (at != null) {
            pathNodes.add(new Node(at));
            at = parent.get(at);           // move to parent
        }
        
        Collections.reverse(pathNodes);    // Reverse list
        return new Path(pathNodes);
    }
}


