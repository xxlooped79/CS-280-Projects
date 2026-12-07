package assignments.graphs;

import java.util.Set;
import java.util.HashSet;

/**
 * Represents a graph using an adjacency matrix.
 */
public class AdjacencyMatrix {
    private boolean[][] matrix;

    /**
     * Construct an AdjacencyMatrix representation of a graph with vertices V and edges E.
     * @param V a set of vertices, labeled with integers
     * @param E a set of edges
     *
     * NOTE: The vertices are labeled from 0 to n - 1.
     */
    public AdjacencyMatrix(Set<Integer> V, Set<Edge> E) {
        int n = V.size();
        this.matrix = new boolean[n][n];

        for (Edge e : E) {
            this.matrix[e.src][e.tgt] = true;
        }
    }

    /**
     * Report whether or not this graph has a given edge.
     * @param e the Edge
     * @return true if the graph contains the edge
     */
    public boolean hasEdge(Edge e) {
        return matrix[e.src][e.tgt];
    }

    /**
     * Construct an AdjacencyMatrix representation of the graph G.
     * @param G the graph, as an AdjacencyList
     */
    public AdjacencyMatrix(AdjacencyList G) {
        this(G.getVertices(), G.getEdges());
    }

    /**
     * Return a set of vertices in this graph.
     *
     * Each vertex is represented by an integer.
     *
     * @return a set of vertices
     */
    public Set<Integer> getVertices() {
        Set<Integer> V = new HashSet<>();

        for (int i = 0; i < matrix.length; i++) {
            V.add(i);
        }

        return V;
    }

    /**
     * Return a set of edges in this graph.
     * @return a set of edges
     */
    public Set<Edge> getEdges() {
        Set<Edge> E = new HashSet<>();

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if (matrix[i][j]) {
                    E.add(new Edge(i, j));
                }
            }
        }

        return E;
    }
}