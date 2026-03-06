package graph;

import java.util.*;

public class Graph {

    private Set<String> nodes = new HashSet<>();
    private Set<Edge> edges = new HashSet<>();

    // Feature 2
    public void addNode(String label) {
        nodes.add(label);
    }

    public void addNodes(String[] labels) {
        for (String label : labels) {
            nodes.add(label);
        }
    }

    // Feature 3
    public void addEdge(String srcLabel, String dstLabel) {

        nodes.add(srcLabel);
        nodes.add(dstLabel);

        Edge edge = new Edge(srcLabel, dstLabel);
        edges.add(edge);
    }

    public Set<String> getNodes() {
        return nodes;
    }

    public Set<Edge> getEdges() {
        return edges;
    }

    // Feature 1 output
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("Nodes: ").append(nodes.size()).append("\n");

        for (String node : nodes) {
            sb.append(node).append("\n");
        }

        sb.append("\nEdges: ").append(edges.size()).append("\n");

        for (Edge e : edges) {
            sb.append(e.src).append(" -> ").append(e.dst).append("\n");
        }

        return sb.toString();
    }
}
