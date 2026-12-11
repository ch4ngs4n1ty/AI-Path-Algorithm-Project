# City Path Search
**Java · Graph traversal · BFS / DFS / A***

Compare three search strategies on the same city graph. The program reads city coordinates and connections, searches between two named cities, and prints each route, its hop count, and total distance.

## Run

Requires a JDK. Run from the repository root so the data files resolve:

```bash
javac *.java
java Search in1 result.txt
cat result.txt
```

The two arguments are an input file and output file. Use `-` for standard input or output:

```bash
java Search in1 -
```

The input contains a start city and destination on separate lines. Use the spellings in [city.dat](city.dat); [in1](in1) and [in2](in2) are supplied examples.

## Reading the implementation

| File | Responsibility |
| --- | --- |
| [Search.java](Search.java) | Load the graph, run all searches, format results |
| [City.java](City.java) | City data, neighbors, and distance calculations |
| [BFS.java](BFS.java) | Breadth-first traversal |
| [DFS.java](DFS.java) | Depth-first traversal |
| [ASTAR.java](ASTAR.java), [astarNode.java](astarNode.java) | A* search and its node representation |
| [edge.dat](edge.dat) | Undirected connections |

BFS minimizes hops in an unweighted graph; DFS follows a traversal order and is not a shortest-path guarantee. A* uses distance and a heuristic. Compare both hop counts and distance instead of treating them as the same objective.

## Check an example

Compare generated output with [out1.txt](out1.txt), allowing for trailing whitespace and blank lines. The Java sources compile and the first sample's nonblank output matches the supplied reference.

This is an educational implementation. Input validation is limited; use valid two-line city inputs and the original data format. The original algorithms and assignment artifacts are preserved.
