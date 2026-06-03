void main() {

    IO.println();
    IO.println("╔══════════════════════════════════════╗");
    IO.println("║  Exemplo 1 — Grafo não-direcionado   ║");
    IO.println("╚══════════════════════════════════════╝");

    Graph undirected = new Graph(6);
    undirected.addUndirectedEdge(0, 1, 2);
    undirected.addUndirectedEdge(0, 3, 6);
    undirected.addUndirectedEdge(1, 2, 3);
    undirected.addUndirectedEdge(1, 3, 8);
    undirected.addUndirectedEdge(1, 4, 5);
    undirected.addUndirectedEdge(2, 5, 7);
    undirected.addUndirectedEdge(3, 4, 9);
    undirected.addUndirectedEdge(4, 5, 1);

    IO.println(undirected);
    Dijkstra.run(undirected, 0);

    IO.println();
    IO.println("╔══════════════════════════════════════╗");
    IO.println("║    Exemplo 2 — Grafo direcionado     ║");
    IO.println("╚══════════════════════════════════════╝");

    Graph directed = new Graph(5);
    directed.addEdge(0, 1, 10);
    directed.addEdge(0, 2, 3);
    directed.addEdge(2, 1, 4);
    directed.addEdge(2, 3, 8);
    directed.addEdge(2, 4, 2);
    directed.addEdge(1, 3, 2);
    directed.addEdge(3, 4, 5);
    directed.addEdge(4, 3, 1);

    IO.println(directed);
    Dijkstra.run(directed, 0);

    IO.println();
    IO.println("╔════════════════════════════════════════════════╗");
    IO.println("║  Exemplo 3 — Vértices inalcançáveis            ║");
    IO.println("╚════════════════════════════════════════════════╝");

    Graph unreachable = new Graph(5);
    unreachable.addEdge(0, 1, 1);
    unreachable.addEdge(1, 2, 2);
    unreachable.addEdge(2, 2, 4);
    unreachable.addEdge(4, 3, 1);

    IO.println(unreachable);
    Dijkstra.run(unreachable, 0);

}