import java.util.ArrayList;
import java.util.List;

public class Graph {

    private final int vertices;
    private final List<List<Edge>> adjacencyList;

    public Graph(int vertices) {
        if (vertices <= 0) {
            throw new IllegalArgumentException("O grafo deve ter ao menos um vértice.");
        }

        this.vertices = vertices;
        this.adjacencyList = new ArrayList<>(vertices);

        for (int i = 0; i < vertices; i++) {
            adjacencyList.add(new ArrayList<>());
        }
    }

    public void addEdge(int source, int destination, int weight) {
        validateVertex(source);
        validateVertex(destination);
        adjacencyList.get(source).add(new Edge(destination, weight));
    }

    public void addUndirectedEdge(int source, int destination, int weight) {
        addEdge(source, destination, weight);
        addEdge(destination, source, weight);
    }


    public List<Edge> getEdges(int vertex) {
        validateVertex(vertex);
        return adjacencyList.get(vertex);
    }

    private void validateVertex(int v) {
        if (v < 0 || v >= vertices) {
            throw new IllegalArgumentException(
                    "Vértice %d inválido. O grafo possui %d vértices (0 a %d).".formatted(v, vertices, vertices - 1)
            );
        }
    }

    public int getVertices() {
        return vertices;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Graph{vertices=").append(vertices).append("}\n");
        for (int i = 0; i < vertices; i++) {
            sb.append("  ").append(i).append(" -> ").append(adjacencyList.get(i)).append("\n");
        }
        return sb.toString();
    }
}
