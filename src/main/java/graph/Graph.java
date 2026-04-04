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
}


