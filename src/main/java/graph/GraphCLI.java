package graph;

import java.io.IOException;
import java.util.Scanner;

public class GraphCLI {

    // Standardized error message constant
    private static final String INVALID_OPTION_MSG = "Invalid option. Please try again.";

    // This is the main class that the user can actually interact with the program
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Graph graph = null;

        // 1. Choose import or new
        System.out.println("Welcome to Graph Client!");
        System.out.println("This program is created by Terrence Li from CSE 464 2026 Spring.");
        System.out.println("Options:");
        System.out.println("1 - Import graph from DOT file");
        System.out.println("2 - Create a new empty graph");
        System.out.print("Enter choice (1 or 2): ");
        String choice = scanner.nextLine().trim();

        try {
            if (choice.equals("1")) {
                System.out.print("Enter DOT file path: ");
                String filePath = scanner.nextLine().trim();
                graph = GraphParser.parseGraph(filePath);
                System.out.println("Graph imported successfully!");
            } else {
                graph = new Graph();
                System.out.println("New empty graph created!");
            }
        } catch (IOException e) {
            System.err.println("Error reading DOT file: " + e.getMessage());
            return;
        }

        // 2. Main operation loop
        while (true) {
            printMenu();

            String op = scanner.nextLine().trim();

            try {
                switch (op) {
                    case "1":
                        System.out.print("Enter node label: ");
                        String node = scanner.nextLine().trim();
                        graph.addNode(node);
                        System.out.println("Node added.");
                        break;

                    case "2":
                        System.out.print("Enter nodes separated by commas: ");
                        String[] nodes = scanner.nextLine().split(",");
                        for (int i = 0; i < nodes.length; i++) nodes[i] = nodes[i].trim();
                        graph.addNodes(nodes);
                        System.out.println("Nodes added.");
                        break;

                    case "3":
                        System.out.print("Enter source node: ");
                        String src = scanner.nextLine().trim();
                        System.out.print("Enter destination node: ");
                        String dst = scanner.nextLine().trim();
                        graph.addEdge(src, dst);
                        System.out.println("Edge added.");
                        break;

                    case "4":
                        System.out.println("\n" + graph.toString());
                        break;

                    case "5":
                        System.out.print("Enter output DOT file path: ");
                        String dotPath = scanner.nextLine().trim();
                        GraphParser.outputDOTGraph(graph, dotPath);
                        System.out.println("Graph exported to DOT file: " + dotPath);
                        break;

                    case "6":
                        System.out.print("Enter output DOT file path: ");
                        String dotPath2 = scanner.nextLine().trim();
                        System.out.print("Enter output PNG file path: ");
                        String pngPath = scanner.nextLine().trim();
                        GraphParser.outputDOTGraph(graph, dotPath2);
                        GraphParser.outputGraphics(dotPath2, pngPath);
                        System.out.println("Graph exported to DOT and PNG files.");
                        break;

                    case "7":
                        System.out.print("Enter output file path: ");
                        String outputPath = scanner.nextLine().trim();
                        graph.outputGraph(outputPath);
                        System.out.println("Graph exported (toString) to file: " + outputPath);
                        break;

                    case "8":
                        System.out.print("Enter node label to remove: ");
                        String removeNode = scanner.nextLine().trim();
                        graph.removeNode(removeNode);
                        System.out.println("Node removed.");
                        break;

                    case "9":
                        System.out.print("Enter nodes to remove (comma separated): ");
                        String[] removeNodes = scanner.nextLine().split(",");
                        for (int i = 0; i < removeNodes.length; i++) {
                            removeNodes[i] = removeNodes[i].trim();
                        }
                        graph.removeNodes(removeNodes);
                        System.out.println("Nodes removed.");
                        break;

                    case "10":
                        System.out.print("Enter source node: ");
                        String rSrc = scanner.nextLine().trim();
                        System.out.print("Enter destination node: ");
                        String rDst = scanner.nextLine().trim();
                        graph.removeEdge(rSrc, rDst);
                        System.out.println("Edge removed.");
                        break;

                    case "11":
                        System.out.print("Enter source node: ");
                        String bfsSrc = scanner.nextLine().trim();
                        System.out.print("Enter destination node: ");
                        String bfsDst = scanner.nextLine().trim();

                        Path bfsPath = graph.GraphSearch(
                            bfsSrc,
                            bfsDst,
                            Algorithm.BFS
                        );

                        if (bfsPath == null) {
                            System.out.println("No path found.");
                        } else {
                            System.out.println("Path found: " + bfsPath);
                        }
                        break;

                    case "12":
                        System.out.print("Enter source node: ");
                        String dfsSrc = scanner.nextLine().trim();
                       System.out.print("Enter destination node: ");
                        String dfsDst = scanner.nextLine().trim();

                        Path dfsPath = graph.GraphSearch(
                            dfsSrc,
                            dfsDst,
                            Algorithm.DFS
                        );

                        if (dfsPath == null) {
                            System.out.println("No path found.");
                        } else {
                            System.out.println("Path found: " + dfsPath);
                        }
                        break;

                    case "13":
                        System.out.print("Enter source node: ");
                        String rwSrc = scanner.nextLine().trim();
                        System.out.print("Enter destination node: ");
                        String rwDst = scanner.nextLine().trim();

                        System.out.println("random testing");
                        Path rwPath = graph.GraphSearch(rwSrc, rwDst, Algorithm.RANDOM_WALK);
                        
                        if (rwPath == null) {
                            System.out.println("No path found.");
                        } else {
                            System.out.println("Path found: " + rwPath);
                        }
                        break;
                        
                    case "0":
                        System.out.println("Exiting GraphCLI. Goodbye!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid option. Please try again.");
                        break;
                }
            } catch (IOException | InterruptedException | IllegalArgumentException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    // Helper method to print the main menu
    private static void printMenu() {
        System.out.println("\nGraph Operations:");
        System.out.println("1 - Add a node");
        System.out.println("2 - Add multiple nodes (comma separated)");
        System.out.println("3 - Add an edge");
        System.out.println("4 - Output graph to console");
        System.out.println("5 - Output graph to DOT file");
        System.out.println("6 - Output graph to DOT file and PNG");
        System.out.println("7 - Output graph (toString) to file");
        System.out.println("8 - Remove a node");
        System.out.println("9 - Remove multiple nodes (comma separated)");
        System.out.println("10 - Remove an edge");
        System.out.println("11 - Search path (BFS)");
        System.out.println("12 - Search path (DFS)");
        System.out.println("13 - Search path (Random Walk)");
        System.out.println("0 - Exit");
        System.out.print("Enter your choice: ");
    }
}
