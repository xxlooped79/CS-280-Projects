package assignments.graphs;

import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a graph using an adjacency list.
 */
public class AdjacencyList {
    private List<List<Integer>> edges;

    /**
     * Construct an AdjacencyList representation of a graph with vertices V and edges E.
     * @param V a set of vertices, labeled with integers
     * @param E a set of edges
     *
     * NOTE: The vertices are labeled from 0 to n - 1.
     */
    public AdjacencyList(Set<Integer> V, Set<Edge> E) {
        int n = V.size();
        this.edges = new ArrayList<List<Integer>>(n);

        for (int i = 0; i < n; i++) {
            this.edges.add(new ArrayList<Integer>());
        }

        for (Edge e : E) {
            this.edges.get(e.src).add(e.tgt);
        }
    }

    /**
     * Report whether or not this graph has a given edge.
     * @param e the Edge
     * @return true if the graph contains the edge
     */
    public boolean hasEdge(Edge e) {
        return this.edges.get(e.src).contains(e.tgt);
    }

    /**
     * Construct an AdjacencyList representation of the graph G.
     * @param G the graph, as an AdjacencyMatrix
     */
    public AdjacencyList(AdjacencyMatrix G) {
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

        for (int i = 0; i < edges.size(); i++) {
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

        for (int i = 0; i < edges.size(); i++) {
            for (int j : edges.get(i)) {
                E.add(new Edge(i, j));
            }
        }

        return E;
    }
}