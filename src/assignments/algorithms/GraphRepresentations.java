package assignments.algorithms;

import java.util.Set;
import java.util.HashSet;
import assignments.graphs.Edge;
import assignments.graphs.AdjacencyMatrix;
import assignments.graphs.AdjacencyList;

/**
 * Tests conversions between different graph representations.
 */
public class GraphRepresentations {

    /**
     * Creates a graph and tests its representations.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {

        Set<Integer> V = new HashSet<>();
        Set<Edge> E = new HashSet<>();

        // Add vertices.
        V.add(0);
        V.add(1);
        V.add(2);
        V.add(3);

        // Add edges.
        E.add(new Edge(0, 1));
        E.add(new Edge(0, 2));
        E.add(new Edge(1, 3));
        E.add(new Edge(2, 3));

        // Create an adjacency matrix and adjacency list.
        AdjacencyMatrix matrix = new AdjacencyMatrix(V, E);
        AdjacencyList list = new AdjacencyList(V, E);

        // Test the adjacency matrix.
        assert matrix.getVertices().equals(V);
        assert matrix.getEdges().equals(E);

        // Test the adjacency list.
        assert list.getVertices().equals(V);
        assert list.getEdges().equals(E);

        // Convert the adjacency matrix to an adjacency list.
        AdjacencyList newList = new AdjacencyList(matrix);

        assert newList.getVertices().equals(V);
        assert newList.getEdges().equals(E);

        // Convert the adjacency list to an adjacency matrix.
        AdjacencyMatrix newMatrix = new AdjacencyMatrix(list);

        assert newMatrix.getVertices().equals(V);
        assert newMatrix.getEdges().equals(E);

        // Test whether edges exist.
        assert matrix.hasEdge(new Edge(0, 1));
        assert list.hasEdge(new Edge(0, 1));

        assert !matrix.hasEdge(new Edge(3, 0));
        assert !list.hasEdge(new Edge(3, 0));

        System.out.println("GraphRepresentations passes all tests.");
    }
}