package graph;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.*;

public class GraphTest {

    @Test
    @DisplayName("Feature 1: output toString test")
    public void testParseGraph() throws Exception {

        // given an example input file, parse it to a graph object
        Graph g = GraphParser.parseGraph("example/input.dot");

        // convert the Graph object to string
        String output = g.toString().replace("\r\n", "\n").trim();

        // check if the toString work as expected
        String expected = Files.readString(Paths.get("expected/expected.txt"))
                       .replace("\r\n", "\n")
                       .trim();

        assertEquals(expected, output);
    }

    @Test
    @DisplayName("Feature 2: add one node test")
    public void testAddNode() {

        Graph g = new Graph();

        g.addNode("a");
        g.addNode("b");

        assertEquals(2, g.getNodes().size());

        g.addNode("a");    // duplicated node, should be ignored
        assertEquals(2, g.getNodes().size());
    }

    @Test
    @DisplayName("Feature 2: add one or more nodes test")
    public void testAddNodes() {

        Graph g = new Graph();

        String[] nodes1 = {"a", "b", "c"};
        
        g.addNodes(nodes);

        assertEquals(3, g.getNodes().size());

        String[] nodes2 = {"a", "d", "b"};
    
        g.addNodes(nodes);    // duplicated nodes, should be ignored

        assertEquals(4, g.getNodes().size());
    }

    @Test
    @DisplayName("Feature 3: add one edge test")
    public void testAddEdge() {

        Graph g = new Graph();

        g.addEdge("a", "b");

        assertEquals(1, g.getEdges().size());

        g.addEdge("a", "b");    // duplicated edge, should be ignored

        assertEquals(1, g.getEdges().size());
    }

    @Test
    @DisplayName("Feature 4: output to DOT file test")
    public void testOutputDOTGraph() {
        // given an example input file, parse it to a graph object
        Path inputPath = Paths.get("example/input.dot");
        Graph g = GraphParser.parseGraph(inputPath);

        // output Graph object g to a dot file
        Path outputPath = Paths.get("expected/output.dot");
        GraphParser.outputDOTGraph(g, Paths.get(outputPath));

        // read both files as strings
        String inputContent = Files.readString(Paths.get("example/input.dot"))
            .replace("\r\n", "\n")         // normalize Windows line endings
            .trim();                       // remove leading/trailing spaces

        String outputContent = Files.readString(outputPath)
            .replace("\r\n", "\n")
            .trim();

        // check if contents of example/input.dot is the same as expected/output.dot
        assertEquals(inputContent, outputContent);
    }

    @Test
    @DisplayName("Edge Class test")
    public void testEdges() {
        Edge e1 = new Edge("a", "b");
        Edge e2 = new Edge("b", "a");

        // Inequality tests
        assertFalse(e1.equals(null));                 // non-Edge object
        assertFalse(e1.equals("not an edge"));        // non-Edge object
        assertFalse(e1.equals(e2));                   // unequal src or dst
        assertNotEquals(e1.hashCode(), e2.hashCode());

        Edge e3 = new Edge("a", "b");
        
        // Equality tests
        assertTrue(e1.equals(e1));                    // same objects
        assertTrue(e1.equals(e3));                    // same src and dst
        assertEquals(e1.hashCode(), e3.hashCode());
    }
}



