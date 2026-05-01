package graph;

import java.util.*;
import java.io.IOException;
import java.nio.file.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.*;

public class GraphTest {

    @Test
    @DisplayName("Phase 1 Feature 1: output toString test")
    public void testParseGraph() throws Exception {

        // given an example input file, parse it to a graph object
        Graph g = GraphParser.parseGraph("example/input.dot");

        // convert the Graph object to string
        String output = g.toString().replace("\r\n", "\n").trim();

        // check if the toString work as expected
        String expected = Files.readString(Paths.get("expected/test_outputGraph.txt"))
                       .replace("\r\n", "\n")
                       .trim();

        assertEquals(expected, output);
    }

    @Test
    @DisplayName("Phase 1 Feature 1: outputGraph to file test")
    public void testOutputGraph() throws IOException {
        // create a graph
        Graph g = new Graph();
        g.addNode("a");
        g.addNode("b");
        g.addNode("c");
        g.addEdge("a", "b");
        g.addEdge("b", "c");

        // output to file
        String outputPath = "expected/test_outputGraph.txt";
        g.outputGraph(outputPath);

        // read file content
        String fileContent = Files.readString(Paths.get(outputPath))
            .replace("\r\n", "\n")
            .trim();

        // compare with toString()
        String expected = g.toString()
                .replace("\r\n", "\n")
                .trim();

        assertEquals(expected, fileContent);
    }
    
    @Test
    @DisplayName("Phase 1 Feature 2: add one node test")
    public void testAddNode() {

        Graph g = new Graph();

        g.addNode("a");
        g.addNode("b");

        assertEquals(2, g.getNodes().size());

        g.addNode("a");    // duplicated node, should be ignored
        assertEquals(2, g.getNodes().size());
    }

    @Test
    @DisplayName("Phase 1 Feature 2: add one or more nodes test")
    public void testAddNodes() {

        Graph g = new Graph();

        String[] nodes1 = {"a", "b", "c"};
        
        g.addNodes(nodes1);

        assertEquals(3, g.getNodes().size());

        String[] nodes2 = {"a", "d", "b"};
    
        g.addNodes(nodes2);    // duplicated nodes, should be ignored

        assertEquals(4, g.getNodes().size());
    }

    @Test
    @DisplayName("Phase 1 Feature 3: add one edge test")
    public void testAddEdge() {

        Graph g = new Graph();

        g.addEdge("a", "b");

        assertEquals(1, g.getEdges().size());

        g.addEdge("a", "b");    // duplicated edge, should be ignored

        assertEquals(1, g.getEdges().size());
    }

    @Test
    @DisplayName("Phase 1 Feature 4: output to DOT file test")
    public void testOutputDOTGraph() throws IOException {
        // given an example input file, parse it to a graph object
        String inputPath = "example/input.dot";
        Graph g = GraphParser.parseGraph(inputPath);

        // output Graph object g to a dot file
        String outputPath = "expected/test_outputDOTGraph.dot";
        GraphParser.outputDOTGraph(g, outputPath);

        // read both files as strings
        String inputContent = Files.readString(Paths.get(inputPath))
            .replace("\r\n", "\n")         // normalize Windows line endings
            .trim();                       // remove leading/trailing spaces

        String outputContent = Files.readString(Paths.get(outputPath))
            .replace("\r\n", "\n")
            .trim();

        // check if contents of example/input.dot is the same as expected/output.dot
        assertEquals(inputContent, outputContent);
    }

    @Test
    @DisplayName("Phase 1 Feature 4: output graphics PNG test")
    public void testOutputGraphics() throws IOException, InterruptedException {
        // create a simple graph
        Graph g = new Graph();
        g.addEdge("a", "b");

        // create temp file paths
        String dotPath = "expected/test_outputGraphics.dot";
        String pngPath = "expected/test_outputGraphics.png";
        
        // generate DOT file
        GraphParser.outputDOTGraph(g, dotPath);

        // generate PNG file
        GraphParser.outputGraphics(dotPath, pngPath);

        // check if PNG file exists
        assertTrue(Files.exists(Paths.get(pngPath)));

        // check file is not empty
        assertTrue(Files.size(Paths.get(pngPath)) > 0);
    }

    @Test
    @DisplayName("Phase 1 Edge Class test")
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

    @Test
    @DisplayName("Phase 1 Node Class test")
    public void testNodes() {
        Node n1 = new Node("a");
        Node n2 = new Node("b");
        Node n3 = new Node("a");

        // Basic method tests
        assertEquals("a", n1.getLabel());
        assertEquals("a", n1.toString());

        // Inequality tests
        assertFalse(n1.equals(null));                 // null object
        assertFalse(n1.equals("not a node"));         // non-Node object
        assertFalse(n1.equals(n2));                   // unequal labels
        assertNotEquals(n1.hashCode(), n2.hashCode());

        // Equality tests
        assertTrue(n1.equals(n1));                    // same objects
        assertTrue(n1.equals(n3));                    // same labels
        assertEquals(n1.hashCode(), n3.hashCode());
    }

    @Test
    @DisplayName("Phase 2 Path Class test")
    public void testPaths() {
        Node n1 = new Node("a");
        Node n2 = new Node("b");
        Node n3 = new Node("c");

        List<Node> list1 = Arrays.asList(n1, n2);
        List<Node> list2 = Arrays.asList(n1, n2);
        List<Node> list3 = Arrays.asList(n1, n3);
        List<Node> emptyList = new ArrayList<>();

        Path p1 = new Path(list1);
        Path p2 = new Path(list3);
        Path p3 = new Path(list2);
        Path pEmpty = new Path(emptyList);

        // Basic method tests
        assertEquals(list1, p1.getNodes());
        assertEquals("a -> b", p1.toString());
        assertEquals("", pEmpty.toString());

        // Inequality tests
        assertFalse(p1.equals(null));                 // null object
        assertFalse(p1.equals("not a path"));         // non-Path object
        assertFalse(p1.equals(p2));                   // unequal node lists
        assertNotEquals(p1.hashCode(), p2.hashCode());

        // Equality tests
        assertTrue(p1.equals(p1));                    // same objects
        assertTrue(p1.equals(p3));                    // same node lists
        assertEquals(p1.hashCode(), p3.hashCode());
        
        // Immutability test: Ensure getNodes() returns a read-only list
        assertThrows(UnsupportedOperationException.class, () -> {
            p1.getNodes().add(new Node("d"));
        });
    }

    @Test
    @DisplayName("Phase 2: Remove single node test")
    public void testRemoveNode() {
        Graph g = new Graph();

        String[] nodes = {"a", "b"};
        g.addNodes(nodes);

        // remove node
        g.removeNode("a");
        assertFalse(g.getNodes().contains("a"));
        assertTrue(g.getNodes().contains("b"));

        // remove non-existing node
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            g.removeNode("a");
        });
        assertEquals("Node does not exist: a", ex.getMessage());
    }

    @Test
    @DisplayName("Phase 2: Remove multiple nodes test")
    public void testRemoveNodes() {
        Graph g = new Graph();

        String[] nodes = {"a", "b", "c"};
        g.addNodes(nodes);

        // remove nodes
        String[] nodes1 = {"a", "c"};
        g.removeNodes(nodes1);
        
        assertFalse(g.getNodes().contains("a"));
        assertTrue(g.getNodes().contains("b"));
        assertFalse(g.getNodes().contains("c"));

        // remove non-existing node
        String[] nodes2 = {"b", "c"};
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            g.removeNodes(nodes2);
        });
        assertEquals("Node does not exist: c", ex.getMessage());
    }
    
    @Test
    @DisplayName("Phase 2: Remove edge test")
    public void testRemoveEdge() {

        Graph g = new Graph();

        g.addEdge("a", "b");
        g.addEdge("b", "c");
        g.addEdge("c", "d");

        // remove edge
        g.removeEdge("a", "b");
        assertEquals(2, g.getEdges().size());

        // remove non-existing edge
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            g.removeEdge("c", "b");
        });
        assertEquals("Edge does not exist: c -> b", ex.getMessage());
    }

    @Test
    @DisplayName("Phase 2 BFS: find path from a to d")
    public void testBFSPathFound1() {
        // Common test case
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b", "c", "d"});
        g.addEdge("a", "b");
        g.addEdge("b", "c");
        g.addEdge("c", "d");

        Path path = g.GraphSearch("a", "d", Algorithm.BFS);
        assertNotNull(path);
        assertEquals("a -> b -> c -> d", path.toString());
    }

    @Test
    @DisplayName("Phase 2 BFS: find path from a to c")
    public void testBFSPathFound2() {
        // Special test case
        // For BFS, the path should be a -> c
        // For DFS, the path should be a -> b -> c
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b", "c"});
        g.addEdge("a", "b");
        g.addEdge("a", "c");
        g.addEdge("b", "c");

        Path path = g.GraphSearch("a", "c", Algorithm.BFS);
        assertNotNull(path);
        assertEquals("a -> c", path.toString());
    }

    @Test
    @DisplayName("Phase 2 BFS: source node missing")
    public void testBFSSourceMissing() {
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b"});
        g.addEdge("a", "b");

        Path path = g.GraphSearch("x", "b", Algorithm.BFS);
        assertNull(path);
    }

    @Test
    @DisplayName("Phase 2 BFS: destination unreachable")
    public void testBFSDestinationUnreachable() {
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b", "c"});
        g.addEdge("a", "b");

        Path path = g.GraphSearch("a", "c", Algorithm.BFS);
        assertNull(path);
    }

    @Test
    @DisplayName("Phase 2 BFS: source and destination same")
    public void testBFSSameNode() {
        Graph g = new Graph();
        g.addNode("a");

        Path path = g.GraphSearch("a", "a", Algorithm.BFS);
        assertNotNull(path);
        assertEquals("a", path.toString());
    }
    
    @Test
    @DisplayName("Phase 2 DFS: find path from a to d")
    public void testDFSPathFound1() {
        // Common test case
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b", "c", "d"});
        g.addEdge("a", "b");
        g.addEdge("b", "c");
        g.addEdge("c", "d");

        Path path = g.GraphSearch("a", "d", Algorithm.DFS);
        assertNotNull(path);
        assertEquals("a -> b -> c -> d", path.toString());
    }

    @Test
    @DisplayName("Phase 2 DFS: find path from a to c")
    public void testDFSPathFound2() {
        // Special test case
        // For BFS, the path should be a -> c
        // For DFS, the path should be a -> b -> c
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b", "c"});
        g.addEdge("a", "b");
        g.addEdge("a", "c");
        g.addEdge("b", "c");

        Path path = g.GraphSearch("a", "c", Algorithm.DFS);
        assertNotNull(path);
        assertEquals("a -> b -> c", path.toString());
    }

    @Test
    @DisplayName("Phase 2 DFS: source node missing")
    public void testDFSSourceMissing() {
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b"});
        g.addEdge("a", "b");

        Path path = g.GraphSearch("x", "b", Algorithm.DFS);
        assertNull(path);
    }

    @Test
    @DisplayName("Phase 2 DFS: destination unreachable")
    public void testDFSDestinationUnreachable() {
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b", "c"});
        g.addEdge("a", "b");

        Path path = g.GraphSearch("a", "c", Algorithm.DFS);
        assertNull(path);
    }

    @Test
    @DisplayName("Phase 2 DFS: source and destination same")
    public void testDFSSameNode() {
        Graph g = new Graph();
        g.addNode("a");

        Path path = g.GraphSearch("a", "a", Algorithm.DFS);
        assertNotNull(path);
        assertEquals("a", path.toString());
    }

    @Test
    @DisplayName("Phase 3 Random Walk: find path from a to d")
    public void testRandomWalkPathFound1() {
        // Common test case
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b", "c", "d"});
        g.addEdge("a", "b");
        g.addEdge("b", "c");
        g.addEdge("c", "d");

        Path path = g.GraphSearch("a", "d", Algorithm.RANDOM_WALK);
        assertNotNull(path);
        assertEquals("a -> b -> c -> d", path.toString());
    }

    @Test
    @DisplayName("Phase 3 Random Walk: find path from a to c (Branching)")
    public void testRandomWalkPathFound2() {
        // Special test case
        // Because of randomness, the path could be "a -> c" OR "a -> b -> c".
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b", "c"});
        g.addEdge("a", "b");
        g.addEdge("a", "c");
        g.addEdge("b", "c");

        Path path = g.GraphSearch("a", "c", Algorithm.RANDOM_WALK);
        assertNotNull(path);
        
        String result = path.toString();
        assertTrue(result.equals("a -> c") || result.equals("a -> b -> c"), 
            "Path should be one of the valid random routes, but was: " + result);
    }

    @Test
    @DisplayName("Phase 3 Random Walk: source node missing")
    public void testRandomWalkSourceMissing() {
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b"});
        g.addEdge("a", "b");

        Path path = g.GraphSearch("x", "b", Algorithm.RANDOM_WALK);
        assertNull(path);
    }

    @Test
    @DisplayName("Phase 3 Random Walk: destination unreachable")
    public void testRandomWalkDestinationUnreachable() {
        Graph g = new Graph();
        g.addNodes(new String[]{"a", "b", "c"});
        g.addEdge("a", "b");

        Path path = g.GraphSearch("a", "c", Algorithm.RANDOM_WALK);
        assertNull(path);
    }

    @Test
    @DisplayName("Phase 3 Random Walk: source and destination same")
    public void testRandomWalkSameNode() {
        Graph g = new Graph();
        g.addNode("a");

        Path path = g.GraphSearch("a", "a", Algorithm.RANDOM_WALK);
        assertNotNull(path);
        assertEquals("a", path.toString());
    }
}






