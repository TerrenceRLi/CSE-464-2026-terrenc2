package graph;

import java.util.Objects;

public class Edge {

    String src;
    String dst;

    public Edge(String src, String dst) {
        this.src = src;
        this.dst = dst;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof Edge)) return false;

        Edge edge = (Edge) o;

        return src.equals(edge.src) && dst.equals(edge.dst);
    }

    @Override
    public int hashCode() {
        return Objects.hash(src, dst);
    }
}
