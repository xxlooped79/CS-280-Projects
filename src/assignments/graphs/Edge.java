package assignments.graphs;

/**
 * Represents an edge between two vertices in a graph.
 */
public class Edge {

    /** The source vertex. */
    public final int src;

    /** The target vertex. */
    public final int tgt;

    /**
     * Construct an immutable edge, indicating a source
     * vertex and a target vertex.
     *
     * @param src the source vertex label
     * @param tgt the target vertex label
     */
    public Edge(int src, int tgt) {
        this.src = src;
        this.tgt = tgt;
    }

    /**
     * Two edges are equal if their source and target match.
     *
     * @param o the object to compare to
     * @return true if both edges have the same source and target
     */
    public boolean equals(Object o) {
        if (!(o instanceof Edge)) {
            return false;
        }

        Edge e = (Edge) o;
        return src == e.src && tgt == e.tgt;
    }

    /**
     * A hashing function that respects the three criteria
     * from Java documentation:
     * 1. Consistent within a single program execution.
     * 2. Two equal edges give the same hash code.
     * 3. Two unequal edges give different hash codes as often as possible.
     *
     * @return a hash
     */
    public int hashCode() {
        return 31 * src + tgt;
    }
}