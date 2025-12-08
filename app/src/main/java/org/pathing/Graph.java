package org.pathing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class Graph {

  public class Edge {

    public int to;
    public int weight;

    public Edge(int to, int weight) {
      this.to = to;
      this.weight = weight;
    }
  }

  private HashMap<Integer, List<Edge>> adj = new HashMap<>();

  public void addVertex(int vertex) {
    adj.putIfAbsent(vertex, new ArrayList<>());
  }

  public void addEdge(int from, int to) {
    addEdge(from, to, 1);
  }

  public void addEdge(int from, int to, int weight) {
    addVertex(from);
    addVertex(to);
    adj.get(from).add(new Edge(to, weight));
  }

  public void addEdges(int[][] edges) {
    for (int[] edge : edges) {
      if (edge.length == 2) {
        addEdge(edge[0], edge[1]);
      } else if (edge.length >= 3) {
        addEdge(edge[0], edge[1], edge[2]);
      }
    }
  }

  public List<Edge> getNeighbors(int v) {
    return adj.getOrDefault(v, List.of());
  }

  public Set<Integer> getVertices() {
    return adj.keySet();
  }
}
