import java.util.LinkedList;
import java.util.Queue;

public class BreadthFirstSearch<T> extends Search<T>{
    public BreadthFirstSearch(WeightedGraph<T> graph, T source) {
        super(source);

        bfs(graph, source);
    }

    public BreadthFirstSearch(UnweightedGraph<T> graph, T source) {
        super(source);

        bfs(graph, source);
    }

    private void bfs(WeightedGraph<T> graph, T current) {
        marked.add(current);

        Queue<T> queue = new LinkedList<>();
        queue.add(current);

        while (!queue.isEmpty()) {
            T vertex = queue.remove();

            for (T neighbor : graph.adjacencyList(vertex)) {
                if (!marked.contains(neighbor)) {
                    marked.add(neighbor);
                    edgeTo.put(neighbor, vertex);
                    queue.add(neighbor);
                }
            }
        }
    }

    private void bfs(UnweightedGraph<T> graph, T current) {
        marked.add(current);


        Queue<T> queue = new LinkedList<>();
        queue.add(current);

        while (!queue.isEmpty()) {
            T v = queue.remove();

            for (T vertex : graph.adjacencyList(v)) {
                if (!marked.contains(vertex)) {
                    marked.add(vertex);
                    edgeTo.put(vertex, v);
                    queue.add(vertex);
                }
            }
        }
    }
}
