# Directed Graph Manager (`CSE464-GraphManager`)

[![Java CI](https://github.com/TerrenceRLi/CSE-464-2026-terrenc2/actions/workflows/ci.yml/badge.svg)](https://github.com/TerrenceRLi/CSE-464-2026-terrenc2/actions/workflows/ci.yml)

A Java 18 / Apache Maven directed-graph library and interactive CLI supporting DOT file parsing, cascading node/edge mutations, Graphviz PNG rendering, and extensible pathfinding (**BFS**, **DFS**, and **Random Walk**) built with the **Template Method** and **Strategy** design patterns.

Developed for **CSE 464: Software Quality Assurance and Testing** (Arizona State University, Spring 2026), emphasizing clean refactoring, pull-request review discipline, JUnit 5 unit testing, and GitHub Actions CI.

---

## Key Features

- **DOT Import & Export:** Parse directed graphs from Graphviz `.dot` files (`GraphParser`), serialize back to `.dot` or human-readable text, and render graphs directly to `.png` via Graphviz (`dot -Tpng`).
- **Safe Graph Mutations:** Add/remove single or batch nodes and edges with automatic deduplication, cascading edge cleanup on node removal, and explicit `IllegalArgumentException` validation on invalid operations.
- **Extensible Pathfinding (`BFS`, `DFS`, `Random Walk`):** Unified `Graph.GraphSearch(src, dst, Algorithm)` API returning immutable `Path` objects (`Collections.unmodifiableList`).
- **Interactive CLI (`GraphCLI`):** 14-option terminal menu for loading/creating graphs, mutating vertices/edges, running path searches, and exporting DOT/PNG artifacts.
- **Automated Testing & CI:** 28 JUnit 5 unit tests verified automatically on pushes (`main`, `refactor`) and pull requests (`main`) via GitHub Actions.

---

## Architecture & Refactoring

Pathfinding was refactored from duplicated search logic into a combined **Template Method + Strategy** hierarchy:

```mermaid
classDiagram
    class Graph {
        +addNode(label)
        +addEdge(src, dst)
        +removeNode(label)
        +GraphSearch(src, dst, Algorithm) Path
    }
    class SearchStrategy {
        <<abstract>>
        +search(graph, src, dst) Path
        #storeNode(node)*
        #getNextNode()*
        #hasMoreNodes()*
        #processNeighbors(neighbors, current, visited, parent)*
        -reconstructPath(parent, dstLabel) Path
    }
    class BFSStrategy {
        -Queue~String~ queue
    }
    class DFSStrategy {
        -Stack~String~ stack
    }
    class RandomWalkStrategy {
        -String nextNode
        -Random random
    }

    Graph --> SearchStrategy : delegates search
    SearchStrategy <|-- BFSStrategy
    SearchStrategy <|-- DFSStrategy
    SearchStrategy <|-- RandomWalkStrategy
```

- **`SearchStrategy.search()`** owns shared traversal invariants (visited tracking, parent-pointer recording, cycle prevention, and path reconstruction) while delegating frontier ordering to concrete strategies (`BFSStrategy`, `DFSStrategy`, `RandomWalkStrategy`).
- Refactored incrementally using 6 Martin Fowler refactorings (*Change Function Declaration*, *Extract Method*, *Rename Variable*, *Substitute Algorithm*) and self-reviewed pull requests before merging `refactor` → `main`.

---

## Quick Start

### Prerequisites
- **Java 18+** (Temurin / OpenJDK)
- **Apache Maven 3.8+**
- **Graphviz** (`dot` on `PATH`, required for PNG export and `testOutputGraphics`)

### Build & Run Tests
```bash
git clone https://github.com/TerrenceRLi/CSE-464-2026-terrenc2.git
cd CSE-464-2026-terrenc2

# Compile, run all 28 JUnit 5 tests, and build the executable JAR
mvn package
```

### Run the Interactive CLI
```bash
java -jar target/CSE464-GraphManager-1.0-SNAPSHOT.jar
```

Try importing one of the bundled sample graphs (e.g., `example/input4.dot`) when prompted:

```text
Options:
1 - Import graph from DOT file
2 - Create a new empty graph
Enter choice (1 or 2): 1
Enter DOT file path: example/input4.dot
Graph imported successfully!
```

From the menu you can add/remove nodes and edges (`1`–`3`, `8`–`10`), print or export DOT/PNG files (`4`–`7`), and search paths via BFS (`11`), DFS (`12`), or Random Walk (`13`).

---

## Testing & Continuous Integration

All **28 unit tests** live in [`src/test/java/graph/GraphTest.java`](src/test/java/graph/GraphTest.java) (JUnit Jupiter 5.9.3):

| Test Group | Count | Coverage |
| :--- | :---: | :--- |
| **Parsing & Export** | 4 | DOT file import, text output, DOT export, live Graphviz PNG rendering |
| **Graph CRUD & Value Objects** | 9 | Single/batch node & edge addition, cascading removal, exception paths, `Node`/`Edge`/`Path` equality, hashing, and immutability |
| **Pathfinding (`BFS`, `DFS`, `Random Walk`)** | 15 | 5 scenarios per algorithm: standard path, branching path, missing source, unreachable target, and self-path |

**GitHub Actions (`.github/workflows/ci.yml`):** Runs on `ubuntu-latest` with Temurin JDK 18, Maven dependency caching, and automated `graphviz` installation, executing `mvn -B package` on every push to `main`/`refactor` and every pull request targeting `main`.

---

## Project Structure

```text
.
├── .github/workflows/ci.yml      # GitHub Actions CI pipeline
├── pom.xml                       # Maven build, JUnit 5, executable JAR config
├── example/                      # Sample directed DOT graphs (input.dot - input4.dot)
├── expected/                     # Golden outputs for parsing and Graphviz rendering tests
├── src/
│   ├── main/java/graph/
│   │   ├── Graph.java            # Core directed graph & GraphSearch entry point
│   │   ├── GraphParser.java      # DOT parser/exporter & Graphviz ProcessBuilder wrapper
│   │   ├── GraphCLI.java         # Interactive 14-option CLI client
│   │   ├── SearchStrategy.java   # Abstract Template Method base for pathfinding
│   │   ├── BFSStrategy.java      # Shortest-hop FIFO queue strategy
│   │   ├── DFSStrategy.java      # Lexicographical LIFO stack strategy
│   │   ├── RandomWalkStrategy.java # Stochastic unvisited-neighbor walk strategy
│   │   ├── Algorithm.java        # Strategy selector enum
│   │   └── Node.java / Edge.java / Path.java
│   └── test/java/graph/
│       └── GraphTest.java        # 28 JUnit 5 unit tests
└── readme.pdf                    # Course refactoring & PR documentation
```

---

## Author

**Terrence Li** — B.S. Computer Science (Barrett, The Honors College), Arizona State University  
[GitHub](https://github.com/TerrenceRLi)
