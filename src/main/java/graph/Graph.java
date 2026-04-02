package graph;

import java.util.*;

public class Graph {

    // use hashsets to make sure no duplicate nodes/edges
    private Set<String> nodes = new HashSet<>();
    private Set<Edge> edges = new HashSet<>();

    // public getters
    public Set<String> getNodes() {return nodes;}
    public Set<Edge> getEdges() {return edges;}
    
    // Feature 2: add one Node
    public void addNode(String label) {
        // no need for duplicate checks since nodes is a hashset
        nodes.add(label);
    }

    // Feature 2: add one or more Nodes
    public void addNodes(String[] labels) {
        // no need for duplicate checks since nodes is a hashset
        for (String label : labels) {
            nodes.add(label);
        }
    }

    // Feature 3: add edge
    public void addEdge(String srcLabel, String dstLabel) {

        // no need for duplicate checks since nodes is a hashset
        nodes.add(srcLabel);
        nodes.add(dstLabel);

        Edge edge = new Edge(srcLabel, dstLabel);
        // no need for duplicate checks since edges is a hashset
        edges.add(edge);
    }

    // Feature 1: output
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

    // Feature 1: output graph (toString) to file
    public void outputGraph(String filepath) throws IOException {
        String content = this.toString();
        // write to file
        Files.write(Paths.get(filepath), content.getBytes());
    }
}


