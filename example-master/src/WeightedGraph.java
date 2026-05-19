import java.util.*;

public class WeightedGraph<T> {
    private final boolean undirected;
    private final Map<T, Vertex<T>> vertices = new LinkedHashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(T data) {
        if (hasVertex(data)) return;

        vertices.put(data, new Vertex<>(data));
    }

    public void addVertex(Vertex<T> vertex) {
        if (hasVertex(vertex.getData())) return;

        vertices.put(vertex.getData(), vertex);
    }

    public Vertex<T> getVertex(T data) {
        return vertices.get(data);
    }

    public void addEdge(T source, T dest, double weight) {
        if (!hasVertex(source)) {
            addVertex(source);
        }

        if (!hasVertex(dest)) {
            addVertex(dest);
        }

        if (hasEdge(source, dest) || source.equals(dest)) {
            return;
        }

        Vertex<T> sourceVertex = vertices.get(source);
        Vertex<T> destVertex = vertices.get(dest);
        sourceVertex.addAdjacentVertex(destVertex, weight);

        if (undirected) {
            destVertex.addAdjacentVertex(sourceVertex, weight);
        }
    }

    public int getVerticesCount() {
        return vertices.size();
    }

    public int getEdgesCount() {
        int count = 0;
        for (Vertex<T> vertex : vertices.values()) {
            count += vertex.getAdjacentVertices().size();
        }

        if (undirected) {
            count /= 2;
        }

        return count;
    }


    public boolean hasVertex(T data) {
        return vertices.containsKey(data);
    }

    public boolean hasEdge(T source, T dest) {
        if (!hasVertex(source)) return false;

        Vertex<T> sourceVertex = vertices.get(source);
        Vertex<T> destVertex = vertices.get(dest);

        return sourceVertex.hasAdjacentVertex(destVertex);
    }

    public List<T> adjacencyList(T data) {
        if (!hasVertex(data)) return Collections.emptyList();

        List<T> adjacencyList = new LinkedList<>();
        for (Vertex<T> vertex : vertices.get(data).getAdjacentVertices().keySet()) {
            adjacencyList.add(vertex.getData());
        }

        return adjacencyList;
    }

    public Map<T, Double> getAdjacentVertices(T data) {
        if (!hasVertex(data)) return Collections.emptyMap();

        Map<T, Double> result = new LinkedHashMap<>();
        for (Map.Entry<Vertex<T>, Double> entry : vertices.get(data).getAdjacentVertices().entrySet()) {
            result.put(entry.getKey().getData(), entry.getValue());
        }

        return result;
    }

    public double getWeight(T source, T dest) {
        if (!hasEdge(source, dest)) {
            throw new IllegalArgumentException("There is no edge from " + source + " to " + dest);
        }

        return vertices.get(source).getWeight(vertices.get(dest));
    }
}
