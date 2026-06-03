# Algoritmo de Dijkstra — Documentação

## 1. Implementação em Java

### Visão Geral das Classes

#### `Edge.java`

Representa uma aresta direcionada com peso. O construtor valida que o peso é não-negativo, garantindo compatibilidade
com o Dijkstra.

#### `Node.java`

Nó interno usado pela `PriorityQueue`. Implementa `Comparable<Node>` para ordenação crescente por distância, formando a
**min-heap**.

#### `Graph.java`

Grafo representado por **lista de adjacência** (`List<List<Edge>>`). Suporta arestas direcionadas (`addEdge`) e
não-direcionadas (`addUndirectedEdge`).

#### `Dijkstra.java`

Contém o método `run(Graph graph, int source)` que executa o algoritmo e imprime os resultados. A lógica é dividida em:

- **Inicialização** — distâncias como `INFINITY`, exceto a origem (`distance[source] = 0`).
- **Loop principal** — extrai o nó de menor distância da min-heap e relaxa suas arestas.
- **Impressão** — após o processamento, exibe distâncias e caminhos reconstruídos via array de predecessores.

### Saída Esperada

```
=== Resultado do Dijkstra (origem: 0) ===
  0 -> 0 : distância = 0     caminho = [0]
  0 -> 1 : distância = 2     caminho = [0, 1]
  0 -> 2 : distância = 5     caminho = [0, 1, 2]
  0 -> 3 : distância = 6     caminho = [0, 3]
  0 -> 4 : distância = 7     caminho = [0, 1, 4]
  0 -> 5 : distância = 8     caminho = [0, 1, 4, 5]
```

## 2. Análise de Complexidade

### Complexidade de Tempo

| Operação                     | Custo                |
|------------------------------|----------------------|
| Extração da min-heap         | O(log V) por nó      |
| Inserção na min-heap         | O(log V) por aresta  |
| Relaxamento de todas arestas | O(E log V)           |
| **Total**                    | **O((V + E) log V)** |

### Complexidade de Espaço

| Estrutura           | Espaço       |
|---------------------|--------------|
| `distance[]`        | O(V)         |
| `predecessor[]`     | O(V)         |
| Min-heap            | O(E)         |
| Lista de adjacência | O(V + E)     |
| **Total**           | **O(V + E)** |

## 3. Identificação da Técnica de Projeto

### Técnica: Algoritmo Guloso

A ideia gulosa aplicada aqui é:

> A cada iteração, escolha o vértice não-visitado com a **menor distância acumulada conhecida**
> e processe-o de forma definitiva.

Essa escolha é possível porque, com pesos não-negativos, nenhum caminho futuro poderá reduzir uma distância já mínima —
portanto, a decisão local ótima garante a solução global ótima.

## 4. Discussão Teórica

### 4.1 Como o Algoritmo Funciona?

O Dijkstra resolve o problema do **caminho mínimo de única fonte**: dado um vértice de
origem `s`, encontra a menor distância de `s` até os demais vértices do grafo.

**Passo a passo:**

1. Inicialize `distance[s] = 0` e `distance[v] = ∞` para todos os outros vértices.
2. Insira a origem na min-heap com distância 0.
3. Enquanto a heap não estiver vazia:
    - Extraia o vértice `u` com menor `distance[u]`.
    - Para cada vizinho `v` de `u` com aresta de peso `w`:
        - Se `distance[u] + w < distance[v]`, atualize `distance[v] = distance[u] + w` e registre `predecessor[v] = u`.
        - Insira `v` na heap com a nova distância.
4. Ao final, `distance[v]` contém o menor custo de `s` até `v`, e o caminho pode ser reconstruído via `predecessor[]`.

**Invariante:** ao extrair um vértice `u` da heap, `distance[u]` é definitivo — nenhuma atualização futura poderá
reduzi-lo.

### 4.2 Técnica de Projeto e Justificativa

O Dijkstra aplica a técnica **gulosa** por meio do **relaxamento de arestas**. A propriedade que torna a abordagem
gulosa correta é a seguinte:

Se todos os pesos são não-negativos, então o vértice com menor distância provisória na fila **não pode ser melhorado**
por nenhum caminho alternativo ainda não explorado — pois qualquer extensão de caminho só aumentaria (ou manteria) o
custo total.

Isso é conhecido como a **propriedade da escolha gulosa**, e junto com a **subestrutura ótima** dos caminhos mínimos,
garante a corretude do algoritmo.

### 4.3 Complexidade, Quando Usar e Limitações

**Complexidade:** `O((V + E) log V)` com min-heap binária.

**Quando usar:**

- Grafos com pesos **não-negativos**.
- Problemas de roteamento, navegação, redes de comunicação.
- Grafos esparsos (E ≪ V²), onde a vantagem sobre O(V²) é significativa.

**Limitações — quando o Dijkstra NÃO funciona:**

| Situação                   | Problema                                                       | Alternativa             |
|----------------------------|----------------------------------------------------------------|-------------------------|
| Arestas com peso negativo  | A invariante gulosa é violada; distâncias podem ser incorretas | Bellman-Ford            |
| Ciclos negativos           | Caminho mínimo pode ser −∞                                     | Bellman-Ford (detecção) |
| Todos os pares de vértices | Dijkstra é de única fonte                                      | Floyd-Warshall          |
| Grafo não-ponderado        | Dijkstra é desnecessariamente caro                             | BFS (O(V + E))          |

**Exemplo de falha com peso negativo:**

```
0 ---(5)---> 1 ---(-8)---> 2
|                           ^
+----------(2)-------------+
```

O Dijkstra finalizaria `distance[2] = 2` (caminho 0→2), sem explorar o caminho `0→1→2` de custo `-3`, pois o nó 2 já
teria
sido "fechado".

### 4.4 Exemplo de Aplicação Real

#### Google Maps / Sistemas de Navegação GPS

O problema central de um sistema de navegação é: *"dado meu ponto de partida, qual o caminho mais rápido até o
destino?"*

O mapa é modelado como um grafo onde:

- **Vértices** são cruzamentos e pontos de interesse.
- **Arestas** são trechos de rua ou rodovia.
- **Pesos** representam o tempo estimado de travessia (considerando distância, velocidade máxima e tráfego em tempo
  real).

O Dijkstra (ou variantes como o algoritmo A\*, que adiciona uma heurística de distância em linha reta) é executado para
encontrar o **caminho de menor tempo** entre dois pontos.

Em redes reais com bilhões de nós (o mapa do mundo inteiro), são aplicadas otimizações sobre o Dijkstra puro, como:

- **Bidirectional Dijkstra** — busca simultânea da origem e do destino.
- **Contraction Hierarchies** — pré-processamento que "encurta" o grafo para consultas ultra-rápidas.

Ainda assim, o Dijkstra clássico é a base teórica de toda essa família de soluções.

## Referências

- CORMEN, T. H. et al. *Introduction to Algorithms*. 4. ed. MIT Press, 2022. Cap. 22 — Single-Source Shortest Paths.
- SEDGEWICK, R.; WAYNE, K. *Algorithms*. 4. ed. Addison-Wesley, 2011. Cap. 4.4 — Shortest Paths.
- DIJKSTRA, E. W. A note on two problems in connexion with graphs. *Numerische Mathematik*, v. 1, p. 269–271, 1959.