package graph;

import java.util.Objects;

// Represents a single node (vertex) in a graph
public class Node {
    private final String label;
    
    public Node(String label) {
        this.label = label;
    }
    
    public String getLabel() {
        return label;
    }

    // Override method to check equality (help with object hashCode function)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;               // same object
        if (!(o instanceof Node)) return false;   // not a Node
        Node node = (Node) o;
        return Objects.equals(label, node.label); // labels match
    }

    // Override method for hash code (help with vector set)
    @Override
    public int hashCode() {
        return Objects.hash(label);
    }

    // Override method to return the label name
    @Override
    public String toString() {
        return label;
    }
}
