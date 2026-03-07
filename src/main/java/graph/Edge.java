package graph;

import java.util.Objects;

public class Edge {

    String src;
    String dst;

    public Edge(String src, String dst) {
        this.src = src;
        this.dst = dst;
    }

    // override method for consistency with hashset
    @Override
    public boolean equals(Object o) {

        // if same objects, then equal
        if (this == o) return true;

        // if parament object o is not an edge, then not equal
        if (!(o instanceof Edge)) return false;

        // cast o to an edge if o is an edge
        Edge edge = (Edge) o;

        // true only if src node and dst nodes are both the same
        return src.equals(edge.src) && dst.equals(edge.dst);
    }

    // override method for consistency with hashset
    @Override
    public int hashCode() {
        // make sure the hash codes are always the same for the same pair of src and dst nodes
        return Objects.hash(src, dst);
    }
}


