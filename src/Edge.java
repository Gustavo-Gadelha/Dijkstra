public record Edge(int destination, int weight) {

    public Edge {
        if (weight < 0) {
            throw new IllegalArgumentException(
                    "Dijkstra não suporta arestas com peso negativo. Peso informado: " + weight
            );
        }
    }

    @Override
    public String toString() {
        return "Edge{destination=" + destination + ", weight=" + weight + "}";
    }
}
