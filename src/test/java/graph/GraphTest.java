package graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.*;

public class GraphTest {

    @Test
    public void testParseGraph() throws Exception {

        Graph g = GraphParser.parseGraph("example/input.dot");

        String output = g.toString().replace("\r\n", "\n").trim();
        String expected = Files.readString(Paths.get("expected/expected.txt"))
                       .replace("\r\n", "\n")
                       .trim();

        assertEquals(expected, output);
    }

    @Test
    public void testAddNode() {

        Graph g = new Graph();

        g.addNode("a");
        g.addNode("b");

        assertEquals(2, g.getNodes().size());
    }

    @Test
    public void testAddEdge() {

        Graph g = new Graph();

        g.addEdge("a", "b");

        assertEquals(1, g.getEdges().size());
    }
}

