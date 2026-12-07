package assignments.algorithms;

import org.jgrapht.graph.SimpleGraph;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.Graphs;
import org.jgrapht.ext.JGraphXAdapter;
import com.mxgraph.swing.mxGraphComponent;
import com.mxgraph.layout.mxCircleLayout;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.util.Queue;
import java.util.LinkedList;
import java.util.HashMap;

/**
 * Finds and visualizes the maximum degree of separation
 * in a graph using Breadth-First Search.
 */
public class KevinBacon {

    /**
     * Changes the color of a vertex.
     *
     * @param adapter the graph visualization
     * @param actor the vertex
     * @param color the new color
     */
    public static void colorVertex(
            JGraphXAdapter<String, DefaultEdge> adapter,
            String actor, String color) {

        adapter.setCellStyles("fillColor", color,
            new Object[] {adapter.getVertexToCellMap().get(actor)});
    }

    /**
     * Pauses the algorithm so its steps can be seen.
     */
    public static void pause() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Finds the shortest distances from a starting vertex.
     *
     * @param graph the graph of actors
     * @param start the starting actor
     * @param previous stores the previous vertex in each path
     * @param adapter the graph visualization
     * @return the shortest distances
     */
    public static HashMap<String, Integer> bfs(
            SimpleGraph<String, DefaultEdge> graph,
            String start,
            HashMap<String, String> previous,
            JGraphXAdapter<String, DefaultEdge> adapter)
            throws Exception {

        Queue<String> queue = new LinkedList<>();
        HashMap<String, Integer> distances = new HashMap<>();

        queue.add(start);
        distances.put(start, 0);

        SwingUtilities.invokeAndWait(() -> {
            for (String actor : graph.vertexSet()) {
                colorVertex(adapter, actor, "#D3D3D3");
            }
            colorVertex(adapter, start, "#6495ED");
        });

        pause();

        while (!queue.isEmpty()) {
            String current = queue.remove();

            for (String neighbor :
                    Graphs.neighborListOf(graph, current)) {

                if (!distances.containsKey(neighbor)) {

                    distances.put(neighbor,
                        distances.get(current) + 1);

                    previous.put(neighbor, current);
                    queue.add(neighbor);

                    SwingUtilities.invokeAndWait(() ->
                        colorVertex(adapter, neighbor, "#6495ED"));

                    pause();
                }
            }
        }

        return distances;
    }

    /**
     * Finds and highlights the graph diameter.
     *
     * @param graph the graph of actors
     * @param adapter the graph visualization
     * @return the diameter, or -1 if disconnected
     */
    public static int diameter(
            SimpleGraph<String, DefaultEdge> graph,
            JGraphXAdapter<String, DefaultEdge> adapter)
            throws Exception {

        int maxDistance = 0;
        LinkedList<String> longestPath = new LinkedList<>();

        for (String actor : graph.vertexSet()) {

            System.out.println("Starting BFS from: " + actor);

            HashMap<String, String> previous = new HashMap<>();

            HashMap<String, Integer> distances =
                bfs(graph, actor, previous, adapter);

            if (distances.size() != graph.vertexSet().size()) {
                return -1;
            }

            for (String target : distances.keySet()) {

                int distance = distances.get(target);

                if (distance > maxDistance || longestPath.isEmpty()) {
                    maxDistance = distance;

                    longestPath.clear();

                    String current = target;

                    while (current != null) {
                        longestPath.addFirst(current);
                        current = previous.get(current);
                    }
                }
            }
        }

        // Highlight the longest shortest path.
        SwingUtilities.invokeAndWait(() -> {

            for (String actor : graph.vertexSet()) {
                colorVertex(adapter, actor, "#D3D3D3");
            }

            for (String actor : longestPath) {
                colorVertex(adapter, actor, "#90EE90");
            }

            for (int i = 0; i < longestPath.size() - 1; i++) {

                DefaultEdge edge = graph.getEdge(
                    longestPath.get(i),
                    longestPath.get(i + 1));

                Object cell = adapter.getEdgeToCellMap().get(edge);

                adapter.setCellStyles("strokeColor", "#008000",
                    new Object[] {cell});

                adapter.setCellStyles("strokeWidth", "3",
                    new Object[] {cell});
            }
        });

        System.out.println("Longest shortest path: " + longestPath);

        return maxDistance;
    }

    /**
     * Displays the graph in a window.
     *
     * @param adapter the graph visualization
     */
    public static void visualize(
            JGraphXAdapter<String, DefaultEdge> adapter) {

        mxCircleLayout layout = new mxCircleLayout(adapter);
        layout.execute(adapter.getDefaultParent());

        mxGraphComponent component =
            new mxGraphComponent(adapter);

        JFrame frame = new JFrame("Six Degrees of Kevin Bacon");

        frame.add(component);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    /**
     * Creates the graph and runs the demonstration.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) throws Exception {

        SimpleGraph<String, DefaultEdge> graph =
            new SimpleGraph<>(DefaultEdge.class);

        // Add vertices.
        graph.addVertex("Kevin Bacon");
        graph.addVertex("Tom Hanks");
        graph.addVertex("Bill Paxton");
        graph.addVertex("Tim Allen");
        graph.addVertex("Robin Wright");
        graph.addVertex("Jamie Lee Curtis");

        // Add edges.
        graph.addEdge("Kevin Bacon", "Tom Hanks");
        graph.addEdge("Kevin Bacon", "Bill Paxton");
        graph.addEdge("Tom Hanks", "Tim Allen");
        graph.addEdge("Tom Hanks", "Robin Wright");
        graph.addEdge("Tim Allen", "Jamie Lee Curtis");


        JGraphXAdapter<String, DefaultEdge> adapter =
            new JGraphXAdapter<>(graph);

        SwingUtilities.invokeAndWait(() -> visualize(adapter));

        int result = diameter(graph, adapter);

        if (result == -1) {
            System.out.println("The graph is disconnected.");
        } else {
            System.out.println(
                "Maximum degree of separation: " + result);
        }
    }
}