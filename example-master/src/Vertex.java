import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class Vertex<T> {
    private final T data;
    private final Map<Vertex<T>, Double> adjacentVertices;

    public Vertex(T data) {
        this.data = data;
        this.adjacentVertices = new LinkedHashMap<>();
    }

    public T getData() {
        return data;
    }

    public Map<Vertex<T>, Double> getAdjacentVertices() {
        return adjacentVertices;
    }

    public void addAdjacentVertex(Vertex<T> destination, double weight) {
        adjacentVertices.put(destination, weight);
    }

    public boolean hasAdjacentVertex(Vertex<T> destination) {
        return adjacentVertices.containsKey(destination);
    }

    public double getWeight(Vertex<T> destination) {
        Double weight = adjacentVertices.get(destination);
        if (weight == null) {
            throw new IllegalArgumentException("There is no edge to " + destination);
        }

        return weight;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Vertex<?> vertex = (Vertex<?>) o;
        return Objects.equals(data, vertex.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data);
    }

    @Override
    public String toString() {
        return String.valueOf(data);
    }
}
