package graph;

import java.io.*;
import java.nio.file.*;

public class GraphParser {

    // Feature 1: Parse DOT graph to Graph object
    public static Graph parseGraph(String filepath) throws IOException {

        Graph graph = new Graph();

        for (String line : Files.readAllLines(Paths.get(filepath))) {

            line = line.trim();

            // if the line is a transition, ex: a -> b;
            if (line.contains("->")) {

                // remove semicolon
                line = line.replace(";", "");

                String[] parts = line.split("->");

                // set source and destination nodes
                String src = parts[0].trim();
                String dst = parts[1].trim();

                // add edge and simultanesly add the nodes if needed
                graph.addEdge(src, dst);
            }
        }

        return graph;
    }

    // Feature 4
    public static void outputDOTGraph(Graph graph, String path) throws IOException {

        StringBuilder sb = new StringBuilder();

        sb.append("digraph G {\n");

        for (Edge e : graph.getEdges()) {
            sb.append("  ").append(e.src)
              .append(" -> ")
              .append(e.dst)
              .append(";\n");
        }

        sb.append("}");

        Files.write(Paths.get(path), sb.toString().getBytes());
    }

    public static void outputGraphics(String dotFile, String outputFile)
            throws IOException, InterruptedException {

        ProcessBuilder pb = new ProcessBuilder(
                "dot", "-Tpng", dotFile, "-o", outputFile);

        pb.start().waitFor();
    }
}

