package org.pathing;

import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;

public class App {

  public int dijkstra(Graph graph, int start, int end) {
    if (graph == null) return -2;
    HashMap<Integer, Integer> dist = new HashMap<>();
    PriorityQueue<Path> queue = new PriorityQueue<>(
      Comparator.comparingInt(s -> s.dist)
    );
    for (int v : graph.getVertices()) {
      dist.put(v, Integer.MAX_VALUE);
    }
    dist.put(start, 0);

    queue.offer(new Path(start, 0));

    while (!queue.isEmpty()) {
      Path cur = queue.poll();

      if (cur.node == end) {
        return cur.dist;
      }

      if (cur.dist > dist.get(cur.node)) continue;

      for (Graph.Edge e : graph.getNeighbors(cur.node)) {
        int newDist = cur.dist + e.weight;
        if (newDist < dist.get(e.to)) {
          dist.put(e.to, newDist);
          queue.offer(new Path(e.to, newDist));
        }
      }
    }
    return -1;
  }

  private class Path {

    public final int node;
    public final int dist;

    public Path(int node, int dist) {
      this.node = node;
      this.dist = dist;
    }
  }

  public static void main(String arg[]) {
    Graph graph = new Graph();
    int[][] edges = {
      { 1, 3 },
      { 1, 2 },
      { 1, 5 },
      { 2, 4 },
      { 4, 3 },
      { 3, 5 },
    };
    graph.addEdges(edges);

    int[][] comparisons = { { 1, 2 }, { 1, 5 }, { 2, 5 }, { 5, 1 }, { 2, 1 } };
    App app = new App();
    System.out.println("Start\tEnd\tDist");
    for (int[] comparison : comparisons) {
      String output = String.format(
        "%d\t%d\t%d",
        comparison[0],
        comparison[1],
        app.dijkstra(graph, comparison[0], comparison[1])
      );
      System.out.println(output);
    }
  }
}
