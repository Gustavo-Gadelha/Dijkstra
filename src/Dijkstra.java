import java.util.*;

public class Dijkstra {

    private static final int INFINITY = Integer.MAX_VALUE;
    private static final int EMPTY = -1;


    public static void run(Graph graph, int source) {
        int V = graph.getVertices();

        int[] distance = new int[V];
        Arrays.fill(distance, INFINITY);
        distance[source] = 0;

        int[] predecessor = new int[V];
        Arrays.fill(predecessor, EMPTY);

        PriorityQueue<Node> minHeap = new PriorityQueue<>();
        minHeap.offer(new Node(source, 0));

        while (!minHeap.isEmpty()) {
            Node current = minHeap.poll();
            int u = current.vertex();

            if (current.distance() > distance[u]) {
                continue;
            }

            for (Edge edge : graph.getEdges(u)) {
                int v = edge.destination();

                int newDist = distance[u] + edge.weight();
                if (newDist < distance[v]) {
                    distance[v] = newDist;
                    predecessor[v] = u;
                    minHeap.offer(new Node(v, newDist));
                }
            }
        }

        show(source, distance, predecessor);
    }


    private static void show(int source, int[] dist, int[] pred) {
        IO.println("=== Resultado do Dijkstra (origem: " + source + ") ===");
        for (int i = 0; i < dist.length; i++) {
            if (dist[i] == INFINITY) {
                IO.println("  %d -> %d : INALCANÇÁVEL".formatted(source, i));
            } else {
                IO.println("  %d -> %d : distância = %-5d caminho = %s".formatted(source, i, dist[i], buildPath(i, pred)));
            }
        }
    }

    private static List<Integer> buildPath(int target, int[] pred) {
        List<Integer> path = new ArrayList<>();
        for (int v = target; v != EMPTY; v = pred[v]) {
            path.add(v);
        }

        Collections.reverse(path);
        return path;
    }
}