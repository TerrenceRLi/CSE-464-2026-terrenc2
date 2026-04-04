package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Path {
    // Stores the nodes that make up this path
    private final List<Node> nodes;

    // Create a path by copying the given list of nodes
    public Path(List<Node> nodes) {
        this.nodes = new ArrayList<>(nodes);
    }

    // Return a read-only version of the node list
    public List<Node> getNodes() {
        return Collections.unmodifiableList(nodes);
    }

    // Override method to convert the path to a string like: A -> B -> C
    @Override
    public String toString() {
        if (nodes.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < nodes.size(); i++) {
            sb.append(nodes.get(i).getLabel());

            if (i < nodes.size() - 1) {
                sb.append(" -> ");
            }
        }

        return sb.toString();
    }

    // Override equals() method
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Path)) return false;
        Path path = (Path) o;
        return Objects.equals(nodes, path.nodes);
    }

    // Override hashCode() method
    @Override
    public int hashCode() {
        return Objects.hash(nodes);
    }
}
