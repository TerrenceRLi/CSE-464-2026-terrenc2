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
        // Use Java's built-in Collections API instead of a manual for-loop
        nodes.addAll(Arrays.asList(labels));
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
    // Phase 3: use strategy patterns
    public Path GraphSearch(String src, String dst, Algorithm algo) {
        if (src == null || dst == null) return null;
        if (!nodes.contains(src) || !nodes.contains(dst)) return null;

        // Factory logic to choose the Strategy
        SearchStrategy strategy;
        switch (algo) {
            case BFS:
                strategy = new BFSStrategy();
                break;
            case DFS:
                strategy = new DFSStrategy();
                break;
            case RANDOM_WALK:
                strategy = new RandomWalkStrategy();
                break;
            default:
                throw new IllegalArgumentException("Unknown algorithm");
        }

        // Execute the chosen strategy
        return strategy.search(this, src, dst);
    }
    
    // Helper: get neighbors of a node
    public List<String> getNeighbors(String srcLabel) {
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


