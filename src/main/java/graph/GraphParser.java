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

    // Feature 4: output the imported graph to a DOT file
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

    // Feature 4: output the DOT file to graphics
    public static void outputGraphics(String dotFile, String outputFile)
            throws IOException, InterruptedException {

        // using a separate process to transform the DOT file to png using command "dot -Tpng dotFile -o outputFile"
        ProcessBuilder pb = new ProcessBuilder("dot", "-Tpng", dotFile, "-o", outputFile);

        pb.start().waitFor();
    }
}



