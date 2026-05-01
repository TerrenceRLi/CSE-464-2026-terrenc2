package graph;

import java.io.*;
import java.nio.file.*;

public class GraphParser {

    // Phase 1 Feature 1: Parse DOT graph to Graph object
    public static Graph parseGraph(String filepath) throws IOException {

        Graph graph = new Graph();

        for (String line : Files.readAllLines(Paths.get(filepath))) {

            line = line.trim();

            // if the line is a transition, ex: a -> b;
            if (line.contains("->")) {
                parseAndAddEdge(line, graph);
            }
        }

        return graph;
    }

    // Phase 1 Feature 4: output the imported graph to a DOT file
    public static void outputDOTGraph(Graph graph, String path) throws IOException {

        StringBuilder sb = new StringBuilder();

        sb.append("digraph G {\n");                // diagram G {

        for (Edge e : graph.getEdges()) {          //     NODEA -> NODEB;
            sb.append("    ").append(e.src)        //     NODEC -> NODED;
              .append(" -> ")                      //     ...
              .append(e.dst)
              .append(";\n");
        }

        sb.append("}");                            // }

        Files.write(Paths.get(path), sb.toString().getBytes());
    }

    // Phase 1 Feature 4: output the DOT file to graphics
    public static void outputGraphics(String dotFile, String outputFile)
            throws IOException, InterruptedException {

        // using a separate process to transform the DOT file to png using command "dot -Tpng dotFile -o outputFile"
        ProcessBuilder pb = new ProcessBuilder("dot", "-Tpng", dotFile, "-o", outputFile);

        pb.start().waitFor();
    }

    // Helper method to parse a single DOT language transition line
    private static void parseAndAddEdge(String line, Graph graph) {
        // remove semicolon
        line = line.replace(";", "");

        String[] parts = line.split("->");

        // set source and destination nodes
        String src = parts[0].trim();
        String dst = parts[1].trim();

        // add edge and simultaneously add the nodes if needed
        graph.addEdge(src, dst);
    }
}



