import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class GraphAssignmentTest {
    public static void main(String[] args) {
        testWeightedGraphStoresWeightsInVertices();
        testBreadthFirstSearchOnWeightedGraph();
        testDijkstraFindsShortestWeightedPath();
        testDirectedWeightedGraphDirection();
        testUnchangedMainRuns();

        System.out.println("All graph assignment tests passed.");
    }

    private static void testWeightedGraphStoresWeightsInVertices() {
        WeightedGraph<String> graph = new WeightedGraph<>(true);
        graph.addEdge("Almaty", "Astana", 2.1);
        graph.addEdge("Almaty", "Shymkent", 7.2);

        assertEquals(3, graph.getVerticesCount(), "weighted graph vertex count");
        assertEquals(2, graph.getEdgesCount(), "weighted graph edge count");
        assertTrue(graph.hasVertex("Almaty"), "weighted graph has source vertex");
        assertTrue(graph.hasEdge("Almaty", "Astana"), "weighted graph has forward edge");
        assertTrue(graph.hasEdge("Astana", "Almaty"), "undirected graph has reverse edge");
        assertDoubleEquals(2.1, graph.getWeight("Almaty", "Astana"), "stored edge weight");

        Vertex<String> almaty = graph.getVertex("Almaty");
        Vertex<String> astana = graph.getVertex("Astana");
        assertTrue(almaty.hasAdjacentVertex(astana), "vertex object stores adjacency");
        assertDoubleEquals(2.1, almaty.getWeight(astana), "vertex object stores weight");

        Map<String, Double> adjacent = graph.getAdjacentVertices("Almaty");
        assertEquals(Double.valueOf(2.1), adjacent.get("Astana"), "adjacent vertex weight for Astana");
        assertEquals(Double.valueOf(7.2), adjacent.get("Shymkent"), "adjacent vertex weight for Shymkent");
    }

    private static void testBreadthFirstSearchOnWeightedGraph() {
        WeightedGraph<String> graph = new WeightedGraph<>(true);
        Main.fillWithWeights(graph);

        Search<String> bfs = new BreadthFirstSearch<>(graph, "Almaty");

        assertTrue(bfs.hasPathTo("Kyzylorda"), "BFS reaches Kyzylorda in weighted graph");
        assertListEquals(
                Arrays.asList("Almaty", "Shymkent", "Kyzylorda"),
                toList(bfs.pathTo("Kyzylorda")),
                "BFS path on weighted graph"
        );
    }

    private static void testDijkstraFindsShortestWeightedPath() {
        WeightedGraph<String> graph = new WeightedGraph<>(true);
        Main.fillWithWeights(graph);

        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, "Almaty");

        assertTrue(dijkstra.hasPathTo("Kyzylorda"), "Dijkstra reaches Kyzylorda");
        assertListEquals(
                Arrays.asList("Almaty", "Astana", "Shymkent", "Kyzylorda"),
                toList(dijkstra.pathTo("Kyzylorda")),
                "Dijkstra shortest weighted path"
        );
        assertDoubleEquals(11.4, dijkstra.distanceTo("Kyzylorda"), "Dijkstra shortest distance");
    }

    private static void testDirectedWeightedGraphDirection() {
        WeightedGraph<String> graph = new WeightedGraph<>(false);
        graph.addEdge("A", "B", 4.0);

        assertTrue(graph.hasEdge("A", "B"), "directed graph has inserted edge");
        assertFalse(graph.hasEdge("B", "A"), "directed graph does not add reverse edge");
        assertEquals(Arrays.asList("B"), graph.adjacencyList("A"), "directed adjacency list");
        assertEquals(1, graph.getEdgesCount(), "directed graph edge count");
    }

    private static void testUnchangedMainRuns() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));
            Main.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String text = output.toString();
        assertTrue(text.contains("Dijkstra:"), "Main prints Dijkstra section");
        assertTrue(text.contains("BFS on weighted graph:"), "Main prints weighted BFS section");
        assertTrue(text.contains("Almaty -> Astana -> Shymkent -> Kyzylorda ->"), "Main prints Dijkstra path");
        assertTrue(text.contains("Almaty -> Shymkent -> Kyzylorda ->"), "Main prints BFS path");
    }

    private static <T> List<T> toList(Iterable<T> iterable) {
        List<T> result = new ArrayList<>();
        for (T item : iterable) {
            result.add(item);
        }
        return result;
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertFalse(boolean condition, String message) {
        assertTrue(!condition, message);
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(message + " expected <" + expected + "> but was <" + actual + ">");
        }
    }

    private static void assertDoubleEquals(double expected, double actual, String message) {
        if (Math.abs(expected - actual) > 0.000001) {
            throw new AssertionError(message + " expected <" + expected + "> but was <" + actual + ">");
        }
    }

    private static <T> void assertListEquals(List<T> expected, List<T> actual, String message) {
        assertEquals(expected, actual, message);
    }
}
